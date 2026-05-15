package com.paryavaran.kavalu.data.database.dao;

import android.database.Cursor;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.LiveData;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.paryavaran.kavalu.data.database.entities.User;
import java.lang.Class;
import java.lang.Exception;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import javax.annotation.processing.Generated;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class UserDao_Impl implements UserDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<User> __insertionAdapterOfUser;

  private final EntityDeletionOrUpdateAdapter<User> __updateAdapterOfUser;

  private final SharedSQLiteStatement __preparedStmtOfAddEcoKarmaPoints;

  private final SharedSQLiteStatement __preparedStmtOfIncrementTotalReports;

  private final SharedSQLiteStatement __preparedStmtOfIncrementCleanedReports;

  private final SharedSQLiteStatement __preparedStmtOfIncrementPendingReports;

  private final SharedSQLiteStatement __preparedStmtOfMovePendingToCleaned;

  public UserDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfUser = new EntityInsertionAdapter<User>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR IGNORE INTO `users` (`id`,`total_eco_karma`,`total_reports`,`cleaned_reports`,`pending_reports`,`level`,`member_since`) VALUES (?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final User entity) {
        statement.bindLong(1, entity.getId());
        statement.bindLong(2, entity.getTotalEcoKarma());
        statement.bindLong(3, entity.getTotalReports());
        statement.bindLong(4, entity.getCleanedReports());
        statement.bindLong(5, entity.getPendingReports());
        statement.bindLong(6, entity.getLevel());
        statement.bindLong(7, entity.getMemberSince());
      }
    };
    this.__updateAdapterOfUser = new EntityDeletionOrUpdateAdapter<User>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `users` SET `id` = ?,`total_eco_karma` = ?,`total_reports` = ?,`cleaned_reports` = ?,`pending_reports` = ?,`level` = ?,`member_since` = ? WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final User entity) {
        statement.bindLong(1, entity.getId());
        statement.bindLong(2, entity.getTotalEcoKarma());
        statement.bindLong(3, entity.getTotalReports());
        statement.bindLong(4, entity.getCleanedReports());
        statement.bindLong(5, entity.getPendingReports());
        statement.bindLong(6, entity.getLevel());
        statement.bindLong(7, entity.getMemberSince());
        statement.bindLong(8, entity.getId());
      }
    };
    this.__preparedStmtOfAddEcoKarmaPoints = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE users SET total_eco_karma = total_eco_karma + ? WHERE id = 1";
        return _query;
      }
    };
    this.__preparedStmtOfIncrementTotalReports = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE users SET total_reports = total_reports + 1 WHERE id = 1";
        return _query;
      }
    };
    this.__preparedStmtOfIncrementCleanedReports = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE users SET cleaned_reports = cleaned_reports + 1 WHERE id = 1";
        return _query;
      }
    };
    this.__preparedStmtOfIncrementPendingReports = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE users SET pending_reports = pending_reports + 1 WHERE id = 1";
        return _query;
      }
    };
    this.__preparedStmtOfMovePendingToCleaned = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE users SET pending_reports = MAX(pending_reports - 1, 0), cleaned_reports = cleaned_reports + 1 WHERE id = 1";
        return _query;
      }
    };
  }

  @Override
  public Object insertUser(final User user, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfUser.insert(user);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object updateUser(final User user, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __updateAdapterOfUser.handle(user);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object addEcoKarmaPoints(final int points, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfAddEcoKarmaPoints.acquire();
        int _argIndex = 1;
        _stmt.bindLong(_argIndex, points);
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
          __preparedStmtOfAddEcoKarmaPoints.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Object incrementTotalReports(final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfIncrementTotalReports.acquire();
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
          __preparedStmtOfIncrementTotalReports.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Object incrementCleanedReports(final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfIncrementCleanedReports.acquire();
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
          __preparedStmtOfIncrementCleanedReports.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Object incrementPendingReports(final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfIncrementPendingReports.acquire();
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
          __preparedStmtOfIncrementPendingReports.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Object movePendingToCleaned(final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfMovePendingToCleaned.acquire();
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
          __preparedStmtOfMovePendingToCleaned.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public LiveData<User> getUser() {
    final String _sql = "SELECT * FROM users WHERE id = 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return __db.getInvalidationTracker().createLiveData(new String[] {"users"}, false, new Callable<User>() {
      @Override
      @Nullable
      public User call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfTotalEcoKarma = CursorUtil.getColumnIndexOrThrow(_cursor, "total_eco_karma");
          final int _cursorIndexOfTotalReports = CursorUtil.getColumnIndexOrThrow(_cursor, "total_reports");
          final int _cursorIndexOfCleanedReports = CursorUtil.getColumnIndexOrThrow(_cursor, "cleaned_reports");
          final int _cursorIndexOfPendingReports = CursorUtil.getColumnIndexOrThrow(_cursor, "pending_reports");
          final int _cursorIndexOfLevel = CursorUtil.getColumnIndexOrThrow(_cursor, "level");
          final int _cursorIndexOfMemberSince = CursorUtil.getColumnIndexOrThrow(_cursor, "member_since");
          final User _result;
          if (_cursor.moveToFirst()) {
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final int _tmpTotalEcoKarma;
            _tmpTotalEcoKarma = _cursor.getInt(_cursorIndexOfTotalEcoKarma);
            final int _tmpTotalReports;
            _tmpTotalReports = _cursor.getInt(_cursorIndexOfTotalReports);
            final int _tmpCleanedReports;
            _tmpCleanedReports = _cursor.getInt(_cursorIndexOfCleanedReports);
            final int _tmpPendingReports;
            _tmpPendingReports = _cursor.getInt(_cursorIndexOfPendingReports);
            final int _tmpLevel;
            _tmpLevel = _cursor.getInt(_cursorIndexOfLevel);
            final long _tmpMemberSince;
            _tmpMemberSince = _cursor.getLong(_cursorIndexOfMemberSince);
            _result = new User(_tmpId,_tmpTotalEcoKarma,_tmpTotalReports,_tmpCleanedReports,_tmpPendingReports,_tmpLevel,_tmpMemberSince);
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
