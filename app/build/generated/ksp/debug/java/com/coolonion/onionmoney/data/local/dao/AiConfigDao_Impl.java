package com.coolonion.onionmoney.data.local.dao;

import android.database.Cursor;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.coolonion.onionmoney.data.local.Converters;
import com.coolonion.onionmoney.data.local.entity.AiApiConfigEntity;
import java.lang.Class;
import java.lang.Exception;
import java.lang.Long;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.concurrent.Callable;
import javax.annotation.processing.Generated;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class AiConfigDao_Impl implements AiConfigDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<AiApiConfigEntity> __insertionAdapterOfAiApiConfigEntity;

  private final Converters __converters = new Converters();

  private final EntityDeletionOrUpdateAdapter<AiApiConfigEntity> __updateAdapterOfAiApiConfigEntity;

  public AiConfigDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfAiApiConfigEntity = new EntityInsertionAdapter<AiApiConfigEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `ai_api_configs` (`id`,`apiKey`,`apiUrl`,`modelName`,`isActive`,`lastTested`) VALUES (nullif(?, 0),?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final AiApiConfigEntity entity) {
        statement.bindLong(1, entity.getId());
        statement.bindString(2, entity.getApiKey());
        statement.bindString(3, entity.getApiUrl());
        statement.bindString(4, entity.getModelName());
        final int _tmp = entity.isActive() ? 1 : 0;
        statement.bindLong(5, _tmp);
        final Long _tmp_1 = __converters.dateToTimestamp(entity.getLastTested());
        if (_tmp_1 == null) {
          statement.bindNull(6);
        } else {
          statement.bindLong(6, _tmp_1);
        }
      }
    };
    this.__updateAdapterOfAiApiConfigEntity = new EntityDeletionOrUpdateAdapter<AiApiConfigEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `ai_api_configs` SET `id` = ?,`apiKey` = ?,`apiUrl` = ?,`modelName` = ?,`isActive` = ?,`lastTested` = ? WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final AiApiConfigEntity entity) {
        statement.bindLong(1, entity.getId());
        statement.bindString(2, entity.getApiKey());
        statement.bindString(3, entity.getApiUrl());
        statement.bindString(4, entity.getModelName());
        final int _tmp = entity.isActive() ? 1 : 0;
        statement.bindLong(5, _tmp);
        final Long _tmp_1 = __converters.dateToTimestamp(entity.getLastTested());
        if (_tmp_1 == null) {
          statement.bindNull(6);
        } else {
          statement.bindLong(6, _tmp_1);
        }
        statement.bindLong(7, entity.getId());
      }
    };
  }

  @Override
  public Object insertAiConfig(final AiApiConfigEntity config,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfAiApiConfigEntity.insert(config);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object updateAiConfig(final AiApiConfigEntity config,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __updateAdapterOfAiApiConfigEntity.handle(config);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Flow<AiApiConfigEntity> getAiConfig() {
    final String _sql = "SELECT * FROM ai_api_configs LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"ai_api_configs"}, new Callable<AiApiConfigEntity>() {
      @Override
      @Nullable
      public AiApiConfigEntity call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfApiKey = CursorUtil.getColumnIndexOrThrow(_cursor, "apiKey");
          final int _cursorIndexOfApiUrl = CursorUtil.getColumnIndexOrThrow(_cursor, "apiUrl");
          final int _cursorIndexOfModelName = CursorUtil.getColumnIndexOrThrow(_cursor, "modelName");
          final int _cursorIndexOfIsActive = CursorUtil.getColumnIndexOrThrow(_cursor, "isActive");
          final int _cursorIndexOfLastTested = CursorUtil.getColumnIndexOrThrow(_cursor, "lastTested");
          final AiApiConfigEntity _result;
          if (_cursor.moveToFirst()) {
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            final String _tmpApiKey;
            _tmpApiKey = _cursor.getString(_cursorIndexOfApiKey);
            final String _tmpApiUrl;
            _tmpApiUrl = _cursor.getString(_cursorIndexOfApiUrl);
            final String _tmpModelName;
            _tmpModelName = _cursor.getString(_cursorIndexOfModelName);
            final boolean _tmpIsActive;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsActive);
            _tmpIsActive = _tmp != 0;
            final Date _tmpLastTested;
            final Long _tmp_1;
            if (_cursor.isNull(_cursorIndexOfLastTested)) {
              _tmp_1 = null;
            } else {
              _tmp_1 = _cursor.getLong(_cursorIndexOfLastTested);
            }
            _tmpLastTested = __converters.fromTimestamp(_tmp_1);
            _result = new AiApiConfigEntity(_tmpId,_tmpApiKey,_tmpApiUrl,_tmpModelName,_tmpIsActive,_tmpLastTested);
          } else {
            _result = null;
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
