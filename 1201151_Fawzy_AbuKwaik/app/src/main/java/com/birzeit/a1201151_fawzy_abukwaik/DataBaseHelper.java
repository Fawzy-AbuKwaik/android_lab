package com.birzeit.a1201151_fawzy_abukwaik;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DataBaseHelper extends SQLiteOpenHelper {

    public DataBaseHelper(Context context, String name, SQLiteDatabase.CursorFactory factory, int version)
    { super(context, name, factory, version); }

    @Override
    public void onCreate(SQLiteDatabase sqLiteDatabase) {
        sqLiteDatabase.execSQL("CREATE TABLE REQUEST(REQUESTID LONG PRIMARY KEY,STUDENTNAME TEXT, STUDENTID TEXT, EQUIPMENTNAME TEXT, EQUIPMENTCATEGORY TEXT, QUANTITY INTEGER, BORROWINGDATE TEXT, EXPECTEDRETURNDATE TEXT, PHONE TEXT,PURPOSE TEXT)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
            }
    public int getMaxRequestId(){
        SQLiteDatabase database = getReadableDatabase();

        Cursor cursor = database.rawQuery("SELECT COALESCE(MAX(REQUESTID), 0) + 1 " + "FROM REQUEST", null); // SELECT MAX (ID) FROM REQUEST OR ZERO IF IT IS EMPTY
        long nextId = 1;
        if (cursor.moveToFirst()) {
            nextId = cursor.getLong(0);
        }
        cursor.close();
        return (int) nextId;
    }
    public long insertRequest(Requests request) {
        SQLiteDatabase database = getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(
                "REQUESTID",
                request.getRequestId()
        );
        values.put(
                "STUDENTNAME",
                request.getStudentName()
        );

        values.put(
                "STUDENTID",
                request.getStudentId()
        );

        values.put(
                "EQUIPMENTNAME",
                request.getEquipmentName()
        );

        values.put(
                "EQUIPMENTCATEGORY",
                request.getEquipmentCategory()
        );
        values.put(
                "QUANTITY",
                request.getQuantity()
        );
        values.put(
                "BORROWINGDATE",
                request.getBorrowingDate()
        );
        values.put(
                "EXPECTEDRETURNDATE",
                request.getExpectedReturnDate()
        );
        values.put(
                "PHONE",
                request.getPhone()
        );
        values.put(
                "PURPOSE",
                request.getPurpose()
        );

        return database.insert(
                "REQUEST",
                null,
                values
        );
    }
    public Cursor getAllRequests() {
        SQLiteDatabase database = getReadableDatabase();
        return database.rawQuery("SELECT * FROM REQUEST", null);
    }
}
