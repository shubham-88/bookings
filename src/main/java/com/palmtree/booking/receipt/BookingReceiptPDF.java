package com.palmtree.booking.receipt;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.itextpdf.text.Document;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.Element;
import com.itextpdf.text.Font;
import com.itextpdf.text.Font.FontFamily;
import com.itextpdf.text.ListItem;
import com.itextpdf.text.PageSize;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;
import com.palmtree.booking.constants.Constants;
import com.palmtree.booking.dtos.BookingDto;
import com.palmtree.booking.enums.RateGrantee;
import com.palmtree.booking.tables.Booking;
import com.palmtree.booking.tables.Rates;

public class BookingReceiptPDF {

	private static final Logger LOGGER = LoggerFactory.getLogger(BookingReceiptPDF.class);

	public void drawPdf(OutputStream outputStream, BookingDto dto) throws IOException, DocumentException {
		// Initializing document
		Document document = initialiseDocument(outputStream, dto);
		Map<String, Map<String, Double>> data = calculateTotal(dto.getData());
		Font columnNameFont = new Font(FontFamily.HELVETICA, 10, Font.BOLD);
		Font tableTitleFont = new Font(FontFamily.HELVETICA, 12, Font.BOLDITALIC);
		Font columnValueFont = new Font(FontFamily.HELVETICA, 10, Font.NORMAL);

		PdfPTable guestTable = new PdfPTable(4);
		guestTable.setWidthPercentage(100);
		guestTable.setSpacingBefore(15);
		guestTable.setSpacingAfter(15);
		addCellNoBorder(guestTable, new Paragraph("Guest Name :", columnNameFont));
		addCellNoBorder(guestTable, new Paragraph(dto.getData().getGuest().getName(), columnValueFont));
		addCellNoBorder(guestTable, new Paragraph("Contact :", columnNameFont));
		if (dto.getReportType().equalsIgnoreCase("agency")) {
			addCellNoBorder(guestTable, new Paragraph(dto.getData().getGuest().getContactNo(), columnValueFont));
		} else {
			addCellNoBorder(guestTable, new Paragraph("---------", columnValueFont));
		}
		addCellNoBorder(guestTable, new Paragraph("Adult Count : ", columnNameFont));
		addCellNoBorder(guestTable,
				new Paragraph(String.valueOf(dto.getData().getGuest().getAdultCount()), columnValueFont));

		addCellNoBorder(guestTable, new Paragraph("Child : ", columnNameFont));
		addCellNoBorder(guestTable,
				new Paragraph(String.valueOf(dto.getData().getGuest().getMinorCount()), columnValueFont));

		addCellNoBorder(guestTable, new Paragraph("Meal Plan : ", columnNameFont));
		addCellNoBorder(guestTable,
				new Paragraph(String.valueOf(dto.getData().getGuest().getMealPlan()), columnValueFont));

		addCellNoBorder(guestTable, new Paragraph("Arrival Details : ", columnNameFont));
		addCellNoBorder(guestTable,
				new Paragraph(String.valueOf(dto.getData().getGuest().getArrivalDetails()), columnValueFont));
		
		addCellNoBorder(guestTable, new Paragraph("Destination : ", columnNameFont));
		addCellNoBorder(guestTable,
				new Paragraph(dto.getData().getDestination(), columnValueFont));
		
		addCellNoBorder(guestTable, new Paragraph("Hotel : ", columnNameFont));
		addCellNoBorder(guestTable,
				new Paragraph(dto.getData().getHotelName().concat(", ").concat(dto.getData().getHotelAddress()), columnValueFont));
		
		document.add(guestTable);

		// Agent details
		if (dto.getReportType().equalsIgnoreCase("agency")) {
			PdfPTable agencyTable = new PdfPTable(new float[] { 2, 8 });
			agencyTable.setWidthPercentage(100);
			addCellNoBorder(agencyTable, new Paragraph("Company : ", columnNameFont));
			addCellNoBorder(agencyTable, new Paragraph(getAgencyDetailString(dto), columnValueFont));
			agencyTable.setSpacingAfter(15);
			document.add(agencyTable);
		}

		PdfPTable tableHeader = new PdfPTable(1);
		tableHeader.setWidthPercentage(100);
		Paragraph paraPart1Heading = new Paragraph("Booking Details & Pricing", tableTitleFont);
		addCell(tableHeader, paraPart1Heading);
		document.add(tableHeader);

		PdfPTable table = new PdfPTable(5);
		table.setWidthPercentage(100);
		addCell(table, new Paragraph("Booking Type", columnNameFont));
		addCell(table, new Paragraph("Price(INR) Per Night", columnNameFont));
		addCell(table, new Paragraph("GST(%)", columnNameFont));
		addCell(table, new Paragraph("SurCharg(%)", columnNameFont));
		addCell(table, new Paragraph("Rooms", columnNameFont));

		List<Rates> rates = null;
		if (dto.getReportType().equalsIgnoreCase("agency")) {
			rates = dto.getData().getRates().stream().filter(r -> r.getGrantee().equals(RateGrantee.TRAVEL_AGENCY))
					.collect(Collectors.toList());
		} else {
			rates = dto.getData().getRates().stream().filter(r -> r.getGrantee().equals(RateGrantee.HOTEL))
					.collect(Collectors.toList());
		}
		for (Rates rate : rates) {
			addCell(table, new Paragraph(rate.getType().toString(), columnValueFont));
			addCell(table, new Paragraph(String.valueOf(rate.getPrice()), columnValueFont));
			addCell(table, new Paragraph(String.valueOf(rate.getGst()), columnValueFont));
			addCell(table, new Paragraph(String.valueOf(rate.getOtherTax()), columnValueFont));
			addCell(table, new Paragraph(String.valueOf(rate.getUnit()), columnValueFont));
		}
		document.add(table);

		PdfPTable tableTotal = new PdfPTable(5);
		tableTotal.setWidthPercentage(100);
		addCell(tableTotal, new Paragraph("Total ", columnNameFont));
		double price = dto.getReportType().equalsIgnoreCase("agency") ? data.get(Constants.AGENCY).get(Constants.PRICE)
				: data.get(Constants.HOTEL).get(Constants.PRICE);
		double gst = dto.getReportType().equalsIgnoreCase("agency") ? data.get(Constants.AGENCY).get(Constants.GST)
				: data.get(Constants.HOTEL).get(Constants.GST);
		double tax = dto.getReportType().equalsIgnoreCase("agency") ? data.get(Constants.AGENCY).get(Constants.TAX)
				: data.get(Constants.HOTEL).get(Constants.TAX);

		addCell(tableTotal, new Paragraph(String.valueOf(price).concat(" INR"), columnValueFont));
		addCell(tableTotal, new Paragraph(String.valueOf(gst).concat(" INR"), columnValueFont));
		addCell(tableTotal, new Paragraph(String.valueOf(tax).concat(" INR"), columnValueFont));
		addCell(tableTotal,
				new Paragraph("G.T. : ".concat(String.valueOf(price + gst + tax)).concat(" INR"), columnValueFont));
		
		double payAtHotel = (price + gst + tax) - dto.getData().getPaidAmount();
		payAtHotel = payAtHotel < 0 ? 0 : payAtHotel;
		addCell(tableTotal, new Paragraph("Balance: ", columnNameFont));
		addCell(tableTotal, new Paragraph("--"));
		addCell(tableTotal, new Paragraph("--"));
		addCell(tableTotal, new Paragraph("--"));
		addCell(tableTotal, new Paragraph(String.valueOf(payAtHotel).concat(" INR"), columnNameFont));
		
		tableTotal.setSpacingBefore(10);
		tableTotal.setSpacingAfter(10);
		document.add(tableTotal);

		
		com.itextpdf.text.List list1 = new com.itextpdf.text.List(12);
		list1.setListSymbol("\u2022");
		list1.add(new ListItem("Extras are payable directly at Hotel.", columnValueFont));
		list1.add(new ListItem("Cancellation policy: As per the hotel Guideline.", columnValueFont));
		list1.add(new ListItem("Please share GST details timely if you need Bill.", columnValueFont));
		document.add(list1);
		
		closeDocument(document);
	}

