package com.raithavarta.data.local.dao;

import android.database.Cursor;
import androidx.annotation.NonNull;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.raithavarta.data.local.entity.ExpertQuery;
import java.lang.Class;
import java.lang.Exception;
import java.lang.Long;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import javax.annotation.processing.Generated;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class ExpertQueryDao_Impl implements ExpertQueryDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<ExpertQuery> __insertionAdapterOfExpertQuery;

  public ExpertQueryDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfExpertQuery = new EntityInsertionAdapter<ExpertQuery>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR ABORT INTO `expert_queries` (`id`,`imagePath`,`aiResponse`,`timestamp`) VALUES (nullif(?, 0),?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final ExpertQuery entity) {
        statement.bindLong(1, entity.getId());
        if (entity.getImagePath() == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, entity.getImagePath());
        }
        if (entity.getAiResponse() == null) {
          statement.bindNull(3);
        } else {
          statement.bindString(3, entity.getAiResponse());
        }
        statement.bindLong(4, entity.getTimestamp());
      }
    };
  }

  @Override
  public Object insert(final ExpertQuery query, final Continuation<? super Long> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Long>() {
      @Override
      @NonNull
      public Long call() throws Exception {
        __db.beginTransaction();
        try {
          final Long _result = __insertionAdapterOfExpertQuery.insertAndReturnId(query);
          __db.setTransactionSuccessful();
          return _result;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Flow<List<ExpertQuery>> observeHistory() {
    final String _sql = "SELECT * FROM expert_queries ORDER BY timestamp DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"expert_queries"}, new Callable<List<ExpertQuery>>() {
      @Override
      @NonNull
      public List<ExpertQuery> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfImagePath = CursorUtil.getColumnIndexOrThrow(_cursor, "imagePath");
          final int _cursorIndexOfAiResponse = CursorUtil.getColumnIndexOrThrow(_cursor, "aiResponse");
          final int _cursorIndexOfTimestamp = CursorUtil.getColumnIndexOrThrow(_cursor, "timestamp");
          final List<ExpertQuery> _result = new ArrayList<ExpertQuery>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final ExpertQuery _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final String _tmpImagePath;
            if (_cursor.isNull(_cursorIndexOfImagePath)) {
              _tmpImagePath = null;
            } else {
              _tmpImagePath = _cursor.getString(_cursorIndexOfImagePath);
            }
            final String _tmpAiResponse;
            if (_cursor.isNull(_cursorIndexOfAiResponse)) {
              _tmpAiResponse = null;
            } else {
              _tmpAiResponse = _cursor.getString(_cursorIndexOfAiResponse);
            }
            final long _tmpTimestamp;
            _tmpTimestamp = _cursor.getLong(_cursorIndexOfTimestamp);
            _item = new ExpertQuery(_tmpId,_tmpImagePath,_tmpAiResponse,_tmpTimestamp);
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

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}
