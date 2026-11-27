package com.example.bookshelf;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;

import java.util.ArrayList;
import java.util.List;

public class DatabaseHelper extends SQLiteOpenHelper {
    private static final String DB_NAME = "bookshelf.db";
    private static final int DB_VERSION = 1;
    private static final String TABLE_NAME = "bookshelf_table";
    public static final String COL_1 = "id";
    public static final String COL_2 = "title";
    public static final String COL_3 = "author";
    public static final String COL_4 = "year_published";
    public static final String COL_5 = "available";
    public DatabaseHelper(Context context) {
        super(context, DB_NAME,null, DB_VERSION);
        SQLiteDatabase db = this.getWritableDatabase();
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String sql = "CREATE TABLE " + TABLE_NAME + " ("
                + COL_1 + " INT PRIMARY KEY AUTOINCREMENT, "
                + COL_2 + " VARCHAR(255) NOT NULL, "
                + COL_3 + " VARCHAR(255) NOT NULL, "
                + COL_4 + " YEAR NOT NULL, "
                + COL_5 + " BOOLEAN NOT NULL )";
        db.execSQL(sql);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        String sql = "DROP TABLE IF EXISTS " + TABLE_NAME;
        db.execSQL(sql);
        onCreate(db);
    }

    // INSERT: returns the new row id, or -1 on failure
    //we add values/data in the database
    public long insertBookShelf(String title, String author, int year_published, boolean available) {
        SQLiteDatabase db = getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COL_2, title);
        values.put(COL_3, author);
        values.put(COL_4, year_published);
        values.put(COL_5, available);
        return db.insert(TABLE_NAME, null, values);
    }

    // UPDATE: returns the number of rows changed
    public int updateBookShelf(int id, String title, String author, int year_published, boolean available) {
        SQLiteDatabase db = getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COL_2, title);
        values.put(COL_3, author);
        values.put(COL_4, year_published);
        values.put(COL_5, available);
        return db.update(TABLE_NAME, values, COL_1 + " = ?",
                new String[]{String.valueOf(id)});
    }

    // DELETE: returns the number of rows removed
    public int deleteStudent(int id) {
        SQLiteDatabase db = getWritableDatabase();
        return db.delete(TABLE_NAME, COL_1 + " = ?",
                new String[]{String.valueOf(id)});
    }

    // SELECT: returns every student
    public List<BookShelf> getAllStudents() {
        List<BookShelf> list = new ArrayList<>();
        SQLiteDatabase db = getReadableDatabase();
        Cursor cursor = db.query(TABLE_NAME, null, null, null, null, null,
                COL_1 + " ASC");
        if (cursor.moveToFirst()) {
            do {
                int id = cursor.getInt(cursor.getColumnIndexOrThrow(COL_1));
                String title = cursor.getString(cursor.getColumnIndexOrThrow(COL_2));
                String author = cursor.getString(cursor.getColumnIndexOrThrow(COL_3));
                int year_published = cursor.getInt(cursor.getColumnIndexOrThrow(COL_4));
                boolean available = cursor.getInt(cursor.getColumnIndexOrThrow(COL_5)) == 1;
                list.add(new BookShelf(id, title, author, year_published, available));
            } while (cursor.moveToNext());
        }
        cursor.close();
        return list;
    }
}
