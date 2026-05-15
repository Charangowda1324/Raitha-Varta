package com.raithavarta.data.local.dao;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.raithavarta.data.local.Converters;
import com.raithavarta.data.local.entity.ActionType;
import com.raithavarta.data.local.entity.TipCard;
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
public final class TipCardDao_Impl implements TipCardDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<TipCard> __insertionAdapterOfTipCard;

  private final Converters __converters = new Converters();

  private final SharedSQLiteStatement __preparedStmtOfUpdateFavorite;

  private final SharedSQLiteStatement __preparedStmtOfClearAll;

  public TipCardDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfTipCard = new EntityInsertionAdapter<TipCard>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `tip_cards` (`id`,`cropType`,`titleEn`,`titleKn`,`descriptionEn`,`descriptionKn`,`actionType`,`imageUrl`,`district`,`sourceKVK`,`dateCreated`,`isFavorite`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final TipCard entity) {
        statement.bindLong(1, entity.getId());
        if (entity.getCropType() == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, entity.getCropType());
        }
        if (entity.getTitleEn() == null) {
          statement.bindNull(3);
        } else {
          statement.bindString(3, entity.getTitleEn());
        }
        if (entity.getTitleKn() == null) {
          statement.bindNull(4);
        } else {
          statement.bindString(4, entity.getTitleKn());
        }
        if (entity.getDescriptionEn() == null) {
          statement.bindNull(5);
        } else {
          statement.bindString(5, entity.getDescriptionEn());
        }
        if (entity.getDescriptionKn() == null) {
          statement.bindNull(6);
        } else {
          statement.bindString(6, entity.getDescriptionKn());
        }
        final String _tmp = __converters.fromActionType(entity.getActionType());
        if (_tmp == null) {
          statement.bindNull(7);
        } else {
          statement.bindString(7, _tmp);
        }
        if (entity.getImageUrl() == null) {
          statement.bindNull(8);
        } else {
          statement.bindString(8, entity.getImageUrl());
        }
        if (entity.getDistrict() == null) {
          statement.bindNull(9);
        } else {
          statement.bindString(9, entity.getDistrict());
        }
        if (entity.getSourceKVK() == null) {
          statement.bindNull(10);
        } else {
          statement.bindString(10, entity.getSourceKVK());
        }
        statement.bindLong(11, entity.getDateCreated());
        final int _tmp_1 = entity.isFavorite() ? 1 : 0;
        statement.bindLong(12, _tmp_1);
      }
    };
    this.__preparedStmtOfUpdateFavorite = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE tip_cards SET isFavorite = ? WHERE id = ?";
        return _query;
      }
    };
    this.__preparedStmtOfClearAll = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "DELETE FROM tip_cards";
        return _query;
      }
    };
  }

  @Override
  public Object insertAll(final List<TipCard> cards, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfTipCard.insert(cards);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object updateFavorite(final long id, final boolean isFavorite,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfUpdateFavorite.acquire();
        int _argIndex = 1;
        final int _tmp = isFavorite ? 1 : 0;
        _stmt.bindLong(_argIndex, _tmp);
        _argIndex = 2;
        _stmt.bindLong(_argIndex, id);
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
          __preparedStmtOfUpdateFavorite.release(_stmt);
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
  public Flow<List<TipCard>> observeAll() {
    final String _sql = "SELECT * FROM tip_cards ORDER BY dateCreated DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"tip_cards"}, new Callable<List<TipCard>>() {
      @Override
      @NonNull
      public List<TipCard> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfCropType = CursorUtil.getColumnIndexOrThrow(_cursor, "cropType");
          final int _cursorIndexOfTitleEn = CursorUtil.getColumnIndexOrThrow(_cursor, "titleEn");
          final int _cursorIndexOfTitleKn = CursorUtil.getColumnIndexOrThrow(_cursor, "titleKn");
          final int _cursorIndexOfDescriptionEn = CursorUtil.getColumnIndexOrThrow(_cursor, "descriptionEn");
          final int _cursorIndexOfDescriptionKn = CursorUtil.getColumnIndexOrThrow(_cursor, "descriptionKn");
          final int _cursorIndexOfActionType = CursorUtil.getColumnIndexOrThrow(_cursor, "actionType");
          final int _cursorIndexOfImageUrl = CursorUtil.getColumnIndexOrThrow(_cursor, "imageUrl");
          final int _cursorIndexOfDistrict = CursorUtil.getColumnIndexOrThrow(_cursor, "district");
          final int _cursorIndexOfSourceKVK = CursorUtil.getColumnIndexOrThrow(_cursor, "sourceKVK");
          final int _cursorIndexOfDateCreated = CursorUtil.getColumnIndexOrThrow(_cursor, "dateCreated");
          final int _cursorIndexOfIsFavorite = CursorUtil.getColumnIndexOrThrow(_cursor, "isFavorite");
          final List<TipCard> _result = new ArrayList<TipCard>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final TipCard _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final String _tmpCropType;
            if (_cursor.isNull(_cursorIndexOfCropType)) {
              _tmpCropType = null;
            } else {
              _tmpCropType = _cursor.getString(_cursorIndexOfCropType);
            }
            final String _tmpTitleEn;
            if (_cursor.isNull(_cursorIndexOfTitleEn)) {
              _tmpTitleEn = null;
            } else {
              _tmpTitleEn = _cursor.getString(_cursorIndexOfTitleEn);
            }
            final String _tmpTitleKn;
            if (_cursor.isNull(_cursorIndexOfTitleKn)) {
              _tmpTitleKn = null;
            } else {
              _tmpTitleKn = _cursor.getString(_cursorIndexOfTitleKn);
            }
            final String _tmpDescriptionEn;
            if (_cursor.isNull(_cursorIndexOfDescriptionEn)) {
              _tmpDescriptionEn = null;
            } else {
              _tmpDescriptionEn = _cursor.getString(_cursorIndexOfDescriptionEn);
            }
            final String _tmpDescriptionKn;
            if (_cursor.isNull(_cursorIndexOfDescriptionKn)) {
              _tmpDescriptionKn = null;
            } else {
              _tmpDescriptionKn = _cursor.getString(_cursorIndexOfDescriptionKn);
            }
            final ActionType _tmpActionType;
            final String _tmp;
            if (_cursor.isNull(_cursorIndexOfActionType)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getString(_cursorIndexOfActionType);
            }
            _tmpActionType = __converters.toActionType(_tmp);
            final String _tmpImageUrl;
            if (_cursor.isNull(_cursorIndexOfImageUrl)) {
              _tmpImageUrl = null;
            } else {
              _tmpImageUrl = _cursor.getString(_cursorIndexOfImageUrl);
            }
            final String _tmpDistrict;
            if (_cursor.isNull(_cursorIndexOfDistrict)) {
              _tmpDistrict = null;
            } else {
              _tmpDistrict = _cursor.getString(_cursorIndexOfDistrict);
            }
            final String _tmpSourceKVK;
            if (_cursor.isNull(_cursorIndexOfSourceKVK)) {
              _tmpSourceKVK = null;
            } else {
              _tmpSourceKVK = _cursor.getString(_cursorIndexOfSourceKVK);
            }
            final long _tmpDateCreated;
            _tmpDateCreated = _cursor.getLong(_cursorIndexOfDateCreated);
            final boolean _tmpIsFavorite;
            final int _tmp_1;
            _tmp_1 = _cursor.getInt(_cursorIndexOfIsFavorite);
            _tmpIsFavorite = _tmp_1 != 0;
            _item = new TipCard(_tmpId,_tmpCropType,_tmpTitleEn,_tmpTitleKn,_tmpDescriptionEn,_tmpDescriptionKn,_tmpActionType,_tmpImageUrl,_tmpDistrict,_tmpSourceKVK,_tmpDateCreated,_tmpIsFavorite);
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
  public Flow<List<TipCard>> observeByCrop(final String cropType) {
    final String _sql = "SELECT * FROM tip_cards WHERE cropType = ? ORDER BY dateCreated DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (cropType == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, cropType);
    }
    return CoroutinesRoom.createFlow(__db, false, new String[] {"tip_cards"}, new Callable<List<TipCard>>() {
      @Override
      @NonNull
      public List<TipCard> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfCropType = CursorUtil.getColumnIndexOrThrow(_cursor, "cropType");
          final int _cursorIndexOfTitleEn = CursorUtil.getColumnIndexOrThrow(_cursor, "titleEn");
          final int _cursorIndexOfTitleKn = CursorUtil.getColumnIndexOrThrow(_cursor, "titleKn");
          final int _cursorIndexOfDescriptionEn = CursorUtil.getColumnIndexOrThrow(_cursor, "descriptionEn");
          final int _cursorIndexOfDescriptionKn = CursorUtil.getColumnIndexOrThrow(_cursor, "descriptionKn");
          final int _cursorIndexOfActionType = CursorUtil.getColumnIndexOrThrow(_cursor, "actionType");
          final int _cursorIndexOfImageUrl = CursorUtil.getColumnIndexOrThrow(_cursor, "imageUrl");
          final int _cursorIndexOfDistrict = CursorUtil.getColumnIndexOrThrow(_cursor, "district");
          final int _cursorIndexOfSourceKVK = CursorUtil.getColumnIndexOrThrow(_cursor, "sourceKVK");
          final int _cursorIndexOfDateCreated = CursorUtil.getColumnIndexOrThrow(_cursor, "dateCreated");
          final int _cursorIndexOfIsFavorite = CursorUtil.getColumnIndexOrThrow(_cursor, "isFavorite");
          final List<TipCard> _result = new ArrayList<TipCard>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final TipCard _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final String _tmpCropType;
            if (_cursor.isNull(_cursorIndexOfCropType)) {
              _tmpCropType = null;
            } else {
              _tmpCropType = _cursor.getString(_cursorIndexOfCropType);
            }
            final String _tmpTitleEn;
            if (_cursor.isNull(_cursorIndexOfTitleEn)) {
              _tmpTitleEn = null;
            } else {
              _tmpTitleEn = _cursor.getString(_cursorIndexOfTitleEn);
            }
            final String _tmpTitleKn;
            if (_cursor.isNull(_cursorIndexOfTitleKn)) {
              _tmpTitleKn = null;
            } else {
              _tmpTitleKn = _cursor.getString(_cursorIndexOfTitleKn);
            }
            final String _tmpDescriptionEn;
            if (_cursor.isNull(_cursorIndexOfDescriptionEn)) {
              _tmpDescriptionEn = null;
            } else {
              _tmpDescriptionEn = _cursor.getString(_cursorIndexOfDescriptionEn);
            }
            final String _tmpDescriptionKn;
            if (_cursor.isNull(_cursorIndexOfDescriptionKn)) {
              _tmpDescriptionKn = null;
            } else {
              _tmpDescriptionKn = _cursor.getString(_cursorIndexOfDescriptionKn);
            }
            final ActionType _tmpActionType;
            final String _tmp;
            if (_cursor.isNull(_cursorIndexOfActionType)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getString(_cursorIndexOfActionType);
            }
            _tmpActionType = __converters.toActionType(_tmp);
            final String _tmpImageUrl;
            if (_cursor.isNull(_cursorIndexOfImageUrl)) {
              _tmpImageUrl = null;
            } else {
              _tmpImageUrl = _cursor.getString(_cursorIndexOfImageUrl);
            }
            final String _tmpDistrict;
            if (_cursor.isNull(_cursorIndexOfDistrict)) {
              _tmpDistrict = null;
            } else {
              _tmpDistrict = _cursor.getString(_cursorIndexOfDistrict);
            }
            final String _tmpSourceKVK;
            if (_cursor.isNull(_cursorIndexOfSourceKVK)) {
              _tmpSourceKVK = null;
            } else {
              _tmpSourceKVK = _cursor.getString(_cursorIndexOfSourceKVK);
            }
            final long _tmpDateCreated;
            _tmpDateCreated = _cursor.getLong(_cursorIndexOfDateCreated);
            final boolean _tmpIsFavorite;
            final int _tmp_1;
            _tmp_1 = _cursor.getInt(_cursorIndexOfIsFavorite);
            _tmpIsFavorite = _tmp_1 != 0;
            _item = new TipCard(_tmpId,_tmpCropType,_tmpTitleEn,_tmpTitleKn,_tmpDescriptionEn,_tmpDescriptionKn,_tmpActionType,_tmpImageUrl,_tmpDistrict,_tmpSourceKVK,_tmpDateCreated,_tmpIsFavorite);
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
  public Flow<List<TipCard>> observeFavorites() {
    final String _sql = "SELECT * FROM tip_cards WHERE isFavorite = 1 ORDER BY dateCreated DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"tip_cards"}, new Callable<List<TipCard>>() {
      @Override
      @NonNull
      public List<TipCard> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfCropType = CursorUtil.getColumnIndexOrThrow(_cursor, "cropType");
          final int _cursorIndexOfTitleEn = CursorUtil.getColumnIndexOrThrow(_cursor, "titleEn");
          final int _cursorIndexOfTitleKn = CursorUtil.getColumnIndexOrThrow(_cursor, "titleKn");
          final int _cursorIndexOfDescriptionEn = CursorUtil.getColumnIndexOrThrow(_cursor, "descriptionEn");
          final int _cursorIndexOfDescriptionKn = CursorUtil.getColumnIndexOrThrow(_cursor, "descriptionKn");
          final int _cursorIndexOfActionType = CursorUtil.getColumnIndexOrThrow(_cursor, "actionType");
          final int _cursorIndexOfImageUrl = CursorUtil.getColumnIndexOrThrow(_cursor, "imageUrl");
          final int _cursorIndexOfDistrict = CursorUtil.getColumnIndexOrThrow(_cursor, "district");
          final int _cursorIndexOfSourceKVK = CursorUtil.getColumnIndexOrThrow(_cursor, "sourceKVK");
          final int _cursorIndexOfDateCreated = CursorUtil.getColumnIndexOrThrow(_cursor, "dateCreated");
          final int _cursorIndexOfIsFavorite = CursorUtil.getColumnIndexOrThrow(_cursor, "isFavorite");
          final List<TipCard> _result = new ArrayList<TipCard>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final TipCard _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final String _tmpCropType;
            if (_cursor.isNull(_cursorIndexOfCropType)) {
              _tmpCropType = null;
            } else {
              _tmpCropType = _cursor.getString(_cursorIndexOfCropType);
            }
            final String _tmpTitleEn;
            if (_cursor.isNull(_cursorIndexOfTitleEn)) {
              _tmpTitleEn = null;
            } else {
              _tmpTitleEn = _cursor.getString(_cursorIndexOfTitleEn);
            }
            final String _tmpTitleKn;
            if (_cursor.isNull(_cursorIndexOfTitleKn)) {
              _tmpTitleKn = null;
            } else {
              _tmpTitleKn = _cursor.getString(_cursorIndexOfTitleKn);
            }
            final String _tmpDescriptionEn;
            if (_cursor.isNull(_cursorIndexOfDescriptionEn)) {
              _tmpDescriptionEn = null;
            } else {
              _tmpDescriptionEn = _cursor.getString(_cursorIndexOfDescriptionEn);
            }
            final String _tmpDescriptionKn;
            if (_cursor.isNull(_cursorIndexOfDescriptionKn)) {
              _tmpDescriptionKn = null;
            } else {
              _tmpDescriptionKn = _cursor.getString(_cursorIndexOfDescriptionKn);
            }
            final ActionType _tmpActionType;
            final String _tmp;
            if (_cursor.isNull(_cursorIndexOfActionType)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getString(_cursorIndexOfActionType);
            }
            _tmpActionType = __converters.toActionType(_tmp);
            final String _tmpImageUrl;
            if (_cursor.isNull(_cursorIndexOfImageUrl)) {
              _tmpImageUrl = null;
            } else {
              _tmpImageUrl = _cursor.getString(_cursorIndexOfImageUrl);
            }
            final String _tmpDistrict;
            if (_cursor.isNull(_cursorIndexOfDistrict)) {
              _tmpDistrict = null;
            } else {
              _tmpDistrict = _cursor.getString(_cursorIndexOfDistrict);
            }
            final String _tmpSourceKVK;
            if (_cursor.isNull(_cursorIndexOfSourceKVK)) {
              _tmpSourceKVK = null;
            } else {
              _tmpSourceKVK = _cursor.getString(_cursorIndexOfSourceKVK);
            }
            final long _tmpDateCreated;
            _tmpDateCreated = _cursor.getLong(_cursorIndexOfDateCreated);
            final boolean _tmpIsFavorite;
            final int _tmp_1;
            _tmp_1 = _cursor.getInt(_cursorIndexOfIsFavorite);
            _tmpIsFavorite = _tmp_1 != 0;
            _item = new TipCard(_tmpId,_tmpCropType,_tmpTitleEn,_tmpTitleKn,_tmpDescriptionEn,_tmpDescriptionKn,_tmpActionType,_tmpImageUrl,_tmpDistrict,_tmpSourceKVK,_tmpDateCreated,_tmpIsFavorite);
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
  public Object getLatest(final Continuation<? super TipCard> $completion) {
    final String _sql = "SELECT * FROM tip_cards ORDER BY dateCreated DESC LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<TipCard>() {
      @Override
      @Nullable
      public TipCard call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfCropType = CursorUtil.getColumnIndexOrThrow(_cursor, "cropType");
          final int _cursorIndexOfTitleEn = CursorUtil.getColumnIndexOrThrow(_cursor, "titleEn");
          final int _cursorIndexOfTitleKn = CursorUtil.getColumnIndexOrThrow(_cursor, "titleKn");
          final int _cursorIndexOfDescriptionEn = CursorUtil.getColumnIndexOrThrow(_cursor, "descriptionEn");
          final int _cursorIndexOfDescriptionKn = CursorUtil.getColumnIndexOrThrow(_cursor, "descriptionKn");
          final int _cursorIndexOfActionType = CursorUtil.getColumnIndexOrThrow(_cursor, "actionType");
          final int _cursorIndexOfImageUrl = CursorUtil.getColumnIndexOrThrow(_cursor, "imageUrl");
          final int _cursorIndexOfDistrict = CursorUtil.getColumnIndexOrThrow(_cursor, "district");
          final int _cursorIndexOfSourceKVK = CursorUtil.getColumnIndexOrThrow(_cursor, "sourceKVK");
          final int _cursorIndexOfDateCreated = CursorUtil.getColumnIndexOrThrow(_cursor, "dateCreated");
          final int _cursorIndexOfIsFavorite = CursorUtil.getColumnIndexOrThrow(_cursor, "isFavorite");
          final TipCard _result;
          if (_cursor.moveToFirst()) {
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final String _tmpCropType;
            if (_cursor.isNull(_cursorIndexOfCropType)) {
              _tmpCropType = null;
            } else {
              _tmpCropType = _cursor.getString(_cursorIndexOfCropType);
            }
            final String _tmpTitleEn;
            if (_cursor.isNull(_cursorIndexOfTitleEn)) {
              _tmpTitleEn = null;
            } else {
              _tmpTitleEn = _cursor.getString(_cursorIndexOfTitleEn);
            }
            final String _tmpTitleKn;
            if (_cursor.isNull(_cursorIndexOfTitleKn)) {
              _tmpTitleKn = null;
            } else {
              _tmpTitleKn = _cursor.getString(_cursorIndexOfTitleKn);
            }
            final String _tmpDescriptionEn;
            if (_cursor.isNull(_cursorIndexOfDescriptionEn)) {
              _tmpDescriptionEn = null;
            } else {
              _tmpDescriptionEn = _cursor.getString(_cursorIndexOfDescriptionEn);
            }
            final String _tmpDescriptionKn;
            if (_cursor.isNull(_cursorIndexOfDescriptionKn)) {
              _tmpDescriptionKn = null;
            } else {
              _tmpDescriptionKn = _cursor.getString(_cursorIndexOfDescriptionKn);
            }
            final ActionType _tmpActionType;
            final String _tmp;
            if (_cursor.isNull(_cursorIndexOfActionType)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getString(_cursorIndexOfActionType);
            }
            _tmpActionType = __converters.toActionType(_tmp);
            final String _tmpImageUrl;
            if (_cursor.isNull(_cursorIndexOfImageUrl)) {
              _tmpImageUrl = null;
            } else {
              _tmpImageUrl = _cursor.getString(_cursorIndexOfImageUrl);
            }
            final String _tmpDistrict;
            if (_cursor.isNull(_cursorIndexOfDistrict)) {
              _tmpDistrict = null;
            } else {
              _tmpDistrict = _cursor.getString(_cursorIndexOfDistrict);
            }
            final String _tmpSourceKVK;
            if (_cursor.isNull(_cursorIndexOfSourceKVK)) {
              _tmpSourceKVK = null;
            } else {
              _tmpSourceKVK = _cursor.getString(_cursorIndexOfSourceKVK);
            }
            final long _tmpDateCreated;
            _tmpDateCreated = _cursor.getLong(_cursorIndexOfDateCreated);
            final boolean _tmpIsFavorite;
            final int _tmp_1;
            _tmp_1 = _cursor.getInt(_cursorIndexOfIsFavorite);
            _tmpIsFavorite = _tmp_1 != 0;
            _result = new TipCard(_tmpId,_tmpCropType,_tmpTitleEn,_tmpTitleKn,_tmpDescriptionEn,_tmpDescriptionKn,_tmpActionType,_tmpImageUrl,_tmpDistrict,_tmpSourceKVK,_tmpDateCreated,_tmpIsFavorite);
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

  @Override
  public Object count(final Continuation<? super Integer> $completion) {
    final String _sql = "SELECT COUNT(*) FROM tip_cards";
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
