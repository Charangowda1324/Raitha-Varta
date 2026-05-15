package com.raithavarta.data.local;

import androidx.annotation.NonNull;
import androidx.room.DatabaseConfiguration;
import androidx.room.InvalidationTracker;
import androidx.room.RoomDatabase;
import androidx.room.RoomOpenHelper;
import androidx.room.migration.AutoMigrationSpec;
import androidx.room.migration.Migration;
import androidx.room.util.DBUtil;
import androidx.room.util.TableInfo;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteOpenHelper;
import com.raithavarta.data.local.dao.ExpertQueryDao;
import com.raithavarta.data.local.dao.ExpertQueryDao_Impl;
import com.raithavarta.data.local.dao.SuccessStoryDao;
import com.raithavarta.data.local.dao.SuccessStoryDao_Impl;
import com.raithavarta.data.local.dao.TipCardDao;
import com.raithavarta.data.local.dao.TipCardDao_Impl;
import java.lang.Class;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.annotation.processing.Generated;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class AppDatabase_Impl extends AppDatabase {
  private volatile TipCardDao _tipCardDao;

  private volatile SuccessStoryDao _successStoryDao;

  private volatile ExpertQueryDao _expertQueryDao;

  @Override
  @NonNull
  protected SupportSQLiteOpenHelper createOpenHelper(@NonNull final DatabaseConfiguration config) {
    final SupportSQLiteOpenHelper.Callback _openCallback = new RoomOpenHelper(config, new RoomOpenHelper.Delegate(1) {
      @Override
      public void createAllTables(@NonNull final SupportSQLiteDatabase db) {
        db.execSQL("CREATE TABLE IF NOT EXISTS `tip_cards` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `cropType` TEXT NOT NULL, `titleEn` TEXT NOT NULL, `titleKn` TEXT NOT NULL, `descriptionEn` TEXT NOT NULL, `descriptionKn` TEXT NOT NULL, `actionType` TEXT NOT NULL, `imageUrl` TEXT NOT NULL, `district` TEXT NOT NULL, `sourceKVK` TEXT NOT NULL, `dateCreated` INTEGER NOT NULL, `isFavorite` INTEGER NOT NULL)");
        db.execSQL("CREATE TABLE IF NOT EXISTS `success_stories` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `farmerName` TEXT NOT NULL, `village` TEXT NOT NULL, `cropType` TEXT NOT NULL, `story` TEXT NOT NULL, `photoUrl` TEXT NOT NULL, `yieldIncrease` INTEGER NOT NULL)");
        db.execSQL("CREATE TABLE IF NOT EXISTS `expert_queries` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `imagePath` TEXT NOT NULL, `aiResponse` TEXT NOT NULL, `timestamp` INTEGER NOT NULL)");
        db.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        db.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'c62e9bdc373a72031767e80ee92b552f')");
      }

      @Override
      public void dropAllTables(@NonNull final SupportSQLiteDatabase db) {
        db.execSQL("DROP TABLE IF EXISTS `tip_cards`");
        db.execSQL("DROP TABLE IF EXISTS `success_stories`");
        db.execSQL("DROP TABLE IF EXISTS `expert_queries`");
        final List<? extends RoomDatabase.Callback> _callbacks = mCallbacks;
        if (_callbacks != null) {
          for (RoomDatabase.Callback _callback : _callbacks) {
            _callback.onDestructiveMigration(db);
          }
        }
      }

      @Override
      public void onCreate(@NonNull final SupportSQLiteDatabase db) {
        final List<? extends RoomDatabase.Callback> _callbacks = mCallbacks;
        if (_callbacks != null) {
          for (RoomDatabase.Callback _callback : _callbacks) {
            _callback.onCreate(db);
          }
        }
      }

      @Override
      public void onOpen(@NonNull final SupportSQLiteDatabase db) {
        mDatabase = db;
        internalInitInvalidationTracker(db);
        final List<? extends RoomDatabase.Callback> _callbacks = mCallbacks;
        if (_callbacks != null) {
          for (RoomDatabase.Callback _callback : _callbacks) {
            _callback.onOpen(db);
          }
        }
      }

      @Override
      public void onPreMigrate(@NonNull final SupportSQLiteDatabase db) {
        DBUtil.dropFtsSyncTriggers(db);
      }

      @Override
      public void onPostMigrate(@NonNull final SupportSQLiteDatabase db) {
      }

      @Override
      @NonNull
      public RoomOpenHelper.ValidationResult onValidateSchema(
          @NonNull final SupportSQLiteDatabase db) {
        final HashMap<String, TableInfo.Column> _columnsTipCards = new HashMap<String, TableInfo.Column>(12);
        _columnsTipCards.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTipCards.put("cropType", new TableInfo.Column("cropType", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTipCards.put("titleEn", new TableInfo.Column("titleEn", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTipCards.put("titleKn", new TableInfo.Column("titleKn", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTipCards.put("descriptionEn", new TableInfo.Column("descriptionEn", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTipCards.put("descriptionKn", new TableInfo.Column("descriptionKn", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTipCards.put("actionType", new TableInfo.Column("actionType", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTipCards.put("imageUrl", new TableInfo.Column("imageUrl", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTipCards.put("district", new TableInfo.Column("district", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTipCards.put("sourceKVK", new TableInfo.Column("sourceKVK", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTipCards.put("dateCreated", new TableInfo.Column("dateCreated", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTipCards.put("isFavorite", new TableInfo.Column("isFavorite", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysTipCards = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesTipCards = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoTipCards = new TableInfo("tip_cards", _columnsTipCards, _foreignKeysTipCards, _indicesTipCards);
        final TableInfo _existingTipCards = TableInfo.read(db, "tip_cards");
        if (!_infoTipCards.equals(_existingTipCards)) {
          return new RoomOpenHelper.ValidationResult(false, "tip_cards(com.raithavarta.data.local.entity.TipCard).\n"
                  + " Expected:\n" + _infoTipCards + "\n"
                  + " Found:\n" + _existingTipCards);
        }
        final HashMap<String, TableInfo.Column> _columnsSuccessStories = new HashMap<String, TableInfo.Column>(7);
        _columnsSuccessStories.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSuccessStories.put("farmerName", new TableInfo.Column("farmerName", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSuccessStories.put("village", new TableInfo.Column("village", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSuccessStories.put("cropType", new TableInfo.Column("cropType", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSuccessStories.put("story", new TableInfo.Column("story", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSuccessStories.put("photoUrl", new TableInfo.Column("photoUrl", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSuccessStories.put("yieldIncrease", new TableInfo.Column("yieldIncrease", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysSuccessStories = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesSuccessStories = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoSuccessStories = new TableInfo("success_stories", _columnsSuccessStories, _foreignKeysSuccessStories, _indicesSuccessStories);
        final TableInfo _existingSuccessStories = TableInfo.read(db, "success_stories");
        if (!_infoSuccessStories.equals(_existingSuccessStories)) {
          return new RoomOpenHelper.ValidationResult(false, "success_stories(com.raithavarta.data.local.entity.SuccessStory).\n"
                  + " Expected:\n" + _infoSuccessStories + "\n"
                  + " Found:\n" + _existingSuccessStories);
        }
        final HashMap<String, TableInfo.Column> _columnsExpertQueries = new HashMap<String, TableInfo.Column>(4);
        _columnsExpertQueries.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsExpertQueries.put("imagePath", new TableInfo.Column("imagePath", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsExpertQueries.put("aiResponse", new TableInfo.Column("aiResponse", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsExpertQueries.put("timestamp", new TableInfo.Column("timestamp", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysExpertQueries = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesExpertQueries = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoExpertQueries = new TableInfo("expert_queries", _columnsExpertQueries, _foreignKeysExpertQueries, _indicesExpertQueries);
        final TableInfo _existingExpertQueries = TableInfo.read(db, "expert_queries");
        if (!_infoExpertQueries.equals(_existingExpertQueries)) {
          return new RoomOpenHelper.ValidationResult(false, "expert_queries(com.raithavarta.data.local.entity.ExpertQuery).\n"
                  + " Expected:\n" + _infoExpertQueries + "\n"
                  + " Found:\n" + _existingExpertQueries);
        }
        return new RoomOpenHelper.ValidationResult(true, null);
      }
    }, "c62e9bdc373a72031767e80ee92b552f", "6e071ca48b58dc47a4f287c21e03c665");
    final SupportSQLiteOpenHelper.Configuration _sqliteConfig = SupportSQLiteOpenHelper.Configuration.builder(config.context).name(config.name).callback(_openCallback).build();
    final SupportSQLiteOpenHelper _helper = config.sqliteOpenHelperFactory.create(_sqliteConfig);
    return _helper;
  }

  @Override
  @NonNull
  protected InvalidationTracker createInvalidationTracker() {
    final HashMap<String, String> _shadowTablesMap = new HashMap<String, String>(0);
    final HashMap<String, Set<String>> _viewTables = new HashMap<String, Set<String>>(0);
    return new InvalidationTracker(this, _shadowTablesMap, _viewTables, "tip_cards","success_stories","expert_queries");
  }

  @Override
  public void clearAllTables() {
    super.assertNotMainThread();
    final SupportSQLiteDatabase _db = super.getOpenHelper().getWritableDatabase();
    try {
      super.beginTransaction();
      _db.execSQL("DELETE FROM `tip_cards`");
      _db.execSQL("DELETE FROM `success_stories`");
      _db.execSQL("DELETE FROM `expert_queries`");
      super.setTransactionSuccessful();
    } finally {
      super.endTransaction();
      _db.query("PRAGMA wal_checkpoint(FULL)").close();
      if (!_db.inTransaction()) {
        _db.execSQL("VACUUM");
      }
    }
  }

  @Override
  @NonNull
  protected Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
    final HashMap<Class<?>, List<Class<?>>> _typeConvertersMap = new HashMap<Class<?>, List<Class<?>>>();
    _typeConvertersMap.put(TipCardDao.class, TipCardDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(SuccessStoryDao.class, SuccessStoryDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(ExpertQueryDao.class, ExpertQueryDao_Impl.getRequiredConverters());
    return _typeConvertersMap;
  }

  @Override
  @NonNull
  public Set<Class<? extends AutoMigrationSpec>> getRequiredAutoMigrationSpecs() {
    final HashSet<Class<? extends AutoMigrationSpec>> _autoMigrationSpecsSet = new HashSet<Class<? extends AutoMigrationSpec>>();
    return _autoMigrationSpecsSet;
  }

  @Override
  @NonNull
  public List<Migration> getAutoMigrations(
      @NonNull final Map<Class<? extends AutoMigrationSpec>, AutoMigrationSpec> autoMigrationSpecs) {
    final List<Migration> _autoMigrations = new ArrayList<Migration>();
    return _autoMigrations;
  }

  @Override
  public TipCardDao tipCardDao() {
    if (_tipCardDao != null) {
      return _tipCardDao;
    } else {
      synchronized(this) {
        if(_tipCardDao == null) {
          _tipCardDao = new TipCardDao_Impl(this);
        }
        return _tipCardDao;
      }
    }
  }

  @Override
  public SuccessStoryDao successStoryDao() {
    if (_successStoryDao != null) {
      return _successStoryDao;
    } else {
      synchronized(this) {
        if(_successStoryDao == null) {
          _successStoryDao = new SuccessStoryDao_Impl(this);
        }
        return _successStoryDao;
      }
    }
  }

  @Override
  public ExpertQueryDao expertQueryDao() {
    if (_expertQueryDao != null) {
      return _expertQueryDao;
    } else {
      synchronized(this) {
        if(_expertQueryDao == null) {
          _expertQueryDao = new ExpertQueryDao_Impl(this);
        }
        return _expertQueryDao;
      }
    }
  }
}
