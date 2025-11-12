package com.dmg.meditacion_y_autocuidado.`data`.database

import androidx.room.EntityDeleteOrUpdateAdapter
import androidx.room.EntityInsertAdapter
import androidx.room.RoomDatabase
import androidx.room.coroutines.createFlow
import androidx.room.util.getColumnIndexOrThrow
import androidx.room.util.performSuspending
import androidx.sqlite.SQLiteStatement
import javax.`annotation`.processing.Generated
import kotlin.Int
import kotlin.Long
import kotlin.String
import kotlin.Suppress
import kotlin.Unit
import kotlin.collections.List
import kotlin.collections.MutableList
import kotlin.collections.mutableListOf
import kotlin.reflect.KClass
import kotlinx.coroutines.flow.Flow

@Generated(value = ["androidx.room.RoomProcessor"])
@Suppress(names = ["UNCHECKED_CAST", "DEPRECATION", "REDUNDANT_PROJECTION", "REMOVAL"])
public class MeditationDao_Impl(
  __db: RoomDatabase,
) : MeditationDao {
  private val __db: RoomDatabase

  private val __insertAdapterOfMeditationSession: EntityInsertAdapter<MeditationSession>

  private val __converters: Converters = Converters()

  private val __deleteAdapterOfMeditationSession: EntityDeleteOrUpdateAdapter<MeditationSession>

  private val __updateAdapterOfMeditationSession: EntityDeleteOrUpdateAdapter<MeditationSession>
  init {
    this.__db = __db
    this.__insertAdapterOfMeditationSession = object : EntityInsertAdapter<MeditationSession>() {
      protected override fun createQuery(): String = "INSERT OR REPLACE INTO `meditation_sessions` (`id`,`type`,`durationMinutes`,`date`,`mood`,`notes`) VALUES (nullif(?, 0),?,?,?,?,?)"

      protected override fun bind(statement: SQLiteStatement, entity: MeditationSession) {
        statement.bindLong(1, entity.id)
        val _tmp: String = __converters.fromSessionType(entity.type)
        statement.bindText(2, _tmp)
        statement.bindLong(3, entity.durationMinutes.toLong())
        statement.bindLong(4, entity.date)
        statement.bindLong(5, entity.mood.toLong())
        statement.bindText(6, entity.notes)
      }
    }
    this.__deleteAdapterOfMeditationSession = object : EntityDeleteOrUpdateAdapter<MeditationSession>() {
      protected override fun createQuery(): String = "DELETE FROM `meditation_sessions` WHERE `id` = ?"

      protected override fun bind(statement: SQLiteStatement, entity: MeditationSession) {
        statement.bindLong(1, entity.id)
      }
    }
    this.__updateAdapterOfMeditationSession = object : EntityDeleteOrUpdateAdapter<MeditationSession>() {
      protected override fun createQuery(): String = "UPDATE OR ABORT `meditation_sessions` SET `id` = ?,`type` = ?,`durationMinutes` = ?,`date` = ?,`mood` = ?,`notes` = ? WHERE `id` = ?"

      protected override fun bind(statement: SQLiteStatement, entity: MeditationSession) {
        statement.bindLong(1, entity.id)
        val _tmp: String = __converters.fromSessionType(entity.type)
        statement.bindText(2, _tmp)
        statement.bindLong(3, entity.durationMinutes.toLong())
        statement.bindLong(4, entity.date)
        statement.bindLong(5, entity.mood.toLong())
        statement.bindText(6, entity.notes)
        statement.bindLong(7, entity.id)
      }
    }
  }

  public override suspend fun insertSession(session: MeditationSession): Long = performSuspending(__db, false, true) { _connection ->
    val _result: Long = __insertAdapterOfMeditationSession.insertAndReturnId(_connection, session)
    _result
  }

  public override suspend fun deleteSession(session: MeditationSession): Unit = performSuspending(__db, false, true) { _connection ->
    __deleteAdapterOfMeditationSession.handle(_connection, session)
  }

  public override suspend fun updateSession(session: MeditationSession): Unit = performSuspending(__db, false, true) { _connection ->
    __updateAdapterOfMeditationSession.handle(_connection, session)
  }

  public override fun getAllSessions(): Flow<List<MeditationSession>> {
    val _sql: String = "SELECT * FROM meditation_sessions ORDER BY date DESC"
    return createFlow(__db, false, arrayOf("meditation_sessions")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfType: Int = getColumnIndexOrThrow(_stmt, "type")
        val _columnIndexOfDurationMinutes: Int = getColumnIndexOrThrow(_stmt, "durationMinutes")
        val _columnIndexOfDate: Int = getColumnIndexOrThrow(_stmt, "date")
        val _columnIndexOfMood: Int = getColumnIndexOrThrow(_stmt, "mood")
        val _columnIndexOfNotes: Int = getColumnIndexOrThrow(_stmt, "notes")
        val _result: MutableList<MeditationSession> = mutableListOf()
        while (_stmt.step()) {
          val _item: MeditationSession
          val _tmpId: Long
          _tmpId = _stmt.getLong(_columnIndexOfId)
          val _tmpType: SessionType
          val _tmp: String
          _tmp = _stmt.getText(_columnIndexOfType)
          _tmpType = __converters.toSessionType(_tmp)
          val _tmpDurationMinutes: Int
          _tmpDurationMinutes = _stmt.getLong(_columnIndexOfDurationMinutes).toInt()
          val _tmpDate: Long
          _tmpDate = _stmt.getLong(_columnIndexOfDate)
          val _tmpMood: Int
          _tmpMood = _stmt.getLong(_columnIndexOfMood).toInt()
          val _tmpNotes: String
          _tmpNotes = _stmt.getText(_columnIndexOfNotes)
          _item = MeditationSession(_tmpId,_tmpType,_tmpDurationMinutes,_tmpDate,_tmpMood,_tmpNotes)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override fun getSessionsSince(startDate: Long): Flow<List<MeditationSession>> {
    val _sql: String = """
        |
        |      SELECT * FROM meditation_sessions
        |      WHERE date >= ?
        |      ORDER BY date DESC
        |      
        """.trimMargin()
    return createFlow(__db, false, arrayOf("meditation_sessions")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindLong(_argIndex, startDate)
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfType: Int = getColumnIndexOrThrow(_stmt, "type")
        val _columnIndexOfDurationMinutes: Int = getColumnIndexOrThrow(_stmt, "durationMinutes")
        val _columnIndexOfDate: Int = getColumnIndexOrThrow(_stmt, "date")
        val _columnIndexOfMood: Int = getColumnIndexOrThrow(_stmt, "mood")
        val _columnIndexOfNotes: Int = getColumnIndexOrThrow(_stmt, "notes")
        val _result: MutableList<MeditationSession> = mutableListOf()
        while (_stmt.step()) {
          val _item: MeditationSession
          val _tmpId: Long
          _tmpId = _stmt.getLong(_columnIndexOfId)
          val _tmpType: SessionType
          val _tmp: String
          _tmp = _stmt.getText(_columnIndexOfType)
          _tmpType = __converters.toSessionType(_tmp)
          val _tmpDurationMinutes: Int
          _tmpDurationMinutes = _stmt.getLong(_columnIndexOfDurationMinutes).toInt()
          val _tmpDate: Long
          _tmpDate = _stmt.getLong(_columnIndexOfDate)
          val _tmpMood: Int
          _tmpMood = _stmt.getLong(_columnIndexOfMood).toInt()
          val _tmpNotes: String
          _tmpNotes = _stmt.getText(_columnIndexOfNotes)
          _item = MeditationSession(_tmpId,_tmpType,_tmpDurationMinutes,_tmpDate,_tmpMood,_tmpNotes)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override fun getSessionsByType(type: SessionType): Flow<List<MeditationSession>> {
    val _sql: String = "SELECT * FROM meditation_sessions WHERE type = ? ORDER BY date DESC"
    return createFlow(__db, false, arrayOf("meditation_sessions")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        val _tmp: String = __converters.fromSessionType(type)
        _stmt.bindText(_argIndex, _tmp)
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfType: Int = getColumnIndexOrThrow(_stmt, "type")
        val _columnIndexOfDurationMinutes: Int = getColumnIndexOrThrow(_stmt, "durationMinutes")
        val _columnIndexOfDate: Int = getColumnIndexOrThrow(_stmt, "date")
        val _columnIndexOfMood: Int = getColumnIndexOrThrow(_stmt, "mood")
        val _columnIndexOfNotes: Int = getColumnIndexOrThrow(_stmt, "notes")
        val _result: MutableList<MeditationSession> = mutableListOf()
        while (_stmt.step()) {
          val _item: MeditationSession
          val _tmpId: Long
          _tmpId = _stmt.getLong(_columnIndexOfId)
          val _tmpType: SessionType
          val _tmp_1: String
          _tmp_1 = _stmt.getText(_columnIndexOfType)
          _tmpType = __converters.toSessionType(_tmp_1)
          val _tmpDurationMinutes: Int
          _tmpDurationMinutes = _stmt.getLong(_columnIndexOfDurationMinutes).toInt()
          val _tmpDate: Long
          _tmpDate = _stmt.getLong(_columnIndexOfDate)
          val _tmpMood: Int
          _tmpMood = _stmt.getLong(_columnIndexOfMood).toInt()
          val _tmpNotes: String
          _tmpNotes = _stmt.getText(_columnIndexOfNotes)
          _item = MeditationSession(_tmpId,_tmpType,_tmpDurationMinutes,_tmpDate,_tmpMood,_tmpNotes)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override fun getTotalMinutesByType(startDate: Long): Flow<List<TypeDuration>> {
    val _sql: String = """
        |
        |      SELECT type, SUM(durationMinutes) as total
        |      FROM meditation_sessions
        |      WHERE date >= ?
        |      GROUP BY type
        |      
        """.trimMargin()
    return createFlow(__db, false, arrayOf("meditation_sessions")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindLong(_argIndex, startDate)
        val _columnIndexOfType: Int = 0
        val _columnIndexOfTotal: Int = 1
        val _result: MutableList<TypeDuration> = mutableListOf()
        while (_stmt.step()) {
          val _item: TypeDuration
          val _tmpType: SessionType
          val _tmp: String
          _tmp = _stmt.getText(_columnIndexOfType)
          _tmpType = __converters.toSessionType(_tmp)
          val _tmpTotal: Int
          _tmpTotal = _stmt.getLong(_columnIndexOfTotal).toInt()
          _item = TypeDuration(_tmpType,_tmpTotal)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override fun getDailyMinutes(startDate: Long): Flow<List<DailyMinutes>> {
    val _sql: String = """
        |
        |      SELECT date, SUM(durationMinutes) as totalMinutes
        |      FROM meditation_sessions
        |      WHERE date >= ?
        |      GROUP BY DATE(date / 1000, 'unixepoch')
        |      ORDER BY date ASC
        |      
        """.trimMargin()
    return createFlow(__db, false, arrayOf("meditation_sessions")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindLong(_argIndex, startDate)
        val _columnIndexOfDate: Int = 0
        val _columnIndexOfTotalMinutes: Int = 1
        val _result: MutableList<DailyMinutes> = mutableListOf()
        while (_stmt.step()) {
          val _item: DailyMinutes
          val _tmpDate: Long
          _tmpDate = _stmt.getLong(_columnIndexOfDate)
          val _tmpTotalMinutes: Int
          _tmpTotalMinutes = _stmt.getLong(_columnIndexOfTotalMinutes).toInt()
          _item = DailyMinutes(_tmpDate,_tmpTotalMinutes)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public companion object {
    public fun getRequiredConverters(): List<KClass<*>> = emptyList()
  }
}
