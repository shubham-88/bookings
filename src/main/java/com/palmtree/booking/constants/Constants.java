package com.palmtree.booking.constants;

public class Constants {

	public static final String SYSTEM = "PMT_USER";

	public static final Object ALPHA = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ";

	public static final int FILE_ID_TRY_COUNT = 10;

	public static final int ALPHA_NUM_LENGTH = 5;

	public static final String BOOKING_ID_IDENTIFIER = "PH";

	public static final String ORIGIN = "http://localhost:4200";

	public static final String LIST_ALL_BOOKINGS = "/listallbookings";

	public static final String VIEW_BOOKING = "/viewbooking/{id}";

	public static final String CREATE_BOOKING = "/createbooking";

	public static final String UPDATE_BOOKING = "/updatebooking";

	public static final String DELETE_BOOKING = "/deletebooking/{id}";
	
	public static final String PRICE = "price";
	
	public static final String GST = "gst";
	
	public static final String TAX = "tax";
	
	public static final String AGENCY = "agency";
	
	public static final String HOTEL = "hotel";

	public static final String EXPORT_RECEIPT = "/export/{id}/{reportType}";
	
	
}