	private String getAgencyDetailString(BookingDto dto) {
		return StringUtils.join(Arrays.asList(dto.getData().getAgency().getAgencyName(),
				dto.getData().getAgency().getAgentName(), dto.getData().getAgency().getEmail(),
				dto.getData().getAgency().getContact(), dto.getData().getAgency().getAddress()), ",");

	}

	private Document initialiseDocument(OutputStream outputStream, BookingDto dto)
			throws FileNotFoundException, DocumentException {
		PageHeader header = new PageHeader(dto);
		PageFooter footer = new PageFooter();
		Document document = new Document(PageSize.A4, 36, 36, 20 + header.getTableHeight(),
				40 + footer.getTableHeight());
		PdfWriter writter = PdfWriter.getInstance(document, outputStream);
		writter.setPageEvent(header);
		writter.setPageEvent(footer);
		document.open();
		return document;
	}

	private Map<String, Map<String, Double>> calculateTotal(Booking booking) {
		Map<String, Map<String, Double>> result = new HashMap<String, Map<String, Double>>();
		Map<String, Double> hotelMap = new HashMap<String, Double>();
		hotelMap.put(Constants.PRICE, 0d);
		hotelMap.put(Constants.GST, 0d);
		hotelMap.put(Constants.TAX, 0d);

		Map<String, Double> agencyMap = new HashMap<String, Double>();
		agencyMap.put(Constants.PRICE, 0d);
		agencyMap.put(Constants.GST, 0d);
		agencyMap.put(Constants.TAX, 0d);

		result.put(Constants.HOTEL, hotelMap);
		result.put(Constants.AGENCY, agencyMap);

		double totalPriceAgency = 0.0;
		double totalGstAgency = 0.0;
		double totalTaxAgency = 0.0;

		double totalPriceHotel = 0.0;
		double totalGstHotel = 0.0;
		double totalTaxHotel = 0.0;

		for (Rates rates : booking.getRates()) {
			double thisPrice = ((rates.getPrice()) * (booking.getGuest().getDurationOfStay()) * (rates.getUnit()));

			if (rates.getGrantee().equals(RateGrantee.TRAVEL_AGENCY)) {
				totalPriceAgency += thisPrice;
				totalGstAgency += ((thisPrice) * (rates.getGst() / 100));
				totalTaxAgency += ((thisPrice) * (rates.getOtherTax() / 100));
			} else {
				totalPriceHotel += thisPrice;
				totalGstHotel += ((thisPrice) * (rates.getGst() / 100));
				totalTaxHotel += ((thisPrice) * (rates.getOtherTax() / 100));
			}
		}
		result.get(Constants.AGENCY).put(Constants.PRICE, totalPriceAgency);
		result.get(Constants.AGENCY).put(Constants.GST, totalGstAgency);
		result.get(Constants.AGENCY).put(Constants.TAX, totalTaxAgency);

		result.get(Constants.HOTEL).put(Constants.PRICE, totalPriceHotel);
		result.get(Constants.HOTEL).put(Constants.GST, totalGstHotel);
		result.get(Constants.HOTEL).put(Constants.TAX, totalTaxHotel);

		return result;
	}

	void addCell(PdfPTable table, Paragraph p) {
		p.setAlignment(Element.PTABLE);
		PdfPCell c = new PdfPCell(p);
		c.setVerticalAlignment(Element.ALIGN_MIDDLE);
		c.setHorizontalAlignment(Element.ALIGN_CENTER);
		c.setFixedHeight(30F);
		table.addCell(c);
	}

	void addCellNoBorder(PdfPTable table, Paragraph p) {
		p.setAlignment(Element.PTABLE);
		PdfPCell c = new PdfPCell(p);
		c.setBorder(0);
		c.setVerticalAlignment(Element.ALIGN_MIDDLE);
		c.setHorizontalAlignment(Element.ALIGN_LEFT);
		c.setFixedHeight(30F);
		table.addCell(c);
	}

	private void closeDocument(final Document document) {
		document.close();
	}

}
