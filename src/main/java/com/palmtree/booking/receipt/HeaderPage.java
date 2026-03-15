package com.palmtree.booking.receipt;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.itextpdf.text.BaseColor;
import com.itextpdf.text.Document;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.Element;
import com.itextpdf.text.Font;
import com.itextpdf.text.Font.FontFamily;
import com.itextpdf.text.Image;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.Phrase;
import com.itextpdf.text.Rectangle;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfPageEventHelper;
import com.itextpdf.text.pdf.PdfWriter;
import com.palmtree.booking.dtos.BookingDto;

class PageHeader extends PdfPageEventHelper {

	private static final Logger LOGGER = LoggerFactory.getLogger(PageHeader.class);
	public static final String PMH_LOGO = "images/logo_pmh1.png";

	protected PdfPTable header;
	private float tableHeight;
	private BookingDto dto;

	public PageHeader(BookingDto dto) {
		this.dto = dto;
		this.header = getPageHeader();
		tableHeight = header.getTotalHeight();
	}

	public float getTableHeight() {
		return tableHeight;
	}

	@Override
	public void onEndPage(final PdfWriter writer, final Document document) {
		header.writeSelectedRows(0, -1, document.left(), document.top() + ((document.topMargin() + tableHeight) / 2),
				writer.getDirectContent());
	}

	private PdfPTable getPageHeader() {
		Font fontHeader = new Font(FontFamily.COURIER, 12, Font.BOLD, BaseColor.BLUE);
		PdfPTable pdfPTable = new PdfPTable(2);
		pdfPTable.setTotalWidth(523);
		try {
			pdfPTable.setTotalWidth(new float[] { 333, 190 });
		} catch (DocumentException e) {
			LOGGER.error("Error while setting PDF header ", e);
		}

		Image image = null;
		PdfPCell cell1 = null;
		try {
			image = Image.getInstance(getClass().getClassLoader().getResource(PMH_LOGO));
			image.scaleAbsolute(270f, 200f);
		} catch (Exception e) {
			LOGGER.error("Error while loading PDF logo ", e);
		}

		if (image == null) {
			cell1 = new PdfPCell(new Paragraph("??logo??", fontHeader));

		} else {
			cell1 = new PdfPCell(image);

		}
		cell1.setBackgroundColor(BaseColor.WHITE);
		cell1.setBorder(Rectangle.BOTTOM);
		cell1.setBorderWidth(1.5f);
		cell1.setHorizontalAlignment(Element.ALIGN_LEFT);
		cell1.setMinimumHeight(10);

		Phrase p0 = new Phrase("Conf ID : ".concat(String.valueOf(dto.getData().getId())), fontHeader);
		Phrase p1 = new Phrase("Booking ID : ".concat(dto.getUid()), fontHeader);
		Phrase p2 = new Phrase("Check IN : ".concat(formatDate(dto.getData().getGuest().getCheckInDate())), fontHeader);
		Phrase p3 = new Phrase("Check OUT : ".concat(formatDate(dto.getData().getGuest().getCheckOutDate())),
				fontHeader);
		Phrase p4 = new Phrase(
				"Duration of stay : ".concat(String.valueOf(dto.getData().getGuest().getDurationOfStay()).concat(" N")),
				fontHeader);
		PdfPCell cell2 = new PdfPCell();
		cell2.addElement(p0);
		cell2.addElement(p1);
		cell2.addElement(p2);
		cell2.addElement(p3);
		cell2.addElement(p4);
		cell2.setBackgroundColor(BaseColor.WHITE);
		cell2.setBorder(Rectangle.BOTTOM);
		cell2.setBorderWidth(1.5f);
		cell2.setHorizontalAlignment(Element.ALIGN_CENTER);
		cell2.setPaddingTop(20);
		cell2.setMinimumHeight(10);

		PdfPCell cell3 = new PdfPCell(new Paragraph(StringUtils.EMPTY));
		cell3.setBackgroundColor(BaseColor.WHITE);
		cell3.setHorizontalAlignment(Element.ALIGN_LEFT);
		cell3.setBorder(Rectangle.BOTTOM);
		cell3.setBorderWidth(1.5f);
		cell3.setMinimumHeight(20);

		PdfPCell cell4 = new PdfPCell(new Paragraph(StringUtils.EMPTY));
		cell4.setBorder(Rectangle.BOTTOM);
		cell4.setBorderWidth(1.5f);
		cell4.setBackgroundColor(BaseColor.WHITE);
		cell4.setHorizontalAlignment(Element.ALIGN_LEFT);
		cell4.setMinimumHeight(20);

		pdfPTable.addCell(cell1);
		pdfPTable.addCell(cell2);
		// pdfPTable.addCell(cell3);
		// pdfPTable.addCell(cell4);
		return pdfPTable;
	}

	private String formatDate(LocalDateTime date) {
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("E,MMM dd yy");
		return date.format(formatter);
	}
}
