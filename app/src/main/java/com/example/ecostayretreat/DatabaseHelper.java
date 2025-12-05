package com.example.ecostayretreat;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;
import java.util.ArrayList;
import java.util.List;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "EcostayRetreat.db";
    private static final int DATABASE_VERSION = 7; // Increment database version for new table

    // User table details
    private static final String TABLE_USERS = "users";
    private static final String COLUMN_ID = "id";
    private static final String COLUMN_USERNAME = "username";
    private static final String COLUMN_EMAIL = "email";
    private static final String COLUMN_PASSWORD = "password";
    private static final String COLUMN_PROFILE_IMAGE = "profile_image";

    // Room table details
    private static final String TABLE_ROOMS = "rooms";
    private static final String COLUMN_ROOM_ID = "room_id";
    private static final String COLUMN_ROOM_NAME = "room_name";
    private static final String COLUMN_ROOM_PRICE = "room_price";
    private static final String COLUMN_ROOM_AVAILABILITY = "room_availability";
    private static final String COLUMN_ROOM_DESCRIPTION = "room_description";
    private static final String COLUMN_ROOM_IMAGE = "room_image";

    // Activity table details
    private static final String TABLE_ACTIVITIES = "activities";
    private static final String COLUMN_ACTIVITY_ID = "activity_id";
    private static final String COLUMN_ACTIVITY_NAME = "activity_name";
    private static final String COLUMN_ACTIVITY_PRICE = "activity_price";
    private static final String COLUMN_ACTIVITY_AVAILABILITY = "activity_availability";
    private static final String COLUMN_ACTIVITY_DESCRIPTION = "activity_description";
    private static final String COLUMN_ACTIVITY_IMAGE = "activity_image";

    // Room Booking table details
    private static final String TABLE_ROOM_BOOKINGS = "room_bookings";
    private static final String COLUMN_ROOM_BOOKING_ID = "booking_id";
    private static final String COLUMN_ROOM_BOOKING_USER_ID = "user_id";
    private static final String COLUMN_ROOM_BOOKING_ROOM_ID = "room_id";
    private static final String COLUMN_ROOM_BOOKING_ROOM_NAME = "room_name";
    private static final String COLUMN_ROOM_BOOKING_NIGHTS = "nights";
    private static final String COLUMN_ROOM_BOOKING_TOTAL_PRICE = "total_price";
    private static final String COLUMN_ROOM_BOOKING_DATE = "booking_date";

    // Activity Booking table details
    private static final String TABLE_ACTIVITY_BOOKINGS = "activity_bookings";
    private static final String COLUMN_ACTIVITY_BOOKING_ID = "booking_id";
    private static final String COLUMN_ACTIVITY_BOOKING_USER_ID = "user_id";
    private static final String COLUMN_ACTIVITY_BOOKING_ACTIVITY_ID = "activity_id";
    private static final String COLUMN_ACTIVITY_BOOKING_ACTIVITY_NAME = "activity_name";
    private static final String COLUMN_ACTIVITY_BOOKING_PERSONS = "persons";
    private static final String COLUMN_ACTIVITY_BOOKING_TOTAL_PRICE = "total_price";
    private static final String COLUMN_ACTIVITY_BOOKING_DATE = "booking_date";

    // Feedback table details
    private static final String TABLE_FEEDBACK = "feedback";
    private static final String COLUMN_FEEDBACK_ID = "feedback_id";
    private static final String COLUMN_FEEDBACK_USER_ID = "user_id";
    private static final String COLUMN_FEEDBACK_SUBJECT = "subject";
    private static final String COLUMN_FEEDBACK_DESCRIPTION = "description";
    private static final String COLUMN_FEEDBACK_RATING = "rating";
    private static final String COLUMN_FEEDBACK_IMAGE = "image_uri";
    private static final String COLUMN_FEEDBACK_DATE = "date";

    // SQL query to create the users table
    private static final String CREATE_USERS_TABLE = "CREATE TABLE " + TABLE_USERS + "("
            + COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + COLUMN_USERNAME + " TEXT UNIQUE,"
            + COLUMN_EMAIL + " TEXT UNIQUE,"
            + COLUMN_PASSWORD + " TEXT,"
            + COLUMN_PROFILE_IMAGE + " TEXT"
            + ")";

    // SQL query to create the rooms table
    private static final String CREATE_ROOMS_TABLE = "CREATE TABLE " + TABLE_ROOMS + "("
            + COLUMN_ROOM_ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + COLUMN_ROOM_NAME + " TEXT UNIQUE,"
            + COLUMN_ROOM_PRICE + " REAL,"
            + COLUMN_ROOM_AVAILABILITY + " INTEGER,"
            + COLUMN_ROOM_DESCRIPTION + " TEXT,"
            + COLUMN_ROOM_IMAGE + " TEXT"
            + ")";

    // SQL query to create the activities table
    private static final String CREATE_ACTIVITIES_TABLE = "CREATE TABLE " + TABLE_ACTIVITIES + "("
            + COLUMN_ACTIVITY_ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + COLUMN_ACTIVITY_NAME + " TEXT UNIQUE,"
            + COLUMN_ACTIVITY_PRICE + " REAL,"
            + COLUMN_ACTIVITY_AVAILABILITY + " INTEGER,"
            + COLUMN_ACTIVITY_DESCRIPTION + " TEXT,"
            + COLUMN_ACTIVITY_IMAGE + " TEXT"
            + ")";

    // SQL query to create the room bookings table
    private static final String CREATE_ROOM_BOOKINGS_TABLE = "CREATE TABLE " + TABLE_ROOM_BOOKINGS + "("
            + COLUMN_ROOM_BOOKING_ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + COLUMN_ROOM_BOOKING_USER_ID + " INTEGER,"
            + COLUMN_ROOM_BOOKING_ROOM_ID + " INTEGER,"
            + COLUMN_ROOM_BOOKING_ROOM_NAME + " TEXT,"
            + COLUMN_ROOM_BOOKING_NIGHTS + " INTEGER,"
            + COLUMN_ROOM_BOOKING_TOTAL_PRICE + " REAL,"
            + COLUMN_ROOM_BOOKING_DATE + " TEXT"
            + ")";

    // SQL query to create the activity bookings table
    private static final String CREATE_ACTIVITY_BOOKINGS_TABLE = "CREATE TABLE " + TABLE_ACTIVITY_BOOKINGS + "("
            + COLUMN_ACTIVITY_BOOKING_ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + COLUMN_ACTIVITY_BOOKING_USER_ID + " INTEGER,"
            + COLUMN_ACTIVITY_BOOKING_ACTIVITY_ID + " INTEGER,"
            + COLUMN_ACTIVITY_BOOKING_ACTIVITY_NAME + " TEXT,"
            + COLUMN_ACTIVITY_BOOKING_PERSONS + " INTEGER,"
            + COLUMN_ACTIVITY_BOOKING_TOTAL_PRICE + " REAL,"
            + COLUMN_ACTIVITY_BOOKING_DATE + " TEXT"
            + ")";

    // SQL query to create the feedback table
    private static final String CREATE_FEEDBACK_TABLE = "CREATE TABLE " + TABLE_FEEDBACK + "("
            + COLUMN_FEEDBACK_ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + COLUMN_FEEDBACK_USER_ID + " INTEGER,"
            + COLUMN_FEEDBACK_SUBJECT + " TEXT,"
            + COLUMN_FEEDBACK_DESCRIPTION + " TEXT,"
            + COLUMN_FEEDBACK_RATING + " INTEGER,"
            + COLUMN_FEEDBACK_IMAGE + " TEXT,"
            + COLUMN_FEEDBACK_DATE + " TEXT"
            + ")";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL(CREATE_USERS_TABLE);
        db.execSQL(CREATE_ROOMS_TABLE);
        db.execSQL(CREATE_ACTIVITIES_TABLE);
        db.execSQL(CREATE_ROOM_BOOKINGS_TABLE);
        db.execSQL(CREATE_ACTIVITY_BOOKINGS_TABLE);
        db.execSQL(CREATE_FEEDBACK_TABLE);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_USERS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_ROOMS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_ACTIVITIES);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_ROOM_BOOKINGS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_ACTIVITY_BOOKINGS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_FEEDBACK);
        onCreate(db);
    }

    // --- USER METHODS ---
    public long insertUser(String username, String email, String password) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put(COLUMN_USERNAME, username);
        contentValues.put(COLUMN_EMAIL, email);
        contentValues.put(COLUMN_PASSWORD, password);
        return db.insert(TABLE_USERS, null, contentValues);
    }

    public boolean isUserExist(String username, String email) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = null;
        String query = "SELECT * FROM " + TABLE_USERS + " WHERE " + COLUMN_USERNAME + " = ? OR " + COLUMN_EMAIL + " = ?";
        cursor = db.rawQuery(query, new String[]{username, email});
        boolean exists = (cursor.getCount() > 0);
        if (cursor != null) cursor.close();
        return exists;
    }

    public boolean checkUser(String username, String password) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = null;
        String query = "SELECT * FROM " + TABLE_USERS + " WHERE " + COLUMN_USERNAME + " = ? AND " + COLUMN_PASSWORD + " = ?";
        cursor = db.rawQuery(query, new String[]{username, password});
        int count = cursor.getCount();
        if (cursor != null) cursor.close();
        db.close();
        return count > 0;
    }

    public User getUser(String username) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = null;
        User user = null;
        try {
            String query = "SELECT " + COLUMN_ID + ", " + COLUMN_USERNAME + ", " + COLUMN_EMAIL + ", " + COLUMN_PROFILE_IMAGE + " FROM " + TABLE_USERS + " WHERE " + COLUMN_USERNAME + " = ?";
            cursor = db.rawQuery(query, new String[]{username});
            if (cursor.moveToFirst()) {
                int fetchedId = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_ID));
                String fetchedUsername = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_USERNAME));
                String fetchedEmail = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_EMAIL));
                String fetchedProfileImage = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_PROFILE_IMAGE));
                user = new User(fetchedId, fetchedUsername, fetchedEmail, fetchedProfileImage);
            }
        } finally {
            if (cursor != null) {
                cursor.close();
            }
            db.close();
        }
        return user;
    }

    public int updateUser(String oldUsername, String newUsername, String newEmail, String newPassword, String profileImage) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put(COLUMN_USERNAME, newUsername);
        contentValues.put(COLUMN_EMAIL, newEmail);
        if (!newPassword.isEmpty()) {
            contentValues.put(COLUMN_PASSWORD, newPassword);
        }
        contentValues.put(COLUMN_PROFILE_IMAGE, profileImage);
        return db.update(TABLE_USERS, contentValues, COLUMN_USERNAME + " = ?", new String[]{oldUsername});
    }

    public User getUserById(int userId) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = null;
        User user = null;
        try {
            String query = "SELECT " + COLUMN_ID + ", " + COLUMN_USERNAME + ", " + COLUMN_EMAIL + ", " + COLUMN_PROFILE_IMAGE + " FROM " + TABLE_USERS + " WHERE " + COLUMN_ID + " = ?";
            cursor = db.rawQuery(query, new String[]{String.valueOf(userId)});
            if (cursor.moveToFirst()) {
                int fetchedId = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_ID));
                String fetchedUsername = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_USERNAME));
                String fetchedEmail = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_EMAIL));
                String fetchedProfileImage = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_PROFILE_IMAGE));
                user = new User(fetchedId, fetchedUsername, fetchedEmail, fetchedProfileImage);
            }
        } finally {
            if (cursor != null) {
                cursor.close();
            }
            db.close();
        }
        return user;
    }

    public List<User> getAllUsers() {
        List<User> userList = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = null;
        try {
            String selectQuery = "SELECT * FROM " + TABLE_USERS;
            cursor = db.rawQuery(selectQuery, null);

            if (cursor.moveToFirst()) {
                do {
                    int id = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_ID));
                    String username = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_USERNAME));
                    String email = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_EMAIL));
                    String profileImage = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_PROFILE_IMAGE));
                    userList.add(new User(id, username, email, profileImage));
                } while (cursor.moveToNext());
            }
        } finally {
            if (cursor != null) {
                cursor.close();
            }
            db.close();
        }
        return userList;
    }

    public int deleteUser(int userId) {
        SQLiteDatabase db = this.getWritableDatabase();
        int rowsAffected = db.delete(TABLE_USERS, COLUMN_ID + " = ?", new String[]{String.valueOf(userId)});
        db.close();
        return rowsAffected;
    }

    // --- ROOM METHODS ---
    public long insertRoom(Room room) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_ROOM_NAME, room.getName());
        values.put(COLUMN_ROOM_PRICE, room.getPrice());
        values.put(COLUMN_ROOM_AVAILABILITY, room.getAvailability());
        values.put(COLUMN_ROOM_DESCRIPTION, room.getDescription());
        values.put(COLUMN_ROOM_IMAGE, room.getImageUri());

        long newRowId = db.insert(TABLE_ROOMS, null, values);
        db.close();
        return newRowId;
    }

    public List<Room> getAllRooms() {
        List<Room> roomList = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = null;
        try {
            String selectQuery = "SELECT * FROM " + TABLE_ROOMS;
            cursor = db.rawQuery(selectQuery, null);

            if (cursor.moveToFirst()) {
                do {
                    int id = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_ROOM_ID));
                    String name = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_ROOM_NAME));
                    double price = cursor.getDouble(cursor.getColumnIndexOrThrow(COLUMN_ROOM_PRICE));
                    int availability = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_ROOM_AVAILABILITY));
                    String description = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_ROOM_DESCRIPTION));
                    String imageUri = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_ROOM_IMAGE));
                    roomList.add(new Room(id, name, price, availability, description, imageUri));
                } while (cursor.moveToNext());
            }
        } finally {
            if (cursor != null) {
                cursor.close();
            }
            db.close();
        }
        return roomList;
    }

    public int deleteRoom(int roomId) {
        SQLiteDatabase db = this.getWritableDatabase();
        int rowsAffected = db.delete(TABLE_ROOMS, COLUMN_ROOM_ID + " = ?", new String[]{String.valueOf(roomId)});
        db.close();
        return rowsAffected;
    }

    public int updateRoom(Room room) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_ROOM_NAME, room.getName());
        values.put(COLUMN_ROOM_PRICE, room.getPrice());
        values.put(COLUMN_ROOM_AVAILABILITY, room.getAvailability());
        values.put(COLUMN_ROOM_DESCRIPTION, room.getDescription());
        values.put(COLUMN_ROOM_IMAGE, room.getImageUri());

        int rowsAffected = db.update(TABLE_ROOMS, values, COLUMN_ROOM_ID + " = ?", new String[]{String.valueOf(room.getId())});
        db.close();
        return rowsAffected;
    }

    public void updateRoomAvailability(int roomId, int change) {
        SQLiteDatabase db = this.getWritableDatabase();
        String query = "UPDATE " + TABLE_ROOMS + " SET " + COLUMN_ROOM_AVAILABILITY + " = " + COLUMN_ROOM_AVAILABILITY + " + " + change + " WHERE " + COLUMN_ROOM_ID + " = " + roomId;
        db.execSQL(query);
        db.close();
    }

    // --- ROOM BOOKING METHODS ---
    public long insertRoomBooking(int userId, int roomId, String roomName, int nights, double totalPrice, String bookingDate) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_ROOM_BOOKING_USER_ID, userId);
        values.put(COLUMN_ROOM_BOOKING_ROOM_ID, roomId);
        values.put(COLUMN_ROOM_BOOKING_ROOM_NAME, roomName);
        values.put(COLUMN_ROOM_BOOKING_NIGHTS, nights);
        values.put(COLUMN_ROOM_BOOKING_TOTAL_PRICE, totalPrice);
        values.put(COLUMN_ROOM_BOOKING_DATE, bookingDate);

        long newRowId = db.insert(TABLE_ROOM_BOOKINGS, null, values);
        db.close();
        return newRowId;
    }

    public List<RoomBooking> getRoomBookingsByUserId(int userId) {
        List<RoomBooking> bookingList = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = null;
        try {
            String query = "SELECT * FROM " + TABLE_ROOM_BOOKINGS + " WHERE " + COLUMN_ROOM_BOOKING_USER_ID + " = ?";
            cursor = db.rawQuery(query, new String[]{String.valueOf(userId)});
            if (cursor.moveToFirst()) {
                do {
                    int id = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_ROOM_BOOKING_ID));
                    int roomId = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_ROOM_BOOKING_ROOM_ID));
                    String roomName = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_ROOM_BOOKING_ROOM_NAME));
                    int nights = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_ROOM_BOOKING_NIGHTS));
                    double totalPrice = cursor.getDouble(cursor.getColumnIndexOrThrow(COLUMN_ROOM_BOOKING_TOTAL_PRICE));
                    String bookingDate = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_ROOM_BOOKING_DATE));

                    bookingList.add(new RoomBooking(id, userId, roomId, roomName, nights, totalPrice, bookingDate));
                } while (cursor.moveToNext());
            }
        } finally {
            if (cursor != null) {
                cursor.close();
            }
            db.close();
        }
        return bookingList;
    }

    public List<RoomBooking> getAllRoomBookings() {
        List<RoomBooking> bookingList = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = null;
        try {
            String query = "SELECT * FROM " + TABLE_ROOM_BOOKINGS;
            cursor = db.rawQuery(query, null);
            if (cursor.moveToFirst()) {
                do {
                    int id = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_ROOM_BOOKING_ID));
                    int userId = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_ROOM_BOOKING_USER_ID));
                    int roomId = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_ROOM_BOOKING_ROOM_ID));
                    String roomName = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_ROOM_BOOKING_ROOM_NAME));
                    int nights = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_ROOM_BOOKING_NIGHTS));
                    double totalPrice = cursor.getDouble(cursor.getColumnIndexOrThrow(COLUMN_ROOM_BOOKING_TOTAL_PRICE));
                    String bookingDate = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_ROOM_BOOKING_DATE));

                    bookingList.add(new RoomBooking(id, userId, roomId, roomName, nights, totalPrice, bookingDate));
                } while (cursor.moveToNext());
            }
        } finally {
            if (cursor != null) {
                cursor.close();
            }
            db.close();
        }
        return bookingList;
    }

    public String getRoomImageUri(int roomId) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = null;
        String imageUri = null;
        try {
            String query = "SELECT " + COLUMN_ROOM_IMAGE + " FROM " + TABLE_ROOMS + " WHERE " + COLUMN_ROOM_ID + " = ?";
            cursor = db.rawQuery(query, new String[]{String.valueOf(roomId)});
            if (cursor.moveToFirst()) {
                imageUri = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_ROOM_IMAGE));
            }
        } finally {
            if (cursor != null) {
                cursor.close();
            }
            db.close();
        }
        return imageUri;
    }

    // --- ACTIVITY METHODS ---
    public long insertActivity(Activity activity) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_ACTIVITY_NAME, activity.getName());
        values.put(COLUMN_ACTIVITY_PRICE, activity.getPrice());
        values.put(COLUMN_ACTIVITY_AVAILABILITY, activity.getAvailability());
        values.put(COLUMN_ACTIVITY_DESCRIPTION, activity.getDescription());
        values.put(COLUMN_ACTIVITY_IMAGE, activity.getImageUri());

        long newRowId = db.insert(TABLE_ACTIVITIES, null, values);
        db.close();
        return newRowId;
    }

    public List<Activity> getAllActivities() {
        List<Activity> activityList = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = null;
        try {
            String selectQuery = "SELECT * FROM " + TABLE_ACTIVITIES;
            cursor = db.rawQuery(selectQuery, null);

            if (cursor.moveToFirst()) {
                do {
                    int id = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_ACTIVITY_ID));
                    String name = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_ACTIVITY_NAME));
                    double price = cursor.getDouble(cursor.getColumnIndexOrThrow(COLUMN_ACTIVITY_PRICE));
                    int availability = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_ACTIVITY_AVAILABILITY));
                    String description = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_ACTIVITY_DESCRIPTION));
                    String imageUri = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_ACTIVITY_IMAGE));
                    activityList.add(new Activity(id, name, price, availability, description, imageUri));
                } while (cursor.moveToNext());
            }
        } finally {
            if (cursor != null) {
                cursor.close();
            }
            db.close();
        }
        return activityList;
    }

    public int updateActivity(Activity activity) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_ACTIVITY_NAME, activity.getName());
        values.put(COLUMN_ACTIVITY_PRICE, activity.getPrice());
        values.put(COLUMN_ACTIVITY_AVAILABILITY, activity.getAvailability());
        values.put(COLUMN_ACTIVITY_DESCRIPTION, activity.getDescription());
        values.put(COLUMN_ACTIVITY_IMAGE, activity.getImageUri());

        int rowsAffected = db.update(TABLE_ACTIVITIES, values, COLUMN_ACTIVITY_ID + " = ?", new String[]{String.valueOf(activity.getId())});
        db.close();
        return rowsAffected;
    }

    public int deleteActivity(int activityId) {
        SQLiteDatabase db = this.getWritableDatabase();
        int rowsAffected = db.delete(TABLE_ACTIVITIES, COLUMN_ACTIVITY_ID + " = ?", new String[]{String.valueOf(activityId)});
        db.close();
        return rowsAffected;
    }

    public void updateActivityAvailability(int activityId, int change) {
        SQLiteDatabase db = this.getWritableDatabase();
        String query = "UPDATE " + TABLE_ACTIVITIES + " SET " + COLUMN_ACTIVITY_AVAILABILITY + " = " + COLUMN_ACTIVITY_AVAILABILITY + " + " + change + " WHERE " + COLUMN_ACTIVITY_ID + " = " + activityId;
        db.execSQL(query);
        db.close();
    }

    // --- ACTIVITY BOOKING METHOD ---
    public long insertActivityBooking(int userId, int activityId, String activityName, int persons, double totalPrice, String bookingDate) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_ACTIVITY_BOOKING_USER_ID, userId);
        values.put(COLUMN_ACTIVITY_BOOKING_ACTIVITY_ID, activityId);
        values.put(COLUMN_ACTIVITY_BOOKING_ACTIVITY_NAME, activityName);
        values.put(COLUMN_ACTIVITY_BOOKING_PERSONS, persons);
        values.put(COLUMN_ACTIVITY_BOOKING_TOTAL_PRICE, totalPrice);
        values.put(COLUMN_ACTIVITY_BOOKING_DATE, bookingDate);

        long newRowId = db.insert(TABLE_ACTIVITY_BOOKINGS, null, values);
        db.close();
        return newRowId;
    }

    public List<ActivityBooking> getActivityBookingsByUserId(int userId) {
        List<ActivityBooking> bookingList = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = null;
        try {
            String query = "SELECT * FROM " + TABLE_ACTIVITY_BOOKINGS + " WHERE " + COLUMN_ACTIVITY_BOOKING_USER_ID + " = ?";
            cursor = db.rawQuery(query, new String[]{String.valueOf(userId)});
            if (cursor.moveToFirst()) {
                do {
                    int id = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_ACTIVITY_BOOKING_ID));
                    int activityId = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_ACTIVITY_BOOKING_ACTIVITY_ID));
                    String activityName = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_ACTIVITY_BOOKING_ACTIVITY_NAME));
                    int persons = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_ACTIVITY_BOOKING_PERSONS));
                    double totalPrice = cursor.getDouble(cursor.getColumnIndexOrThrow(COLUMN_ACTIVITY_BOOKING_TOTAL_PRICE));
                    String bookingDate = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_ACTIVITY_BOOKING_DATE));

                    bookingList.add(new ActivityBooking(id, userId, activityId, activityName, persons, totalPrice, bookingDate));
                } while (cursor.moveToNext());
            }
        } finally {
            if (cursor != null) {
                cursor.close();
            }
            db.close();
        }
        return bookingList;
    }

    public List<ActivityBooking> getAllActivityBookings() {
        List<ActivityBooking> bookingList = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = null;
        try {
            // Select all columns from the activity bookings table
            String query = "SELECT * FROM " + TABLE_ACTIVITY_BOOKINGS;
            cursor = db.rawQuery(query, null);

            if (cursor.moveToFirst()) {
                do {
                    int id = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_ACTIVITY_BOOKING_ID));
                    int userId = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_ACTIVITY_BOOKING_USER_ID));
                    int activityId = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_ACTIVITY_BOOKING_ACTIVITY_ID));
                    String activityName = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_ACTIVITY_BOOKING_ACTIVITY_NAME));
                    int persons = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_ACTIVITY_BOOKING_PERSONS));
                    double totalPrice = cursor.getDouble(cursor.getColumnIndexOrThrow(COLUMN_ACTIVITY_BOOKING_TOTAL_PRICE));
                    String bookingDate = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_ACTIVITY_BOOKING_DATE));

                    bookingList.add(new ActivityBooking(id, userId, activityId, activityName, persons, totalPrice, bookingDate));
                } while (cursor.moveToNext());
            }
        } finally {
            if (cursor != null) {
                cursor.close();
            }
            db.close();
        }
        return bookingList;
    }

    public String getActivityImageUri(int activityId) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = null;
        String imageUri = null;
        try {
            String query = "SELECT " + COLUMN_ACTIVITY_IMAGE + " FROM " + TABLE_ACTIVITIES + " WHERE " + COLUMN_ACTIVITY_ID + " = ?";
            cursor = db.rawQuery(query, new String[]{String.valueOf(activityId)});
            if (cursor.moveToFirst()) {
                imageUri = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_ACTIVITY_IMAGE));
            }
        } finally {
            if (cursor != null) {
                cursor.close();
            }
            db.close();
        }
        return imageUri;
    }

    // --- FEEDBACK METHODS ---
    public long insertFeedback(int userId, String subject, String description, int rating, String imageUri) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_FEEDBACK_USER_ID, userId);
        values.put(COLUMN_FEEDBACK_SUBJECT, subject);
        values.put(COLUMN_FEEDBACK_DESCRIPTION, description);
        values.put(COLUMN_FEEDBACK_RATING, rating);
        values.put(COLUMN_FEEDBACK_IMAGE, imageUri);
        values.put(COLUMN_FEEDBACK_DATE, System.currentTimeMillis());

        long newRowId = db.insert(TABLE_FEEDBACK, null, values);
        db.close();
        return newRowId;
    }

    public List<Feedback> getAllFeedbacks() {
        List<Feedback> feedbackList = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = null;
        try {
            String query = "SELECT * FROM " + TABLE_FEEDBACK;
            cursor = db.rawQuery(query, null);

            if (cursor.moveToFirst()) {
                do {
                    int id = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_FEEDBACK_ID));
                    int userId = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_FEEDBACK_USER_ID));
                    String subject = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_FEEDBACK_SUBJECT));
                    String description = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_FEEDBACK_DESCRIPTION));
                    int rating = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_FEEDBACK_RATING));
                    String date = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_FEEDBACK_DATE));

                    feedbackList.add(new Feedback(id, userId, subject, description, rating, date));
                } while (cursor.moveToNext());
            }
        } finally {
            if (cursor != null) {
                cursor.close();
            }
            db.close();
        }
        return feedbackList;
    }

    public int deleteFeedback(int feedbackId) {
        SQLiteDatabase db = this.getWritableDatabase();
        int rowsAffected = db.delete(TABLE_FEEDBACK, COLUMN_FEEDBACK_ID + " = ?", new String[]{String.valueOf(feedbackId)});
        db.close();
        return rowsAffected;
    }
}