package com.palmtree.booking.receipt;

import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.itextpdf.text.BaseColor;
import com.itextpdf.text.Document;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.Element;
import com.itextpdf.text.Font;
import com.itextpdf.text.Image;
import com.itextpdf.text.Font.FontFamily;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.Phrase;
import com.itextpdf.text.Rectangle;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfPageEventHelper;
import com.itextpdf.text.pdf.PdfWriter;

class PageFooter extends PdfPageEventHelper {

	private static final Logger LOGGER = LoggerFactory.getLogger(PageFooter.class);

	public static final String SEAL_LOGO = "images/seal.png";

	protected PdfPTable footer;
	private float tableHeight;

	public PageFooter() {
		this.footer = getPageFooter();
		this.tableHeight = footer.getTotalHeight();
	}

	public float getTableHeight() {
		return tableHeight;
	}

	@Override
	public void onEndPage(final PdfWriter writer, final Document document) {
		footer.writeSelectedRows(0, -1, 36, document.bottom(), writer.getDirectContent());
	}

	private PdfPTable getPageFooter() {

		PdfPTable pdfPTableFooter = new PdfPTable(1);
		pdfPTableFooter.setTotalWidth(523);
		/*
		 * try { pdfPTableFooter.setTotalWidth(new float[] { 323, 200 }); } catch
		 * (DocumentException e) { LOGGER.error("Error while setting PDF footer ", e); }
		 */
		Font fntFooter = new Font(FontFamily.HELVETICA, 8, Font.ITALIC, BaseColor.BLACK);

		Paragraph p1 = new Paragraph(
				"Office Address :  A-1505, 15th-Floor, Tower-03, NXONE, Plot No-17, Tech Zone- IV, Greater Noida West, Uttar Predesh, (Delhi NCR)",
				fntFooter);
		Paragraph p2 = new Paragraph(
				"GST : 07 AFCPC9736J 1ZB  I Address : Ground Floor, RZB-122 , Lane No 07, Gurudwara Road, Mahavir Enclave, New Delhi, 110005",
				fntFooter);
		Paragraph p3 = new Paragraph(
				"Email : piyush.chauhan@thepalmhouse.in I  sales@thepalmhouse.in Landline : 0120- 4558990 I Mobile +91 9899 706370",
				fntFooter);

		PdfPCell footercell1 = new PdfPCell();
		footercell1.addElement(p1);
		footercell1.addElement(p2);
		footercell1.addElement(p3);
		footercell1.setBackgroundColor(BaseColor.WHITE);
		footercell1.setHorizontalAlignment(Element.ALIGN_CENTER);
		footercell1.setMinimumHeight(16);
		footercell1.setBorder(Rectangle.NO_BORDER);

		PdfPCell footercell2 = new PdfPCell(new Phrase("\u00A9 Copyrights @thepalmhouse.in New Delhi", fntFooter));
		footercell2.setBackgroundColor(BaseColor.WHITE);
		footercell2.setHorizontalAlignment(Element.ALIGN_RIGHT);
		footercell2.setMinimumHeight(16);
		footercell2.setBorder(Rectangle.NO_BORDER);

		PdfPCell cell3 = new PdfPCell(new Paragraph(StringUtils.EMPTY));
		cell3.setBackgroundColor(BaseColor.WHITE);
		cell3.setHorizontalAlignment(Element.ALIGN_LEFT);
		cell3.setBorder(Rectangle.BOTTOM);
		cell3.setBorderWidth(1.5f);
		cell3.setMinimumHeight(20);

		PdfPCell cell4 = getSeal();
		cell4.setBorder(Rectangle.BOTTOM);
		cell4.setBorderWidth(1.5f);
		cell4.setBackgroundColor(BaseColor.WHITE);
		cell4.setHorizontalAlignment(Element.ALIGN_RIGHT);
		cell4.setMinimumHeight(20);

		// pdfPTableFooter.addCell(cell3);
		pdfPTableFooter.addCell(cell4);
		pdfPTableFooter.addCell(footercell1);
		// pdfPTableFooter.addCell(footercell2);
		pdfPTableFooter.setHorizontalAlignment(300);
		return pdfPTableFooter;

	}

	private PdfPCell getSeal() {
		// table.setSpacingBefore(10);
		// table.setWidthPercentage(100);
		PdfPCell cell = null;
		Image image = null;
		try {
			image = Image.getInstance(getClass().getClassLoader().getResource(SEAL_LOGO));
			image.scaleAbsolute(180f, 110f);
		} catch (Exception e) {
			LOGGER.error("Error while loading PDF seal ", e);
		}

		if (image == null) {
			cell = new PdfPCell(new Paragraph("??SEAL??"));

		} else {
			cell = new PdfPCell(image);

		}
		// cell.setBackgroundColor(BaseColor.WHITE);
		// cell.setBorder(Rectangle.NO_BORDER);
		// cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
		// cell.setMinimumHeight(10);
		return cell;
	}
}
