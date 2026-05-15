package com.raithavarta.data.local.dao;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.annotation.NonNull;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.raithavarta.data.local.entity.SuccessStory;
import java.lang.Class;
import java.lang.Exception;
import java.lang.Integer;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import javax.annotation.processing.Generated;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class SuccessStoryDao_Impl implements SuccessStoryDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<SuccessStory> __insertionAdapterOfSuccessStory;

  private final SharedSQLiteStatement __preparedStmtOfClearAll;

  public SuccessStoryDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfSuccessStory = new EntityInsertionAdapter<SuccessStory>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `success_stories` (`id`,`farmerName`,`village`,`cropType`,`story`,`photoUrl`,`yieldIncrease`) VALUES (nullif(?, 0),?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final SuccessStory entity) {
        statement.bindLong(1, entity.getId());
        if (entity.getFarmerName() == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, entity.getFarmerName());
        }
        if (entity.getVillage() == null) {
          statement.bindNull(3);
        } else {
          statement.bindString(3, entity.getVillage());
        }
        if (entity.getCropType() == null) {
          statement.bindNull(4);
        } else {
          statement.bindString(4, entity.getCropType());
        }
        if (entity.getStory() == null) {
          statement.bindNull(5);
        } else {
          statement.bindString(5, entity.getStory());
        }
        if (entity.getPhotoUrl() == null) {
          statement.bindNull(6);
        } else {
          statement.bindString(6, entity.getPhotoUrl());
        }
        statement.bindLong(7, entity.getYieldIncrease());
      }
    };
    this.__preparedStmtOfClearAll = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "DELETE FROM success_stories";
        return _query;
      }
    };
  }

  @Override
  public Object insertAll(final List<SuccessStory> stories,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfSuccessStory.insert(stories);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object clearAll(final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfClearAll.acquire();
        try {
          __db.beginTransaction();
          try {
            _stmt.executeUpdateDelete();
            __db.setTransactionSuccessful();
            return Unit.INSTANCE;
          } finally {
            __db.endTransaction();
          }
        } finally {
          __preparedStmtOfClearAll.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Flow<List<SuccessStory>> observeAll() {
    final String _sql = "SELECT * FROM success_stories ORDER BY id DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"success_stories"}, new Callable<List<SuccessStory>>() {
      @Override
      @NonNull
      public List<SuccessStory> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfFarmerName = CursorUtil.getColumnIndexOrThrow(_cursor, "farmerName");
          final int _cursorIndexOfVillage = CursorUtil.getColumnIndexOrThrow(_cursor, "village");
          final int _cursorIndexOfCropType = CursorUtil.getColumnIndexOrThrow(_cursor, "cropType");
          final int _cursorIndexOfStory = CursorUtil.getColumnIndexOrThrow(_cursor, "story");
          final int _cursorIndexOfPhotoUrl = CursorUtil.getColumnIndexOrThrow(_cursor, "photoUrl");
          final int _cursorIndexOfYieldIncrease = CursorUtil.getColumnIndexOrThrow(_cursor, "yieldIncrease");
          final List<SuccessStory> _result = new ArrayList<SuccessStory>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final SuccessStory _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final String _tmpFarmerName;
            if (_cursor.isNull(_cursorIndexOfFarmerName)) {
              _tmpFarmerName = null;
            } else {
              _tmpFarmerName = _cursor.getString(_cursorIndexOfFarmerName);
            }
            final String _tmpVillage;
            if (_cursor.isNull(_cursorIndexOfVillage)) {
              _tmpVillage = null;
            } else {
              _tmpVillage = _cursor.getString(_cursorIndexOfVillage);
            }
            final String _tmpCropType;
            if (_cursor.isNull(_cursorIndexOfCropType)) {
              _tmpCropType = null;
            } else {
              _tmpCropType = _cursor.getString(_cursorIndexOfCropType);
            }
            final String _tmpStory;
            if (_cursor.isNull(_cursorIndexOfStory)) {
              _tmpStory = null;
            } else {
              _tmpStory = _cursor.getString(_cursorIndexOfStory);
            }
            final String _tmpPhotoUrl;
            if (_cursor.isNull(_cursorIndexOfPhotoUrl)) {
              _tmpPhotoUrl = null;
            } else {
              _tmpPhotoUrl = _cursor.getString(_cursorIndexOfPhotoUrl);
            }
            final int _tmpYieldIncrease;
            _tmpYieldIncrease = _cursor.getInt(_cursorIndexOfYieldIncrease);
            _item = new SuccessStory(_tmpId,_tmpFarmerName,_tmpVillage,_tmpCropType,_tmpStory,_tmpPhotoUrl,_tmpYieldIncrease);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public Object count(final Continuation<? super Integer> $completion) {
    final String _sql = "SELECT COUNT(*) FROM success_stories";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<Integer>() {
      @Override
      @NonNull
      public Integer call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final Integer _result;
          if (_cursor.moveToFirst()) {
            final Integer _tmp;
            if (_cursor.isNull(0)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getInt(0);
            }
            _result = _tmp;
          } else {
            _result = null;
          }
          return _result;
        } finally {
          _cursor.close();
          _statement.release();
        }
      }
    }, $completion);
  }

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}
