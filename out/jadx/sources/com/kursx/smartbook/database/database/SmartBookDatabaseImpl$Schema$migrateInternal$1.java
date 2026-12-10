package com.kursx.smartbook.database.database;

import app.cash.sqldelight.p011db.QueryResult;
import app.cash.sqldelight.p011db.SqlDriver;
import com.google.api.Service;
import com.google.protobuf.DescriptorProtos;
import com.json.InterfaceC13347c3;
import io.appmetrica.analytics.impl.C24020c9;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, m150671d2 = {"<anonymous>", ""}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.database.database.SmartBookDatabaseImpl$Schema$migrateInternal$1", m151441f = "SmartBookDatabaseImpl.kt", m151442l = {145, 147, 149, 153, 158, 160, 161, 165, 167, 169, 171, 173, 175, 177, 182, 185, 190, 193, 198, InterfaceC13347c3.c.b.INSTANCE_LOAD, InterfaceC13347c3.c.b.INSTANCE_NOT_FOUND_IN_LOAD, 209, 214, 217, 220, 223, 226, 229, 233, 234, 239, 242, 247, 252, 255, 260, 265, 268, 271, 278, 281, 288, 291, 293, 296, 299, 302, 305}, m151443m = "invokeSuspend")
final class SmartBookDatabaseImpl$Schema$migrateInternal$1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f107453l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ long f107454m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ long f107455n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ SqlDriver f107456o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SmartBookDatabaseImpl$Schema$migrateInternal$1(long j3, long j4, SqlDriver sqlDriver, Continuation continuation) {
        super(1, continuation);
        this.f107454m = j3;
        this.f107455n = j4;
        this.f107456o = sqlDriver;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new SmartBookDatabaseImpl$Schema$migrateInternal$1(this.f107454m, this.f107455n, this.f107456o, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation continuation) {
        return ((SmartBookDatabaseImpl$Schema$migrateInternal$1) create(continuation)).invokeSuspend(Unit.f175455a);
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0244 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:105:0x025d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:108:0x0276 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:111:0x028f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:114:0x0298  */
    /* JADX WARN: Code duplicated, block: B:121:0x02cf A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:124:0x02d8  */
    /* JADX WARN: Code duplicated, block: B:131:0x030f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:134:0x0318  */
    /* JADX WARN: Code duplicated, block: B:141:0x034f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:144:0x0358  */
    /* JADX WARN: Code duplicated, block: B:151:0x038f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:154:0x0398  */
    /* JADX WARN: Code duplicated, block: B:161:0x03cf A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:164:0x03e8 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:167:0x0401 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:170:0x041a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:173:0x0433 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:176:0x043c  */
    /* JADX WARN: Code duplicated, block: B:183:0x0473 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:186:0x047c  */
    /* JADX WARN: Code duplicated, block: B:193:0x04b3 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:196:0x04bc  */
    /* JADX WARN: Code duplicated, block: B:200:0x04da A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:203:0x04e3  */
    /* JADX WARN: Code duplicated, block: B:210:0x051a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:213:0x0523  */
    /* JADX WARN: Code duplicated, block: B:217:0x0541 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:220:0x054a  */
    /* JADX WARN: Code duplicated, block: B:227:0x0581 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:230:0x058a  */
    /* JADX WARN: Code duplicated, block: B:234:0x05a8 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:237:0x05b3  */
    /* JADX WARN: Code duplicated, block: B:244:0x05e8 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:247:0x05f3  */
    /* JADX WARN: Code duplicated, block: B:251:0x060f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:254:0x0628 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:257:0x0641 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:260:0x065a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:263:0x0673 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:266:0x068c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:269:0x06a5 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:63:0x013e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:66:0x0156 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:69:0x015f  */
    /* JADX WARN: Code duplicated, block: B:73:0x017c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:76:0x0185  */
    /* JADX WARN: Code duplicated, block: B:83:0x01ba A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:86:0x01d2 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:89:0x01db  */
    /* JADX WARN: Code duplicated, block: B:96:0x0212 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:99:0x022b A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        QueryResult queryResultM42652a;
        QueryResult queryResultM42652a2;
        QueryResult queryResultM42652a3;
        QueryResult queryResultM42652a4;
        QueryResult queryResultM42652a5;
        QueryResult queryResultM42652a6;
        QueryResult queryResultM42652a7;
        QueryResult queryResultM42652a8;
        QueryResult queryResultM42652a9;
        QueryResult queryResultM42652a10;
        QueryResult queryResultM42652a11;
        QueryResult queryResultM42652a12;
        QueryResult queryResultM42652a13;
        QueryResult queryResultM42652a14;
        QueryResult queryResultM42652a15;
        QueryResult queryResultM42652a16;
        QueryResult queryResultM42652a17;
        QueryResult queryResultM42652a18;
        QueryResult queryResultM42652a19;
        QueryResult queryResultM42652a20;
        QueryResult queryResultM42652a21;
        QueryResult queryResultM42652a22;
        QueryResult queryResultM42652a23;
        QueryResult queryResultM42652a24;
        QueryResult queryResultM42652a25;
        QueryResult queryResultM42652a26;
        QueryResult queryResultM42652a27;
        long j3;
        QueryResult queryResultM42652a28;
        long j4;
        QueryResult queryResultM42652a29;
        QueryResult queryResultM42652a30;
        QueryResult queryResultM42652a31;
        QueryResult queryResultM42652a32;
        QueryResult queryResultM42652a33;
        QueryResult queryResultM42652a34;
        QueryResult queryResultM42652a35;
        Object objF = IntrinsicsKt.m151432f();
        switch (this.f107453l) {
            case 0:
                ResultKt.m150695b(obj);
                if (this.f107454m <= 1 && this.f107455n > 1) {
                    QueryResult queryResultM42652a36 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "ALTER TABLE book_statistics ADD COLUMN clicks INTEGER NOT NULL DEFAULT 0", 0, null, 8, null);
                    this.f107453l = 1;
                    if (queryResultM42652a36.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "ALTER TABLE book_statistics ADD COLUMN finished INTEGER NOT NULL DEFAULT 0", 0, null, 8, null);
                    this.f107453l = 2;
                    if (queryResultM42652a.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a2 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "DELETE FROM book_statistics WHERE file_name == '' OR time < 300", 0, null, 8, null);
                    this.f107453l = 3;
                    if (queryResultM42652a2.mo42628d(this) == objF) {
                        return objF;
                    }
                    if (this.f107454m <= 2) {
                        queryResultM42652a3 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "ALTER TABLE book_statistics ADD COLUMN sent INTEGER NOT NULL DEFAULT 0", 0, null, 8, null);
                        this.f107453l = 4;
                        if (queryResultM42652a3.mo42628d(this) == objF) {
                            return objF;
                        }
                    }
                } else if (this.f107454m <= 2 && this.f107455n > 2) {
                    queryResultM42652a3 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "ALTER TABLE book_statistics ADD COLUMN sent INTEGER NOT NULL DEFAULT 0", 0, null, 8, null);
                    this.f107453l = 4;
                    if (queryResultM42652a3.mo42628d(this) == objF) {
                        return objF;
                    }
                }
                if (this.f107454m <= 3 || this.f107455n <= 3) {
                    if (this.f107454m > 4 && this.f107455n > 4) {
                        QueryResult queryResultM42652a37 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "UPDATE book_statistics SET file_name = REPLACE(file_name, '/','')", 0, null, 8, null);
                        this.f107453l = 8;
                        if (queryResultM42652a37.mo42628d(this) == objF) {
                            return objF;
                        }
                        queryResultM42652a6 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "UPDATE book_statistics SET file_name = REPLACE(file_name, '#','')", 0, null, 8, null);
                        this.f107453l = 9;
                        if (queryResultM42652a6.mo42628d(this) == objF) {
                            return objF;
                        }
                        queryResultM42652a7 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "UPDATE book_statistics SET file_name = REPLACE(file_name, '$','')", 0, null, 8, null);
                        this.f107453l = 10;
                        if (queryResultM42652a7.mo42628d(this) == objF) {
                            return objF;
                        }
                        queryResultM42652a8 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "UPDATE book_statistics SET file_name = REPLACE(file_name, '\\\\','')", 0, null, 8, null);
                        this.f107453l = 11;
                        if (queryResultM42652a8.mo42628d(this) == objF) {
                            return objF;
                        }
                        queryResultM42652a9 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "UPDATE book_statistics SET file_name = REPLACE(file_name, '[','')", 0, null, 8, null);
                        this.f107453l = 12;
                        if (queryResultM42652a9.mo42628d(this) == objF) {
                            return objF;
                        }
                        queryResultM42652a10 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "UPDATE book_statistics SET file_name = REPLACE(file_name, ']','')", 0, null, 8, null);
                        this.f107453l = 13;
                        if (queryResultM42652a10.mo42628d(this) == objF) {
                            return objF;
                        }
                        queryResultM42652a11 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "UPDATE book_statistics SET file_name = REPLACE(file_name, '\\\\','')", 0, null, 8, null);
                        this.f107453l = 14;
                        if (queryResultM42652a11.mo42628d(this) == objF) {
                            return objF;
                        }
                    }
                    if (this.f107454m <= 6 || this.f107455n <= 6) {
                        if (this.f107454m > 7 && this.f107455n > 7) {
                            QueryResult queryResultM42652a38 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE TABLE recommendation (_id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, word TEXT NOT NULL, language TEXT NOT NULL, count INTEGER NOT NULL DEFAULT 1)", 0, null, 8, null);
                            this.f107453l = 19;
                            if (queryResultM42652a38.mo42628d(this) == objF) {
                                return objF;
                            }
                            queryResultM42652a14 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE UNIQUE INDEX recommendation_index ON recommendation (word, language)", 0, null, 8, null);
                            this.f107453l = 20;
                            if (queryResultM42652a14.mo42628d(this) == objF) {
                                return objF;
                            }
                        }
                        if (this.f107454m <= 9 || this.f107455n <= 9) {
                            if (this.f107454m > 10 && this.f107455n > 10) {
                                QueryResult queryResultM42652a39 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "ALTER TABLE `reading_time` ADD COLUMN `clicks` INTEGER NOT NULL DEFAULT 0", 0, null, 8, null);
                                this.f107453l = 29;
                                if (queryResultM42652a39.mo42628d(this) == objF) {
                                    return objF;
                                }
                                queryResultM42652a21 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "DROP INDEX `reading_time_id_index`", 0, null, 8, null);
                                this.f107453l = 30;
                                if (queryResultM42652a21.mo42628d(this) == objF) {
                                    return objF;
                                }
                            }
                            if (this.f107454m <= 12 && this.f107455n > 12) {
                                queryResultM42652a23 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE TABLE IF NOT EXISTS `notification` (`title` TEXT, `description` TEXT NOT NULL, `image` TEXT,`link` TEXT, `_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL)", 0, null, 8, null);
                                this.f107453l = 33;
                                if (queryResultM42652a23.mo42628d(this) == objF) {
                                    return objF;
                                }
                            }
                            if (this.f107454m > 13 && this.f107455n > 13) {
                                QueryResult queryResultM42652a40 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE TABLE IF NOT EXISTS `text_translation` (`hash` TEXT NOT NULL, `translator` TEXT NOT NULL, `direction` TEXT NOT NULL, `translation` TEXT NOT NULL, `temporary` INTEGER NOT NULL, `_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL)", 0, null, 8, null);
                                this.f107453l = 34;
                                if (queryResultM42652a40.mo42628d(this) == objF) {
                                    return objF;
                                }
                                queryResultM42652a24 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE UNIQUE INDEX IF NOT EXISTS `text_translation_index` ON `text_translation` (`hash`, `direction`, `translator`)", 0, null, 8, null);
                                this.f107453l = 35;
                                if (queryResultM42652a24.mo42628d(this) == objF) {
                                    return objF;
                                }
                                if (this.f107454m <= 14) {
                                    queryResultM42652a25 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "ALTER TABLE `notification` ADD COLUMN `receive_date` TEXT NOT NULL DEFAULT '2024-01-01'", 0, null, 8, null);
                                    this.f107453l = 36;
                                    if (queryResultM42652a25.mo42628d(this) == objF) {
                                        return objF;
                                    }
                                }
                            } else if (this.f107454m <= 14 && this.f107455n > 14) {
                                queryResultM42652a25 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "ALTER TABLE `notification` ADD COLUMN `receive_date` TEXT NOT NULL DEFAULT '2024-01-01'", 0, null, 8, null);
                                this.f107453l = 36;
                                if (queryResultM42652a25.mo42628d(this) == objF) {
                                    return objF;
                                }
                            }
                            if (this.f107454m > 15 && this.f107455n > 15) {
                                QueryResult queryResultM42652a41 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE TABLE IF NOT EXISTS `dividing` (`book_id` INTEGER NOT NULL,`chapter` TEXT NOT NULL,`indexes` TEXT NOT NULL,`type` INTEGER NOT NULL,`_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL)", 0, null, 8, null);
                                this.f107453l = 37;
                                if (queryResultM42652a41.mo42628d(this) == objF) {
                                    return objF;
                                }
                                queryResultM42652a26 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE UNIQUE INDEX IF NOT EXISTS `dividing_index` ON `dividing` (`book_id`, `type`, `chapter`)", 0, null, 8, null);
                                this.f107453l = 38;
                                if (queryResultM42652a26.mo42628d(this) == objF) {
                                    return objF;
                                }
                                if (this.f107454m <= 16) {
                                    queryResultM42652a27 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "DELETE FROM dividing", 0, null, 8, null);
                                    this.f107453l = 39;
                                    if (queryResultM42652a27.mo42628d(this) == objF) {
                                        return objF;
                                    }
                                }
                            } else if (this.f107454m <= 16 && this.f107455n > 16) {
                                queryResultM42652a27 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "DELETE FROM dividing", 0, null, 8, null);
                                this.f107453l = 39;
                                if (queryResultM42652a27.mo42628d(this) == objF) {
                                    return objF;
                                }
                            }
                            j3 = this.f107454m;
                            long j5 = this.f107455n;
                            if (j3 <= 18 || j5 <= 18) {
                                j4 = this.f107454m;
                                long j6 = this.f107455n;
                                if (j4 <= 20 && j6 > 20) {
                                    queryResultM42652a29 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "INSERT INTO reading_time_v2 (book,  translation, seconds, clicks, sent, day) SELECT book, translation, seconds, clicks, sent, day || \"!\" FROM reading_time_v2 GROUP BY book, translation, day HAVING COUNT(*) > 1", 0, null, 8, null);
                                    this.f107453l = 42;
                                    if (queryResultM42652a29.mo42628d(this) == objF) {
                                        return objF;
                                    }
                                    queryResultM42652a30 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "DELETE FROM reading_time_v2 WHERE book || translation || day IN (SELECT book || translation || day  FROM reading_time_v2 GROUP BY  book, translation, day HAVING  COUNT(*) > 1)", 0, null, 8, null);
                                    this.f107453l = 43;
                                    if (queryResultM42652a30.mo42628d(this) == objF) {
                                        return objF;
                                    }
                                    queryResultM42652a31 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "UPDATE reading_time_v2 SET day = SUBSTR(day, 0, 11) WHERE day LIKE \"%!\"", 0, null, 8, null);
                                    this.f107453l = 44;
                                    if (queryResultM42652a31.mo42628d(this) == objF) {
                                        return objF;
                                    }
                                    queryResultM42652a32 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE INDEX IF NOT EXISTS `reading_time_book_index_v2` ON `reading_time_v2` (`book`)", 0, null, 8, null);
                                    this.f107453l = 45;
                                    if (queryResultM42652a32.mo42628d(this) == objF) {
                                        return objF;
                                    }
                                    queryResultM42652a33 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE INDEX IF NOT EXISTS `reading_time_day_index` ON `reading_time_v2` (`day`)", 0, null, 8, null);
                                    this.f107453l = 46;
                                    if (queryResultM42652a33.mo42628d(this) == objF) {
                                        return objF;
                                    }
                                    queryResultM42652a34 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE INDEX IF NOT EXISTS `reading_time_day_sent_index` ON `reading_time_v2` (`day`, `sent`)", 0, null, 8, null);
                                    this.f107453l = 47;
                                    if (queryResultM42652a34.mo42628d(this) == objF) {
                                        return objF;
                                    }
                                    queryResultM42652a35 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE UNIQUE INDEX IF NOT EXISTS `reading_time_unique_index_v2` ON `reading_time_v2` (`book`, `day`, `translation`)", 0, null, 8, null);
                                    this.f107453l = 48;
                                    if (queryResultM42652a35.mo42628d(this) == objF) {
                                        return objF;
                                    }
                                }
                            } else {
                                QueryResult queryResultM42652a42 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE TABLE `reading_time_v2` (`book` TEXT NOT NULL, `translation` TEXT NOT NULL, `seconds` INTEGER NOT NULL, `clicks` INTEGER NOT NULL, `sent` INTEGER NOT NULL, `_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `day` TEXT NOT NULL)", 0, null, 8, null);
                                this.f107453l = 40;
                                if (queryResultM42652a42.mo42628d(this) == objF) {
                                    return objF;
                                }
                                queryResultM42652a28 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "INSERT INTO `reading_time_v2` SELECT `book`, `translation`, `seconds`, `clicks`, `sent`, `_id`, `date` FROM `reading_time`", 0, null, 8, null);
                                this.f107453l = 41;
                                if (queryResultM42652a28.mo42628d(this) == objF) {
                                    return objF;
                                }
                                j4 = this.f107454m;
                                long j7 = this.f107455n;
                                if (j4 <= 20) {
                                    queryResultM42652a29 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "INSERT INTO reading_time_v2 (book,  translation, seconds, clicks, sent, day) SELECT book, translation, seconds, clicks, sent, day || \"!\" FROM reading_time_v2 GROUP BY book, translation, day HAVING COUNT(*) > 1", 0, null, 8, null);
                                    this.f107453l = 42;
                                    if (queryResultM42652a29.mo42628d(this) == objF) {
                                        return objF;
                                    }
                                    queryResultM42652a30 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "DELETE FROM reading_time_v2 WHERE book || translation || day IN (SELECT book || translation || day  FROM reading_time_v2 GROUP BY  book, translation, day HAVING  COUNT(*) > 1)", 0, null, 8, null);
                                    this.f107453l = 43;
                                    if (queryResultM42652a30.mo42628d(this) == objF) {
                                        return objF;
                                    }
                                    queryResultM42652a31 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "UPDATE reading_time_v2 SET day = SUBSTR(day, 0, 11) WHERE day LIKE \"%!\"", 0, null, 8, null);
                                    this.f107453l = 44;
                                    if (queryResultM42652a31.mo42628d(this) == objF) {
                                        return objF;
                                    }
                                    queryResultM42652a32 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE INDEX IF NOT EXISTS `reading_time_book_index_v2` ON `reading_time_v2` (`book`)", 0, null, 8, null);
                                    this.f107453l = 45;
                                    if (queryResultM42652a32.mo42628d(this) == objF) {
                                        return objF;
                                    }
                                    queryResultM42652a33 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE INDEX IF NOT EXISTS `reading_time_day_index` ON `reading_time_v2` (`day`)", 0, null, 8, null);
                                    this.f107453l = 46;
                                    if (queryResultM42652a33.mo42628d(this) == objF) {
                                        return objF;
                                    }
                                    queryResultM42652a34 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE INDEX IF NOT EXISTS `reading_time_day_sent_index` ON `reading_time_v2` (`day`, `sent`)", 0, null, 8, null);
                                    this.f107453l = 47;
                                    if (queryResultM42652a34.mo42628d(this) == objF) {
                                        return objF;
                                    }
                                    queryResultM42652a35 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE UNIQUE INDEX IF NOT EXISTS `reading_time_unique_index_v2` ON `reading_time_v2` (`book`, `day`, `translation`)", 0, null, 8, null);
                                    this.f107453l = 48;
                                    if (queryResultM42652a35.mo42628d(this) == objF) {
                                        return objF;
                                    }
                                }
                            }
                            return Unit.f175455a;
                        }
                        QueryResult queryResultM42652a43 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE TABLE IF NOT EXISTS `reading_time` (`book` TEXT NOT NULL, `translation` TEXT NOT NULL, `seconds` INTEGER NOT NULL, `date` TEXT NOT NULL, `sent` INTEGER NOT NULL, `_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL)", 0, null, 8, null);
                        this.f107453l = 23;
                        if (queryResultM42652a43.mo42628d(this) == objF) {
                            return objF;
                        }
                        queryResultM42652a16 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE UNIQUE INDEX IF NOT EXISTS `reading_time_unique_index` ON `reading_time` (`book`, `date`, `translation`)", 0, null, 8, null);
                        this.f107453l = 24;
                        if (queryResultM42652a16.mo42628d(this) == objF) {
                            return objF;
                        }
                        queryResultM42652a17 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE INDEX IF NOT EXISTS `reading_time_book_index` ON `reading_time` (`book`)", 0, null, 8, null);
                        this.f107453l = 25;
                        if (queryResultM42652a17.mo42628d(this) == objF) {
                            return objF;
                        }
                        queryResultM42652a18 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE INDEX IF NOT EXISTS `reading_time_date_index` ON `reading_time` (`date`)", 0, null, 8, null);
                        this.f107453l = 26;
                        if (queryResultM42652a18.mo42628d(this) == objF) {
                            return objF;
                        }
                        queryResultM42652a19 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE INDEX IF NOT EXISTS `reading_time_date_sent_index` ON `reading_time` (`date`, `sent`)", 0, null, 8, null);
                        this.f107453l = 27;
                        if (queryResultM42652a19.mo42628d(this) == objF) {
                            return objF;
                        }
                        queryResultM42652a20 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE INDEX IF NOT EXISTS `reading_time_id_index` ON `reading_time` (`_id`)", 0, null, 8, null);
                        this.f107453l = 28;
                        if (queryResultM42652a20.mo42628d(this) == objF) {
                            return objF;
                        }
                        if (this.f107454m > 10) {
                        }
                        if (this.f107454m > 11 && this.f107455n > 11) {
                            QueryResult queryResultM42652a44 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE TABLE IF NOT EXISTS `known_word` (`word` TEXT NOT NULL, `language` TEXT NOT NULL, `_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL)", 0, null, 8, null);
                            this.f107453l = 31;
                            if (queryResultM42652a44.mo42628d(this) == objF) {
                                return objF;
                            }
                            queryResultM42652a22 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE UNIQUE INDEX IF NOT EXISTS `known_word_index` ON `known_word` (`word`, `language`)", 0, null, 8, null);
                            this.f107453l = 32;
                            if (queryResultM42652a22.mo42628d(this) == objF) {
                                return objF;
                            }
                            if (this.f107454m <= 12) {
                                queryResultM42652a23 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE TABLE IF NOT EXISTS `notification` (`title` TEXT, `description` TEXT NOT NULL, `image` TEXT,`link` TEXT, `_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL)", 0, null, 8, null);
                                this.f107453l = 33;
                                if (queryResultM42652a23.mo42628d(this) == objF) {
                                    return objF;
                                }
                            }
                        } else if (this.f107454m <= 12) {
                            queryResultM42652a23 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE TABLE IF NOT EXISTS `notification` (`title` TEXT, `description` TEXT NOT NULL, `image` TEXT,`link` TEXT, `_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL)", 0, null, 8, null);
                            this.f107453l = 33;
                            if (queryResultM42652a23.mo42628d(this) == objF) {
                                return objF;
                            }
                        }
                        if (this.f107454m > 13) {
                        }
                        if (this.f107454m <= 14) {
                            queryResultM42652a25 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "ALTER TABLE `notification` ADD COLUMN `receive_date` TEXT NOT NULL DEFAULT '2024-01-01'", 0, null, 8, null);
                            this.f107453l = 36;
                            if (queryResultM42652a25.mo42628d(this) == objF) {
                                return objF;
                            }
                        }
                        if (this.f107454m > 15) {
                        }
                        if (this.f107454m <= 16) {
                            queryResultM42652a27 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "DELETE FROM dividing", 0, null, 8, null);
                            this.f107453l = 39;
                            if (queryResultM42652a27.mo42628d(this) == objF) {
                                return objF;
                            }
                        }
                        j3 = this.f107454m;
                        long j8 = this.f107455n;
                        if (j3 <= 18) {
                        }
                        j4 = this.f107454m;
                        long j9 = this.f107455n;
                        if (j4 <= 20) {
                            queryResultM42652a29 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "INSERT INTO reading_time_v2 (book,  translation, seconds, clicks, sent, day) SELECT book, translation, seconds, clicks, sent, day || \"!\" FROM reading_time_v2 GROUP BY book, translation, day HAVING COUNT(*) > 1", 0, null, 8, null);
                            this.f107453l = 42;
                            if (queryResultM42652a29.mo42628d(this) == objF) {
                                return objF;
                            }
                            queryResultM42652a30 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "DELETE FROM reading_time_v2 WHERE book || translation || day IN (SELECT book || translation || day  FROM reading_time_v2 GROUP BY  book, translation, day HAVING  COUNT(*) > 1)", 0, null, 8, null);
                            this.f107453l = 43;
                            if (queryResultM42652a30.mo42628d(this) == objF) {
                                return objF;
                            }
                            queryResultM42652a31 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "UPDATE reading_time_v2 SET day = SUBSTR(day, 0, 11) WHERE day LIKE \"%!\"", 0, null, 8, null);
                            this.f107453l = 44;
                            if (queryResultM42652a31.mo42628d(this) == objF) {
                                return objF;
                            }
                            queryResultM42652a32 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE INDEX IF NOT EXISTS `reading_time_book_index_v2` ON `reading_time_v2` (`book`)", 0, null, 8, null);
                            this.f107453l = 45;
                            if (queryResultM42652a32.mo42628d(this) == objF) {
                                return objF;
                            }
                            queryResultM42652a33 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE INDEX IF NOT EXISTS `reading_time_day_index` ON `reading_time_v2` (`day`)", 0, null, 8, null);
                            this.f107453l = 46;
                            if (queryResultM42652a33.mo42628d(this) == objF) {
                                return objF;
                            }
                            queryResultM42652a34 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE INDEX IF NOT EXISTS `reading_time_day_sent_index` ON `reading_time_v2` (`day`, `sent`)", 0, null, 8, null);
                            this.f107453l = 47;
                            if (queryResultM42652a34.mo42628d(this) == objF) {
                                return objF;
                            }
                            queryResultM42652a35 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE UNIQUE INDEX IF NOT EXISTS `reading_time_unique_index_v2` ON `reading_time_v2` (`book`, `day`, `translation`)", 0, null, 8, null);
                            this.f107453l = 48;
                            if (queryResultM42652a35.mo42628d(this) == objF) {
                                return objF;
                            }
                        }
                        return Unit.f175455a;
                    }
                    QueryResult queryResultM42652a45 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE TABLE not_translatable (_id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, text TEXT NOT NULL, direction TEXT NOT NULL, translator TEXT NOT NULL)", 0, null, 8, null);
                    this.f107453l = 17;
                    if (queryResultM42652a45.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a13 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE UNIQUE INDEX not_translatable_index ON not_translatable (text, direction, translator)", 0, null, 8, null);
                    this.f107453l = 18;
                    if (queryResultM42652a13.mo42628d(this) == objF) {
                        return objF;
                    }
                    if (this.f107454m > 7) {
                    }
                    if (this.f107454m > 8 && this.f107455n > 8) {
                        QueryResult queryResultM42652a46 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE TABLE IF NOT EXISTS `reword_reference` (`word` TEXT NOT NULL, `part_of_speech` INTEGER NOT NULL, `_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL)", 0, null, 8, null);
                        this.f107453l = 21;
                        if (queryResultM42652a46.mo42628d(this) == objF) {
                            return objF;
                        }
                        queryResultM42652a15 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE UNIQUE INDEX IF NOT EXISTS `reword_reference_index` ON `reword_reference` (`word`, `part_of_speech`)", 0, null, 8, null);
                        this.f107453l = 22;
                        if (queryResultM42652a15.mo42628d(this) == objF) {
                            return objF;
                        }
                        if (this.f107454m <= 9) {
                        }
                    } else if (this.f107454m <= 9) {
                    }
                    if (this.f107454m > 10) {
                    }
                    if (this.f107454m > 11) {
                    }
                    if (this.f107454m <= 12) {
                        queryResultM42652a23 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE TABLE IF NOT EXISTS `notification` (`title` TEXT, `description` TEXT NOT NULL, `image` TEXT,`link` TEXT, `_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL)", 0, null, 8, null);
                        this.f107453l = 33;
                        if (queryResultM42652a23.mo42628d(this) == objF) {
                            return objF;
                        }
                    }
                    if (this.f107454m > 13) {
                    }
                    if (this.f107454m <= 14) {
                        queryResultM42652a25 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "ALTER TABLE `notification` ADD COLUMN `receive_date` TEXT NOT NULL DEFAULT '2024-01-01'", 0, null, 8, null);
                        this.f107453l = 36;
                        if (queryResultM42652a25.mo42628d(this) == objF) {
                            return objF;
                        }
                    }
                    if (this.f107454m > 15) {
                    }
                    if (this.f107454m <= 16) {
                        queryResultM42652a27 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "DELETE FROM dividing", 0, null, 8, null);
                        this.f107453l = 39;
                        if (queryResultM42652a27.mo42628d(this) == objF) {
                            return objF;
                        }
                    }
                    j3 = this.f107454m;
                    long j10 = this.f107455n;
                    if (j3 <= 18) {
                    }
                    j4 = this.f107454m;
                    long j11 = this.f107455n;
                    if (j4 <= 20) {
                        queryResultM42652a29 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "INSERT INTO reading_time_v2 (book,  translation, seconds, clicks, sent, day) SELECT book, translation, seconds, clicks, sent, day || \"!\" FROM reading_time_v2 GROUP BY book, translation, day HAVING COUNT(*) > 1", 0, null, 8, null);
                        this.f107453l = 42;
                        if (queryResultM42652a29.mo42628d(this) == objF) {
                            return objF;
                        }
                        queryResultM42652a30 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "DELETE FROM reading_time_v2 WHERE book || translation || day IN (SELECT book || translation || day  FROM reading_time_v2 GROUP BY  book, translation, day HAVING  COUNT(*) > 1)", 0, null, 8, null);
                        this.f107453l = 43;
                        if (queryResultM42652a30.mo42628d(this) == objF) {
                            return objF;
                        }
                        queryResultM42652a31 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "UPDATE reading_time_v2 SET day = SUBSTR(day, 0, 11) WHERE day LIKE \"%!\"", 0, null, 8, null);
                        this.f107453l = 44;
                        if (queryResultM42652a31.mo42628d(this) == objF) {
                            return objF;
                        }
                        queryResultM42652a32 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE INDEX IF NOT EXISTS `reading_time_book_index_v2` ON `reading_time_v2` (`book`)", 0, null, 8, null);
                        this.f107453l = 45;
                        if (queryResultM42652a32.mo42628d(this) == objF) {
                            return objF;
                        }
                        queryResultM42652a33 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE INDEX IF NOT EXISTS `reading_time_day_index` ON `reading_time_v2` (`day`)", 0, null, 8, null);
                        this.f107453l = 46;
                        if (queryResultM42652a33.mo42628d(this) == objF) {
                            return objF;
                        }
                        queryResultM42652a34 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE INDEX IF NOT EXISTS `reading_time_day_sent_index` ON `reading_time_v2` (`day`, `sent`)", 0, null, 8, null);
                        this.f107453l = 47;
                        if (queryResultM42652a34.mo42628d(this) == objF) {
                            return objF;
                        }
                        queryResultM42652a35 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE UNIQUE INDEX IF NOT EXISTS `reading_time_unique_index_v2` ON `reading_time_v2` (`book`, `day`, `translation`)", 0, null, 8, null);
                        this.f107453l = 48;
                        if (queryResultM42652a35.mo42628d(this) == objF) {
                            return objF;
                        }
                    }
                    return Unit.f175455a;
                }
                QueryResult queryResultM42652a47 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE TABLE emphasis (_id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, hash TEXT NOT NULL, response TEXT NOT NULL)", 0, null, 8, null);
                this.f107453l = 5;
                if (queryResultM42652a47.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a4 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE INDEX index_emphasis_response ON emphasis (response)", 0, null, 8, null);
                this.f107453l = 6;
                if (queryResultM42652a4.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a5 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE INDEX index_emphasis_hash ON emphasis (hash)", 0, null, 8, null);
                this.f107453l = 7;
                if (queryResultM42652a5.mo42628d(this) == objF) {
                    return objF;
                }
                if (this.f107454m > 4) {
                }
                if (this.f107454m > 5 && this.f107455n > 5) {
                    QueryResult queryResultM42652a48 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE TABLE offline_translation (_id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, word TEXT NOT NULL, direction TEXT NOT NULL, response TEXT NOT NULL, count INTEGER NOT NULL DEFAULT 1, translator TEXT NOT NULL)", 0, null, 8, null);
                    this.f107453l = 15;
                    if (queryResultM42652a48.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a12 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE UNIQUE INDEX offline_translation_index ON offline_translation (word, direction, translator)", 0, null, 8, null);
                    this.f107453l = 16;
                    if (queryResultM42652a12.mo42628d(this) == objF) {
                        return objF;
                    }
                    if (this.f107454m <= 6) {
                    }
                } else if (this.f107454m <= 6) {
                }
                if (this.f107454m > 7) {
                }
                if (this.f107454m > 8) {
                }
                if (this.f107454m <= 9) {
                }
                if (this.f107454m > 10) {
                }
                if (this.f107454m > 11) {
                }
                if (this.f107454m <= 12) {
                    queryResultM42652a23 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE TABLE IF NOT EXISTS `notification` (`title` TEXT, `description` TEXT NOT NULL, `image` TEXT,`link` TEXT, `_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL)", 0, null, 8, null);
                    this.f107453l = 33;
                    if (queryResultM42652a23.mo42628d(this) == objF) {
                        return objF;
                    }
                }
                if (this.f107454m > 13) {
                }
                if (this.f107454m <= 14) {
                    queryResultM42652a25 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "ALTER TABLE `notification` ADD COLUMN `receive_date` TEXT NOT NULL DEFAULT '2024-01-01'", 0, null, 8, null);
                    this.f107453l = 36;
                    if (queryResultM42652a25.mo42628d(this) == objF) {
                        return objF;
                    }
                }
                if (this.f107454m > 15) {
                }
                if (this.f107454m <= 16) {
                    queryResultM42652a27 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "DELETE FROM dividing", 0, null, 8, null);
                    this.f107453l = 39;
                    if (queryResultM42652a27.mo42628d(this) == objF) {
                        return objF;
                    }
                }
                j3 = this.f107454m;
                long j12 = this.f107455n;
                if (j3 <= 18) {
                }
                j4 = this.f107454m;
                long j13 = this.f107455n;
                if (j4 <= 20) {
                    queryResultM42652a29 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "INSERT INTO reading_time_v2 (book,  translation, seconds, clicks, sent, day) SELECT book, translation, seconds, clicks, sent, day || \"!\" FROM reading_time_v2 GROUP BY book, translation, day HAVING COUNT(*) > 1", 0, null, 8, null);
                    this.f107453l = 42;
                    if (queryResultM42652a29.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a30 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "DELETE FROM reading_time_v2 WHERE book || translation || day IN (SELECT book || translation || day  FROM reading_time_v2 GROUP BY  book, translation, day HAVING  COUNT(*) > 1)", 0, null, 8, null);
                    this.f107453l = 43;
                    if (queryResultM42652a30.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a31 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "UPDATE reading_time_v2 SET day = SUBSTR(day, 0, 11) WHERE day LIKE \"%!\"", 0, null, 8, null);
                    this.f107453l = 44;
                    if (queryResultM42652a31.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a32 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE INDEX IF NOT EXISTS `reading_time_book_index_v2` ON `reading_time_v2` (`book`)", 0, null, 8, null);
                    this.f107453l = 45;
                    if (queryResultM42652a32.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a33 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE INDEX IF NOT EXISTS `reading_time_day_index` ON `reading_time_v2` (`day`)", 0, null, 8, null);
                    this.f107453l = 46;
                    if (queryResultM42652a33.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a34 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE INDEX IF NOT EXISTS `reading_time_day_sent_index` ON `reading_time_v2` (`day`, `sent`)", 0, null, 8, null);
                    this.f107453l = 47;
                    if (queryResultM42652a34.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a35 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE UNIQUE INDEX IF NOT EXISTS `reading_time_unique_index_v2` ON `reading_time_v2` (`book`, `day`, `translation`)", 0, null, 8, null);
                    this.f107453l = 48;
                    if (queryResultM42652a35.mo42628d(this) == objF) {
                        return objF;
                    }
                }
                return Unit.f175455a;
            case 1:
                ResultKt.m150695b(obj);
                queryResultM42652a = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "ALTER TABLE book_statistics ADD COLUMN finished INTEGER NOT NULL DEFAULT 0", 0, null, 8, null);
                this.f107453l = 2;
                if (queryResultM42652a.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a2 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "DELETE FROM book_statistics WHERE file_name == '' OR time < 300", 0, null, 8, null);
                this.f107453l = 3;
                if (queryResultM42652a2.mo42628d(this) == objF) {
                    return objF;
                }
                if (this.f107454m <= 2) {
                    queryResultM42652a3 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "ALTER TABLE book_statistics ADD COLUMN sent INTEGER NOT NULL DEFAULT 0", 0, null, 8, null);
                    this.f107453l = 4;
                    if (queryResultM42652a3.mo42628d(this) == objF) {
                        return objF;
                    }
                }
                if (this.f107454m <= 3) {
                    break;
                }
                if (this.f107454m > 4) {
                    break;
                }
                if (this.f107454m > 5) {
                    break;
                }
                if (this.f107454m <= 6) {
                    break;
                }
                if (this.f107454m > 7) {
                    break;
                }
                if (this.f107454m > 8) {
                    break;
                }
                if (this.f107454m <= 9) {
                    break;
                }
                if (this.f107454m > 10) {
                    break;
                }
                if (this.f107454m > 11) {
                    break;
                }
                if (this.f107454m <= 12) {
                    queryResultM42652a23 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE TABLE IF NOT EXISTS `notification` (`title` TEXT, `description` TEXT NOT NULL, `image` TEXT,`link` TEXT, `_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL)", 0, null, 8, null);
                    this.f107453l = 33;
                    if (queryResultM42652a23.mo42628d(this) == objF) {
                        return objF;
                    }
                }
                if (this.f107454m > 13) {
                    break;
                }
                if (this.f107454m <= 14) {
                    queryResultM42652a25 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "ALTER TABLE `notification` ADD COLUMN `receive_date` TEXT NOT NULL DEFAULT '2024-01-01'", 0, null, 8, null);
                    this.f107453l = 36;
                    if (queryResultM42652a25.mo42628d(this) == objF) {
                        return objF;
                    }
                }
                if (this.f107454m > 15) {
                    break;
                }
                if (this.f107454m <= 16) {
                    queryResultM42652a27 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "DELETE FROM dividing", 0, null, 8, null);
                    this.f107453l = 39;
                    if (queryResultM42652a27.mo42628d(this) == objF) {
                        return objF;
                    }
                }
                j3 = this.f107454m;
                long j14 = this.f107455n;
                if (j3 <= 18) {
                    break;
                }
                j4 = this.f107454m;
                long j15 = this.f107455n;
                if (j4 <= 20) {
                    queryResultM42652a29 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "INSERT INTO reading_time_v2 (book,  translation, seconds, clicks, sent, day) SELECT book, translation, seconds, clicks, sent, day || \"!\" FROM reading_time_v2 GROUP BY book, translation, day HAVING COUNT(*) > 1", 0, null, 8, null);
                    this.f107453l = 42;
                    if (queryResultM42652a29.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a30 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "DELETE FROM reading_time_v2 WHERE book || translation || day IN (SELECT book || translation || day  FROM reading_time_v2 GROUP BY  book, translation, day HAVING  COUNT(*) > 1)", 0, null, 8, null);
                    this.f107453l = 43;
                    if (queryResultM42652a30.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a31 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "UPDATE reading_time_v2 SET day = SUBSTR(day, 0, 11) WHERE day LIKE \"%!\"", 0, null, 8, null);
                    this.f107453l = 44;
                    if (queryResultM42652a31.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a32 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE INDEX IF NOT EXISTS `reading_time_book_index_v2` ON `reading_time_v2` (`book`)", 0, null, 8, null);
                    this.f107453l = 45;
                    if (queryResultM42652a32.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a33 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE INDEX IF NOT EXISTS `reading_time_day_index` ON `reading_time_v2` (`day`)", 0, null, 8, null);
                    this.f107453l = 46;
                    if (queryResultM42652a33.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a34 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE INDEX IF NOT EXISTS `reading_time_day_sent_index` ON `reading_time_v2` (`day`, `sent`)", 0, null, 8, null);
                    this.f107453l = 47;
                    if (queryResultM42652a34.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a35 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE UNIQUE INDEX IF NOT EXISTS `reading_time_unique_index_v2` ON `reading_time_v2` (`book`, `day`, `translation`)", 0, null, 8, null);
                    this.f107453l = 48;
                    if (queryResultM42652a35.mo42628d(this) == objF) {
                        return objF;
                    }
                }
                return Unit.f175455a;
            case 2:
                ResultKt.m150695b(obj);
                queryResultM42652a2 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "DELETE FROM book_statistics WHERE file_name == '' OR time < 300", 0, null, 8, null);
                this.f107453l = 3;
                if (queryResultM42652a2.mo42628d(this) == objF) {
                    return objF;
                }
                if (this.f107454m <= 2) {
                    queryResultM42652a3 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "ALTER TABLE book_statistics ADD COLUMN sent INTEGER NOT NULL DEFAULT 0", 0, null, 8, null);
                    this.f107453l = 4;
                    if (queryResultM42652a3.mo42628d(this) == objF) {
                        return objF;
                    }
                }
                if (this.f107454m <= 3) {
                    break;
                }
                if (this.f107454m > 4) {
                    break;
                }
                if (this.f107454m > 5) {
                    break;
                }
                if (this.f107454m <= 6) {
                    break;
                }
                if (this.f107454m > 7) {
                    break;
                }
                if (this.f107454m > 8) {
                    break;
                }
                if (this.f107454m <= 9) {
                    break;
                }
                if (this.f107454m > 10) {
                    break;
                }
                if (this.f107454m > 11) {
                    break;
                }
                if (this.f107454m <= 12) {
                    queryResultM42652a23 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE TABLE IF NOT EXISTS `notification` (`title` TEXT, `description` TEXT NOT NULL, `image` TEXT,`link` TEXT, `_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL)", 0, null, 8, null);
                    this.f107453l = 33;
                    if (queryResultM42652a23.mo42628d(this) == objF) {
                        return objF;
                    }
                }
                if (this.f107454m > 13) {
                    break;
                }
                if (this.f107454m <= 14) {
                    queryResultM42652a25 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "ALTER TABLE `notification` ADD COLUMN `receive_date` TEXT NOT NULL DEFAULT '2024-01-01'", 0, null, 8, null);
                    this.f107453l = 36;
                    if (queryResultM42652a25.mo42628d(this) == objF) {
                        return objF;
                    }
                }
                if (this.f107454m > 15) {
                    break;
                }
                if (this.f107454m <= 16) {
                    queryResultM42652a27 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "DELETE FROM dividing", 0, null, 8, null);
                    this.f107453l = 39;
                    if (queryResultM42652a27.mo42628d(this) == objF) {
                        return objF;
                    }
                }
                j3 = this.f107454m;
                long j16 = this.f107455n;
                if (j3 <= 18) {
                    break;
                }
                j4 = this.f107454m;
                long j17 = this.f107455n;
                if (j4 <= 20) {
                    queryResultM42652a29 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "INSERT INTO reading_time_v2 (book,  translation, seconds, clicks, sent, day) SELECT book, translation, seconds, clicks, sent, day || \"!\" FROM reading_time_v2 GROUP BY book, translation, day HAVING COUNT(*) > 1", 0, null, 8, null);
                    this.f107453l = 42;
                    if (queryResultM42652a29.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a30 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "DELETE FROM reading_time_v2 WHERE book || translation || day IN (SELECT book || translation || day  FROM reading_time_v2 GROUP BY  book, translation, day HAVING  COUNT(*) > 1)", 0, null, 8, null);
                    this.f107453l = 43;
                    if (queryResultM42652a30.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a31 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "UPDATE reading_time_v2 SET day = SUBSTR(day, 0, 11) WHERE day LIKE \"%!\"", 0, null, 8, null);
                    this.f107453l = 44;
                    if (queryResultM42652a31.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a32 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE INDEX IF NOT EXISTS `reading_time_book_index_v2` ON `reading_time_v2` (`book`)", 0, null, 8, null);
                    this.f107453l = 45;
                    if (queryResultM42652a32.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a33 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE INDEX IF NOT EXISTS `reading_time_day_index` ON `reading_time_v2` (`day`)", 0, null, 8, null);
                    this.f107453l = 46;
                    if (queryResultM42652a33.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a34 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE INDEX IF NOT EXISTS `reading_time_day_sent_index` ON `reading_time_v2` (`day`, `sent`)", 0, null, 8, null);
                    this.f107453l = 47;
                    if (queryResultM42652a34.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a35 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE UNIQUE INDEX IF NOT EXISTS `reading_time_unique_index_v2` ON `reading_time_v2` (`book`, `day`, `translation`)", 0, null, 8, null);
                    this.f107453l = 48;
                    if (queryResultM42652a35.mo42628d(this) == objF) {
                        return objF;
                    }
                }
                return Unit.f175455a;
            case 3:
                ResultKt.m150695b(obj);
                if (this.f107454m <= 2) {
                    queryResultM42652a3 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "ALTER TABLE book_statistics ADD COLUMN sent INTEGER NOT NULL DEFAULT 0", 0, null, 8, null);
                    this.f107453l = 4;
                    if (queryResultM42652a3.mo42628d(this) == objF) {
                        return objF;
                    }
                }
                if (this.f107454m <= 3) {
                    break;
                }
                if (this.f107454m > 4) {
                    break;
                }
                if (this.f107454m > 5) {
                    break;
                }
                if (this.f107454m <= 6) {
                    break;
                }
                if (this.f107454m > 7) {
                    break;
                }
                if (this.f107454m > 8) {
                    break;
                }
                if (this.f107454m <= 9) {
                    break;
                }
                if (this.f107454m > 10) {
                    break;
                }
                if (this.f107454m > 11) {
                    break;
                }
                if (this.f107454m <= 12) {
                    queryResultM42652a23 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE TABLE IF NOT EXISTS `notification` (`title` TEXT, `description` TEXT NOT NULL, `image` TEXT,`link` TEXT, `_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL)", 0, null, 8, null);
                    this.f107453l = 33;
                    if (queryResultM42652a23.mo42628d(this) == objF) {
                        return objF;
                    }
                }
                if (this.f107454m > 13) {
                    break;
                }
                if (this.f107454m <= 14) {
                    queryResultM42652a25 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "ALTER TABLE `notification` ADD COLUMN `receive_date` TEXT NOT NULL DEFAULT '2024-01-01'", 0, null, 8, null);
                    this.f107453l = 36;
                    if (queryResultM42652a25.mo42628d(this) == objF) {
                        return objF;
                    }
                }
                if (this.f107454m > 15) {
                    break;
                }
                if (this.f107454m <= 16) {
                    queryResultM42652a27 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "DELETE FROM dividing", 0, null, 8, null);
                    this.f107453l = 39;
                    if (queryResultM42652a27.mo42628d(this) == objF) {
                        return objF;
                    }
                }
                j3 = this.f107454m;
                long j18 = this.f107455n;
                if (j3 <= 18) {
                    break;
                }
                j4 = this.f107454m;
                long j19 = this.f107455n;
                if (j4 <= 20) {
                    queryResultM42652a29 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "INSERT INTO reading_time_v2 (book,  translation, seconds, clicks, sent, day) SELECT book, translation, seconds, clicks, sent, day || \"!\" FROM reading_time_v2 GROUP BY book, translation, day HAVING COUNT(*) > 1", 0, null, 8, null);
                    this.f107453l = 42;
                    if (queryResultM42652a29.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a30 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "DELETE FROM reading_time_v2 WHERE book || translation || day IN (SELECT book || translation || day  FROM reading_time_v2 GROUP BY  book, translation, day HAVING  COUNT(*) > 1)", 0, null, 8, null);
                    this.f107453l = 43;
                    if (queryResultM42652a30.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a31 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "UPDATE reading_time_v2 SET day = SUBSTR(day, 0, 11) WHERE day LIKE \"%!\"", 0, null, 8, null);
                    this.f107453l = 44;
                    if (queryResultM42652a31.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a32 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE INDEX IF NOT EXISTS `reading_time_book_index_v2` ON `reading_time_v2` (`book`)", 0, null, 8, null);
                    this.f107453l = 45;
                    if (queryResultM42652a32.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a33 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE INDEX IF NOT EXISTS `reading_time_day_index` ON `reading_time_v2` (`day`)", 0, null, 8, null);
                    this.f107453l = 46;
                    if (queryResultM42652a33.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a34 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE INDEX IF NOT EXISTS `reading_time_day_sent_index` ON `reading_time_v2` (`day`, `sent`)", 0, null, 8, null);
                    this.f107453l = 47;
                    if (queryResultM42652a34.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a35 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE UNIQUE INDEX IF NOT EXISTS `reading_time_unique_index_v2` ON `reading_time_v2` (`book`, `day`, `translation`)", 0, null, 8, null);
                    this.f107453l = 48;
                    if (queryResultM42652a35.mo42628d(this) == objF) {
                        return objF;
                    }
                }
                return Unit.f175455a;
            case 4:
                ResultKt.m150695b(obj);
                if (this.f107454m <= 3) {
                    break;
                }
                if (this.f107454m > 4) {
                    break;
                }
                if (this.f107454m > 5) {
                    break;
                }
                if (this.f107454m <= 6) {
                    break;
                }
                if (this.f107454m > 7) {
                    break;
                }
                if (this.f107454m > 8) {
                    break;
                }
                if (this.f107454m <= 9) {
                    break;
                }
                if (this.f107454m > 10) {
                    break;
                }
                if (this.f107454m > 11) {
                    break;
                }
                if (this.f107454m <= 12) {
                    queryResultM42652a23 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE TABLE IF NOT EXISTS `notification` (`title` TEXT, `description` TEXT NOT NULL, `image` TEXT,`link` TEXT, `_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL)", 0, null, 8, null);
                    this.f107453l = 33;
                    if (queryResultM42652a23.mo42628d(this) == objF) {
                        return objF;
                    }
                }
                if (this.f107454m > 13) {
                    break;
                }
                if (this.f107454m <= 14) {
                    queryResultM42652a25 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "ALTER TABLE `notification` ADD COLUMN `receive_date` TEXT NOT NULL DEFAULT '2024-01-01'", 0, null, 8, null);
                    this.f107453l = 36;
                    if (queryResultM42652a25.mo42628d(this) == objF) {
                        return objF;
                    }
                }
                if (this.f107454m > 15) {
                    break;
                }
                if (this.f107454m <= 16) {
                    queryResultM42652a27 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "DELETE FROM dividing", 0, null, 8, null);
                    this.f107453l = 39;
                    if (queryResultM42652a27.mo42628d(this) == objF) {
                        return objF;
                    }
                }
                j3 = this.f107454m;
                long j110 = this.f107455n;
                if (j3 <= 18) {
                    break;
                }
                j4 = this.f107454m;
                long j111 = this.f107455n;
                if (j4 <= 20) {
                    queryResultM42652a29 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "INSERT INTO reading_time_v2 (book,  translation, seconds, clicks, sent, day) SELECT book, translation, seconds, clicks, sent, day || \"!\" FROM reading_time_v2 GROUP BY book, translation, day HAVING COUNT(*) > 1", 0, null, 8, null);
                    this.f107453l = 42;
                    if (queryResultM42652a29.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a30 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "DELETE FROM reading_time_v2 WHERE book || translation || day IN (SELECT book || translation || day  FROM reading_time_v2 GROUP BY  book, translation, day HAVING  COUNT(*) > 1)", 0, null, 8, null);
                    this.f107453l = 43;
                    if (queryResultM42652a30.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a31 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "UPDATE reading_time_v2 SET day = SUBSTR(day, 0, 11) WHERE day LIKE \"%!\"", 0, null, 8, null);
                    this.f107453l = 44;
                    if (queryResultM42652a31.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a32 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE INDEX IF NOT EXISTS `reading_time_book_index_v2` ON `reading_time_v2` (`book`)", 0, null, 8, null);
                    this.f107453l = 45;
                    if (queryResultM42652a32.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a33 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE INDEX IF NOT EXISTS `reading_time_day_index` ON `reading_time_v2` (`day`)", 0, null, 8, null);
                    this.f107453l = 46;
                    if (queryResultM42652a33.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a34 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE INDEX IF NOT EXISTS `reading_time_day_sent_index` ON `reading_time_v2` (`day`, `sent`)", 0, null, 8, null);
                    this.f107453l = 47;
                    if (queryResultM42652a34.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a35 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE UNIQUE INDEX IF NOT EXISTS `reading_time_unique_index_v2` ON `reading_time_v2` (`book`, `day`, `translation`)", 0, null, 8, null);
                    this.f107453l = 48;
                    if (queryResultM42652a35.mo42628d(this) == objF) {
                        return objF;
                    }
                }
                return Unit.f175455a;
            case 5:
                ResultKt.m150695b(obj);
                queryResultM42652a4 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE INDEX index_emphasis_response ON emphasis (response)", 0, null, 8, null);
                this.f107453l = 6;
                if (queryResultM42652a4.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a5 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE INDEX index_emphasis_hash ON emphasis (hash)", 0, null, 8, null);
                this.f107453l = 7;
                if (queryResultM42652a5.mo42628d(this) == objF) {
                    return objF;
                }
                if (this.f107454m > 4) {
                    break;
                }
                if (this.f107454m > 5) {
                    break;
                }
                if (this.f107454m <= 6) {
                    break;
                }
                if (this.f107454m > 7) {
                    break;
                }
                if (this.f107454m > 8) {
                    break;
                }
                if (this.f107454m <= 9) {
                    break;
                }
                if (this.f107454m > 10) {
                    break;
                }
                if (this.f107454m > 11) {
                    break;
                }
                if (this.f107454m <= 12) {
                    queryResultM42652a23 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE TABLE IF NOT EXISTS `notification` (`title` TEXT, `description` TEXT NOT NULL, `image` TEXT,`link` TEXT, `_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL)", 0, null, 8, null);
                    this.f107453l = 33;
                    if (queryResultM42652a23.mo42628d(this) == objF) {
                        return objF;
                    }
                }
                if (this.f107454m > 13) {
                    break;
                }
                if (this.f107454m <= 14) {
                    queryResultM42652a25 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "ALTER TABLE `notification` ADD COLUMN `receive_date` TEXT NOT NULL DEFAULT '2024-01-01'", 0, null, 8, null);
                    this.f107453l = 36;
                    if (queryResultM42652a25.mo42628d(this) == objF) {
                        return objF;
                    }
                }
                if (this.f107454m > 15) {
                    break;
                }
                if (this.f107454m <= 16) {
                    queryResultM42652a27 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "DELETE FROM dividing", 0, null, 8, null);
                    this.f107453l = 39;
                    if (queryResultM42652a27.mo42628d(this) == objF) {
                        return objF;
                    }
                }
                j3 = this.f107454m;
                long j112 = this.f107455n;
                if (j3 <= 18) {
                    break;
                }
                j4 = this.f107454m;
                long j113 = this.f107455n;
                if (j4 <= 20) {
                    queryResultM42652a29 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "INSERT INTO reading_time_v2 (book,  translation, seconds, clicks, sent, day) SELECT book, translation, seconds, clicks, sent, day || \"!\" FROM reading_time_v2 GROUP BY book, translation, day HAVING COUNT(*) > 1", 0, null, 8, null);
                    this.f107453l = 42;
                    if (queryResultM42652a29.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a30 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "DELETE FROM reading_time_v2 WHERE book || translation || day IN (SELECT book || translation || day  FROM reading_time_v2 GROUP BY  book, translation, day HAVING  COUNT(*) > 1)", 0, null, 8, null);
                    this.f107453l = 43;
                    if (queryResultM42652a30.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a31 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "UPDATE reading_time_v2 SET day = SUBSTR(day, 0, 11) WHERE day LIKE \"%!\"", 0, null, 8, null);
                    this.f107453l = 44;
                    if (queryResultM42652a31.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a32 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE INDEX IF NOT EXISTS `reading_time_book_index_v2` ON `reading_time_v2` (`book`)", 0, null, 8, null);
                    this.f107453l = 45;
                    if (queryResultM42652a32.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a33 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE INDEX IF NOT EXISTS `reading_time_day_index` ON `reading_time_v2` (`day`)", 0, null, 8, null);
                    this.f107453l = 46;
                    if (queryResultM42652a33.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a34 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE INDEX IF NOT EXISTS `reading_time_day_sent_index` ON `reading_time_v2` (`day`, `sent`)", 0, null, 8, null);
                    this.f107453l = 47;
                    if (queryResultM42652a34.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a35 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE UNIQUE INDEX IF NOT EXISTS `reading_time_unique_index_v2` ON `reading_time_v2` (`book`, `day`, `translation`)", 0, null, 8, null);
                    this.f107453l = 48;
                    if (queryResultM42652a35.mo42628d(this) == objF) {
                        return objF;
                    }
                }
                return Unit.f175455a;
            case 6:
                ResultKt.m150695b(obj);
                queryResultM42652a5 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE INDEX index_emphasis_hash ON emphasis (hash)", 0, null, 8, null);
                this.f107453l = 7;
                if (queryResultM42652a5.mo42628d(this) == objF) {
                    return objF;
                }
                if (this.f107454m > 4) {
                    break;
                }
                if (this.f107454m > 5) {
                    break;
                }
                if (this.f107454m <= 6) {
                    break;
                }
                if (this.f107454m > 7) {
                    break;
                }
                if (this.f107454m > 8) {
                    break;
                }
                if (this.f107454m <= 9) {
                    break;
                }
                if (this.f107454m > 10) {
                    break;
                }
                if (this.f107454m > 11) {
                    break;
                }
                if (this.f107454m <= 12) {
                    queryResultM42652a23 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE TABLE IF NOT EXISTS `notification` (`title` TEXT, `description` TEXT NOT NULL, `image` TEXT,`link` TEXT, `_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL)", 0, null, 8, null);
                    this.f107453l = 33;
                    if (queryResultM42652a23.mo42628d(this) == objF) {
                        return objF;
                    }
                }
                if (this.f107454m > 13) {
                    break;
                }
                if (this.f107454m <= 14) {
                    queryResultM42652a25 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "ALTER TABLE `notification` ADD COLUMN `receive_date` TEXT NOT NULL DEFAULT '2024-01-01'", 0, null, 8, null);
                    this.f107453l = 36;
                    if (queryResultM42652a25.mo42628d(this) == objF) {
                        return objF;
                    }
                }
                if (this.f107454m > 15) {
                    break;
                }
                if (this.f107454m <= 16) {
                    queryResultM42652a27 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "DELETE FROM dividing", 0, null, 8, null);
                    this.f107453l = 39;
                    if (queryResultM42652a27.mo42628d(this) == objF) {
                        return objF;
                    }
                }
                j3 = this.f107454m;
                long j114 = this.f107455n;
                if (j3 <= 18) {
                    break;
                }
                j4 = this.f107454m;
                long j115 = this.f107455n;
                if (j4 <= 20) {
                    queryResultM42652a29 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "INSERT INTO reading_time_v2 (book,  translation, seconds, clicks, sent, day) SELECT book, translation, seconds, clicks, sent, day || \"!\" FROM reading_time_v2 GROUP BY book, translation, day HAVING COUNT(*) > 1", 0, null, 8, null);
                    this.f107453l = 42;
                    if (queryResultM42652a29.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a30 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "DELETE FROM reading_time_v2 WHERE book || translation || day IN (SELECT book || translation || day  FROM reading_time_v2 GROUP BY  book, translation, day HAVING  COUNT(*) > 1)", 0, null, 8, null);
                    this.f107453l = 43;
                    if (queryResultM42652a30.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a31 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "UPDATE reading_time_v2 SET day = SUBSTR(day, 0, 11) WHERE day LIKE \"%!\"", 0, null, 8, null);
                    this.f107453l = 44;
                    if (queryResultM42652a31.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a32 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE INDEX IF NOT EXISTS `reading_time_book_index_v2` ON `reading_time_v2` (`book`)", 0, null, 8, null);
                    this.f107453l = 45;
                    if (queryResultM42652a32.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a33 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE INDEX IF NOT EXISTS `reading_time_day_index` ON `reading_time_v2` (`day`)", 0, null, 8, null);
                    this.f107453l = 46;
                    if (queryResultM42652a33.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a34 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE INDEX IF NOT EXISTS `reading_time_day_sent_index` ON `reading_time_v2` (`day`, `sent`)", 0, null, 8, null);
                    this.f107453l = 47;
                    if (queryResultM42652a34.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a35 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE UNIQUE INDEX IF NOT EXISTS `reading_time_unique_index_v2` ON `reading_time_v2` (`book`, `day`, `translation`)", 0, null, 8, null);
                    this.f107453l = 48;
                    if (queryResultM42652a35.mo42628d(this) == objF) {
                        return objF;
                    }
                }
                return Unit.f175455a;
            case 7:
                ResultKt.m150695b(obj);
                if (this.f107454m > 4) {
                    break;
                }
                if (this.f107454m > 5) {
                    break;
                }
                if (this.f107454m <= 6) {
                    break;
                }
                if (this.f107454m > 7) {
                    break;
                }
                if (this.f107454m > 8) {
                    break;
                }
                if (this.f107454m <= 9) {
                    break;
                }
                if (this.f107454m > 10) {
                    break;
                }
                if (this.f107454m > 11) {
                    break;
                }
                if (this.f107454m <= 12) {
                    queryResultM42652a23 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE TABLE IF NOT EXISTS `notification` (`title` TEXT, `description` TEXT NOT NULL, `image` TEXT,`link` TEXT, `_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL)", 0, null, 8, null);
                    this.f107453l = 33;
                    if (queryResultM42652a23.mo42628d(this) == objF) {
                        return objF;
                    }
                }
                if (this.f107454m > 13) {
                    break;
                }
                if (this.f107454m <= 14) {
                    queryResultM42652a25 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "ALTER TABLE `notification` ADD COLUMN `receive_date` TEXT NOT NULL DEFAULT '2024-01-01'", 0, null, 8, null);
                    this.f107453l = 36;
                    if (queryResultM42652a25.mo42628d(this) == objF) {
                        return objF;
                    }
                }
                if (this.f107454m > 15) {
                    break;
                }
                if (this.f107454m <= 16) {
                    queryResultM42652a27 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "DELETE FROM dividing", 0, null, 8, null);
                    this.f107453l = 39;
                    if (queryResultM42652a27.mo42628d(this) == objF) {
                        return objF;
                    }
                }
                j3 = this.f107454m;
                long j116 = this.f107455n;
                if (j3 <= 18) {
                    break;
                }
                j4 = this.f107454m;
                long j117 = this.f107455n;
                if (j4 <= 20) {
                    queryResultM42652a29 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "INSERT INTO reading_time_v2 (book,  translation, seconds, clicks, sent, day) SELECT book, translation, seconds, clicks, sent, day || \"!\" FROM reading_time_v2 GROUP BY book, translation, day HAVING COUNT(*) > 1", 0, null, 8, null);
                    this.f107453l = 42;
                    if (queryResultM42652a29.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a30 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "DELETE FROM reading_time_v2 WHERE book || translation || day IN (SELECT book || translation || day  FROM reading_time_v2 GROUP BY  book, translation, day HAVING  COUNT(*) > 1)", 0, null, 8, null);
                    this.f107453l = 43;
                    if (queryResultM42652a30.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a31 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "UPDATE reading_time_v2 SET day = SUBSTR(day, 0, 11) WHERE day LIKE \"%!\"", 0, null, 8, null);
                    this.f107453l = 44;
                    if (queryResultM42652a31.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a32 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE INDEX IF NOT EXISTS `reading_time_book_index_v2` ON `reading_time_v2` (`book`)", 0, null, 8, null);
                    this.f107453l = 45;
                    if (queryResultM42652a32.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a33 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE INDEX IF NOT EXISTS `reading_time_day_index` ON `reading_time_v2` (`day`)", 0, null, 8, null);
                    this.f107453l = 46;
                    if (queryResultM42652a33.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a34 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE INDEX IF NOT EXISTS `reading_time_day_sent_index` ON `reading_time_v2` (`day`, `sent`)", 0, null, 8, null);
                    this.f107453l = 47;
                    if (queryResultM42652a34.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a35 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE UNIQUE INDEX IF NOT EXISTS `reading_time_unique_index_v2` ON `reading_time_v2` (`book`, `day`, `translation`)", 0, null, 8, null);
                    this.f107453l = 48;
                    if (queryResultM42652a35.mo42628d(this) == objF) {
                        return objF;
                    }
                }
                return Unit.f175455a;
            case 8:
                ResultKt.m150695b(obj);
                queryResultM42652a6 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "UPDATE book_statistics SET file_name = REPLACE(file_name, '#','')", 0, null, 8, null);
                this.f107453l = 9;
                if (queryResultM42652a6.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a7 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "UPDATE book_statistics SET file_name = REPLACE(file_name, '$','')", 0, null, 8, null);
                this.f107453l = 10;
                if (queryResultM42652a7.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a8 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "UPDATE book_statistics SET file_name = REPLACE(file_name, '\\\\','')", 0, null, 8, null);
                this.f107453l = 11;
                if (queryResultM42652a8.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a9 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "UPDATE book_statistics SET file_name = REPLACE(file_name, '[','')", 0, null, 8, null);
                this.f107453l = 12;
                if (queryResultM42652a9.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a10 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "UPDATE book_statistics SET file_name = REPLACE(file_name, ']','')", 0, null, 8, null);
                this.f107453l = 13;
                if (queryResultM42652a10.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a11 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "UPDATE book_statistics SET file_name = REPLACE(file_name, '\\\\','')", 0, null, 8, null);
                this.f107453l = 14;
                if (queryResultM42652a11.mo42628d(this) == objF) {
                    return objF;
                }
                if (this.f107454m > 5) {
                    break;
                }
                if (this.f107454m <= 6) {
                    break;
                }
                if (this.f107454m > 7) {
                    break;
                }
                if (this.f107454m > 8) {
                    break;
                }
                if (this.f107454m <= 9) {
                    break;
                }
                if (this.f107454m > 10) {
                    break;
                }
                if (this.f107454m > 11) {
                    break;
                }
                if (this.f107454m <= 12) {
                    queryResultM42652a23 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE TABLE IF NOT EXISTS `notification` (`title` TEXT, `description` TEXT NOT NULL, `image` TEXT,`link` TEXT, `_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL)", 0, null, 8, null);
                    this.f107453l = 33;
                    if (queryResultM42652a23.mo42628d(this) == objF) {
                        return objF;
                    }
                }
                if (this.f107454m > 13) {
                    break;
                }
                if (this.f107454m <= 14) {
                    queryResultM42652a25 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "ALTER TABLE `notification` ADD COLUMN `receive_date` TEXT NOT NULL DEFAULT '2024-01-01'", 0, null, 8, null);
                    this.f107453l = 36;
                    if (queryResultM42652a25.mo42628d(this) == objF) {
                        return objF;
                    }
                }
                if (this.f107454m > 15) {
                    break;
                }
                if (this.f107454m <= 16) {
                    queryResultM42652a27 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "DELETE FROM dividing", 0, null, 8, null);
                    this.f107453l = 39;
                    if (queryResultM42652a27.mo42628d(this) == objF) {
                        return objF;
                    }
                }
                j3 = this.f107454m;
                long j118 = this.f107455n;
                if (j3 <= 18) {
                    break;
                }
                j4 = this.f107454m;
                long j119 = this.f107455n;
                if (j4 <= 20) {
                    queryResultM42652a29 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "INSERT INTO reading_time_v2 (book,  translation, seconds, clicks, sent, day) SELECT book, translation, seconds, clicks, sent, day || \"!\" FROM reading_time_v2 GROUP BY book, translation, day HAVING COUNT(*) > 1", 0, null, 8, null);
                    this.f107453l = 42;
                    if (queryResultM42652a29.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a30 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "DELETE FROM reading_time_v2 WHERE book || translation || day IN (SELECT book || translation || day  FROM reading_time_v2 GROUP BY  book, translation, day HAVING  COUNT(*) > 1)", 0, null, 8, null);
                    this.f107453l = 43;
                    if (queryResultM42652a30.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a31 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "UPDATE reading_time_v2 SET day = SUBSTR(day, 0, 11) WHERE day LIKE \"%!\"", 0, null, 8, null);
                    this.f107453l = 44;
                    if (queryResultM42652a31.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a32 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE INDEX IF NOT EXISTS `reading_time_book_index_v2` ON `reading_time_v2` (`book`)", 0, null, 8, null);
                    this.f107453l = 45;
                    if (queryResultM42652a32.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a33 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE INDEX IF NOT EXISTS `reading_time_day_index` ON `reading_time_v2` (`day`)", 0, null, 8, null);
                    this.f107453l = 46;
                    if (queryResultM42652a33.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a34 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE INDEX IF NOT EXISTS `reading_time_day_sent_index` ON `reading_time_v2` (`day`, `sent`)", 0, null, 8, null);
                    this.f107453l = 47;
                    if (queryResultM42652a34.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a35 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE UNIQUE INDEX IF NOT EXISTS `reading_time_unique_index_v2` ON `reading_time_v2` (`book`, `day`, `translation`)", 0, null, 8, null);
                    this.f107453l = 48;
                    if (queryResultM42652a35.mo42628d(this) == objF) {
                        return objF;
                    }
                }
                return Unit.f175455a;
            case 9:
                ResultKt.m150695b(obj);
                queryResultM42652a7 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "UPDATE book_statistics SET file_name = REPLACE(file_name, '$','')", 0, null, 8, null);
                this.f107453l = 10;
                if (queryResultM42652a7.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a8 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "UPDATE book_statistics SET file_name = REPLACE(file_name, '\\\\','')", 0, null, 8, null);
                this.f107453l = 11;
                if (queryResultM42652a8.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a9 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "UPDATE book_statistics SET file_name = REPLACE(file_name, '[','')", 0, null, 8, null);
                this.f107453l = 12;
                if (queryResultM42652a9.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a10 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "UPDATE book_statistics SET file_name = REPLACE(file_name, ']','')", 0, null, 8, null);
                this.f107453l = 13;
                if (queryResultM42652a10.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a11 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "UPDATE book_statistics SET file_name = REPLACE(file_name, '\\\\','')", 0, null, 8, null);
                this.f107453l = 14;
                if (queryResultM42652a11.mo42628d(this) == objF) {
                    return objF;
                }
                if (this.f107454m > 5) {
                    break;
                }
                if (this.f107454m <= 6) {
                    break;
                }
                if (this.f107454m > 7) {
                    break;
                }
                if (this.f107454m > 8) {
                    break;
                }
                if (this.f107454m <= 9) {
                    break;
                }
                if (this.f107454m > 10) {
                    break;
                }
                if (this.f107454m > 11) {
                    break;
                }
                if (this.f107454m <= 12) {
                    queryResultM42652a23 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE TABLE IF NOT EXISTS `notification` (`title` TEXT, `description` TEXT NOT NULL, `image` TEXT,`link` TEXT, `_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL)", 0, null, 8, null);
                    this.f107453l = 33;
                    if (queryResultM42652a23.mo42628d(this) == objF) {
                        return objF;
                    }
                }
                if (this.f107454m > 13) {
                    break;
                }
                if (this.f107454m <= 14) {
                    queryResultM42652a25 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "ALTER TABLE `notification` ADD COLUMN `receive_date` TEXT NOT NULL DEFAULT '2024-01-01'", 0, null, 8, null);
                    this.f107453l = 36;
                    if (queryResultM42652a25.mo42628d(this) == objF) {
                        return objF;
                    }
                }
                if (this.f107454m > 15) {
                    break;
                }
                if (this.f107454m <= 16) {
                    queryResultM42652a27 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "DELETE FROM dividing", 0, null, 8, null);
                    this.f107453l = 39;
                    if (queryResultM42652a27.mo42628d(this) == objF) {
                        return objF;
                    }
                }
                j3 = this.f107454m;
                long j1110 = this.f107455n;
                if (j3 <= 18) {
                    break;
                }
                j4 = this.f107454m;
                long j1111 = this.f107455n;
                if (j4 <= 20) {
                    queryResultM42652a29 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "INSERT INTO reading_time_v2 (book,  translation, seconds, clicks, sent, day) SELECT book, translation, seconds, clicks, sent, day || \"!\" FROM reading_time_v2 GROUP BY book, translation, day HAVING COUNT(*) > 1", 0, null, 8, null);
                    this.f107453l = 42;
                    if (queryResultM42652a29.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a30 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "DELETE FROM reading_time_v2 WHERE book || translation || day IN (SELECT book || translation || day  FROM reading_time_v2 GROUP BY  book, translation, day HAVING  COUNT(*) > 1)", 0, null, 8, null);
                    this.f107453l = 43;
                    if (queryResultM42652a30.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a31 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "UPDATE reading_time_v2 SET day = SUBSTR(day, 0, 11) WHERE day LIKE \"%!\"", 0, null, 8, null);
                    this.f107453l = 44;
                    if (queryResultM42652a31.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a32 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE INDEX IF NOT EXISTS `reading_time_book_index_v2` ON `reading_time_v2` (`book`)", 0, null, 8, null);
                    this.f107453l = 45;
                    if (queryResultM42652a32.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a33 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE INDEX IF NOT EXISTS `reading_time_day_index` ON `reading_time_v2` (`day`)", 0, null, 8, null);
                    this.f107453l = 46;
                    if (queryResultM42652a33.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a34 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE INDEX IF NOT EXISTS `reading_time_day_sent_index` ON `reading_time_v2` (`day`, `sent`)", 0, null, 8, null);
                    this.f107453l = 47;
                    if (queryResultM42652a34.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a35 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE UNIQUE INDEX IF NOT EXISTS `reading_time_unique_index_v2` ON `reading_time_v2` (`book`, `day`, `translation`)", 0, null, 8, null);
                    this.f107453l = 48;
                    if (queryResultM42652a35.mo42628d(this) == objF) {
                        return objF;
                    }
                }
                return Unit.f175455a;
            case 10:
                ResultKt.m150695b(obj);
                queryResultM42652a8 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "UPDATE book_statistics SET file_name = REPLACE(file_name, '\\\\','')", 0, null, 8, null);
                this.f107453l = 11;
                if (queryResultM42652a8.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a9 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "UPDATE book_statistics SET file_name = REPLACE(file_name, '[','')", 0, null, 8, null);
                this.f107453l = 12;
                if (queryResultM42652a9.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a10 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "UPDATE book_statistics SET file_name = REPLACE(file_name, ']','')", 0, null, 8, null);
                this.f107453l = 13;
                if (queryResultM42652a10.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a11 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "UPDATE book_statistics SET file_name = REPLACE(file_name, '\\\\','')", 0, null, 8, null);
                this.f107453l = 14;
                if (queryResultM42652a11.mo42628d(this) == objF) {
                    return objF;
                }
                if (this.f107454m > 5) {
                    break;
                }
                if (this.f107454m <= 6) {
                    break;
                }
                if (this.f107454m > 7) {
                    break;
                }
                if (this.f107454m > 8) {
                    break;
                }
                if (this.f107454m <= 9) {
                    break;
                }
                if (this.f107454m > 10) {
                    break;
                }
                if (this.f107454m > 11) {
                    break;
                }
                if (this.f107454m <= 12) {
                    queryResultM42652a23 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE TABLE IF NOT EXISTS `notification` (`title` TEXT, `description` TEXT NOT NULL, `image` TEXT,`link` TEXT, `_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL)", 0, null, 8, null);
                    this.f107453l = 33;
                    if (queryResultM42652a23.mo42628d(this) == objF) {
                        return objF;
                    }
                }
                if (this.f107454m > 13) {
                    break;
                }
                if (this.f107454m <= 14) {
                    queryResultM42652a25 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "ALTER TABLE `notification` ADD COLUMN `receive_date` TEXT NOT NULL DEFAULT '2024-01-01'", 0, null, 8, null);
                    this.f107453l = 36;
                    if (queryResultM42652a25.mo42628d(this) == objF) {
                        return objF;
                    }
                }
                if (this.f107454m > 15) {
                    break;
                }
                if (this.f107454m <= 16) {
                    queryResultM42652a27 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "DELETE FROM dividing", 0, null, 8, null);
                    this.f107453l = 39;
                    if (queryResultM42652a27.mo42628d(this) == objF) {
                        return objF;
                    }
                }
                j3 = this.f107454m;
                long j1112 = this.f107455n;
                if (j3 <= 18) {
                    break;
                }
                j4 = this.f107454m;
                long j1113 = this.f107455n;
                if (j4 <= 20) {
                    queryResultM42652a29 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "INSERT INTO reading_time_v2 (book,  translation, seconds, clicks, sent, day) SELECT book, translation, seconds, clicks, sent, day || \"!\" FROM reading_time_v2 GROUP BY book, translation, day HAVING COUNT(*) > 1", 0, null, 8, null);
                    this.f107453l = 42;
                    if (queryResultM42652a29.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a30 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "DELETE FROM reading_time_v2 WHERE book || translation || day IN (SELECT book || translation || day  FROM reading_time_v2 GROUP BY  book, translation, day HAVING  COUNT(*) > 1)", 0, null, 8, null);
                    this.f107453l = 43;
                    if (queryResultM42652a30.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a31 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "UPDATE reading_time_v2 SET day = SUBSTR(day, 0, 11) WHERE day LIKE \"%!\"", 0, null, 8, null);
                    this.f107453l = 44;
                    if (queryResultM42652a31.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a32 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE INDEX IF NOT EXISTS `reading_time_book_index_v2` ON `reading_time_v2` (`book`)", 0, null, 8, null);
                    this.f107453l = 45;
                    if (queryResultM42652a32.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a33 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE INDEX IF NOT EXISTS `reading_time_day_index` ON `reading_time_v2` (`day`)", 0, null, 8, null);
                    this.f107453l = 46;
                    if (queryResultM42652a33.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a34 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE INDEX IF NOT EXISTS `reading_time_day_sent_index` ON `reading_time_v2` (`day`, `sent`)", 0, null, 8, null);
                    this.f107453l = 47;
                    if (queryResultM42652a34.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a35 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE UNIQUE INDEX IF NOT EXISTS `reading_time_unique_index_v2` ON `reading_time_v2` (`book`, `day`, `translation`)", 0, null, 8, null);
                    this.f107453l = 48;
                    if (queryResultM42652a35.mo42628d(this) == objF) {
                        return objF;
                    }
                }
                return Unit.f175455a;
            case 11:
                ResultKt.m150695b(obj);
                queryResultM42652a9 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "UPDATE book_statistics SET file_name = REPLACE(file_name, '[','')", 0, null, 8, null);
                this.f107453l = 12;
                if (queryResultM42652a9.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a10 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "UPDATE book_statistics SET file_name = REPLACE(file_name, ']','')", 0, null, 8, null);
                this.f107453l = 13;
                if (queryResultM42652a10.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a11 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "UPDATE book_statistics SET file_name = REPLACE(file_name, '\\\\','')", 0, null, 8, null);
                this.f107453l = 14;
                if (queryResultM42652a11.mo42628d(this) == objF) {
                    return objF;
                }
                if (this.f107454m > 5) {
                    break;
                }
                if (this.f107454m <= 6) {
                    break;
                }
                if (this.f107454m > 7) {
                    break;
                }
                if (this.f107454m > 8) {
                    break;
                }
                if (this.f107454m <= 9) {
                    break;
                }
                if (this.f107454m > 10) {
                    break;
                }
                if (this.f107454m > 11) {
                    break;
                }
                if (this.f107454m <= 12) {
                    queryResultM42652a23 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE TABLE IF NOT EXISTS `notification` (`title` TEXT, `description` TEXT NOT NULL, `image` TEXT,`link` TEXT, `_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL)", 0, null, 8, null);
                    this.f107453l = 33;
                    if (queryResultM42652a23.mo42628d(this) == objF) {
                        return objF;
                    }
                }
                if (this.f107454m > 13) {
                    break;
                }
                if (this.f107454m <= 14) {
                    queryResultM42652a25 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "ALTER TABLE `notification` ADD COLUMN `receive_date` TEXT NOT NULL DEFAULT '2024-01-01'", 0, null, 8, null);
                    this.f107453l = 36;
                    if (queryResultM42652a25.mo42628d(this) == objF) {
                        return objF;
                    }
                }
                if (this.f107454m > 15) {
                    break;
                }
                if (this.f107454m <= 16) {
                    queryResultM42652a27 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "DELETE FROM dividing", 0, null, 8, null);
                    this.f107453l = 39;
                    if (queryResultM42652a27.mo42628d(this) == objF) {
                        return objF;
                    }
                }
                j3 = this.f107454m;
                long j1114 = this.f107455n;
                if (j3 <= 18) {
                    break;
                }
                j4 = this.f107454m;
                long j1115 = this.f107455n;
                if (j4 <= 20) {
                    queryResultM42652a29 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "INSERT INTO reading_time_v2 (book,  translation, seconds, clicks, sent, day) SELECT book, translation, seconds, clicks, sent, day || \"!\" FROM reading_time_v2 GROUP BY book, translation, day HAVING COUNT(*) > 1", 0, null, 8, null);
                    this.f107453l = 42;
                    if (queryResultM42652a29.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a30 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "DELETE FROM reading_time_v2 WHERE book || translation || day IN (SELECT book || translation || day  FROM reading_time_v2 GROUP BY  book, translation, day HAVING  COUNT(*) > 1)", 0, null, 8, null);
                    this.f107453l = 43;
                    if (queryResultM42652a30.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a31 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "UPDATE reading_time_v2 SET day = SUBSTR(day, 0, 11) WHERE day LIKE \"%!\"", 0, null, 8, null);
                    this.f107453l = 44;
                    if (queryResultM42652a31.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a32 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE INDEX IF NOT EXISTS `reading_time_book_index_v2` ON `reading_time_v2` (`book`)", 0, null, 8, null);
                    this.f107453l = 45;
                    if (queryResultM42652a32.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a33 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE INDEX IF NOT EXISTS `reading_time_day_index` ON `reading_time_v2` (`day`)", 0, null, 8, null);
                    this.f107453l = 46;
                    if (queryResultM42652a33.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a34 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE INDEX IF NOT EXISTS `reading_time_day_sent_index` ON `reading_time_v2` (`day`, `sent`)", 0, null, 8, null);
                    this.f107453l = 47;
                    if (queryResultM42652a34.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a35 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE UNIQUE INDEX IF NOT EXISTS `reading_time_unique_index_v2` ON `reading_time_v2` (`book`, `day`, `translation`)", 0, null, 8, null);
                    this.f107453l = 48;
                    if (queryResultM42652a35.mo42628d(this) == objF) {
                        return objF;
                    }
                }
                return Unit.f175455a;
            case 12:
                ResultKt.m150695b(obj);
                queryResultM42652a10 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "UPDATE book_statistics SET file_name = REPLACE(file_name, ']','')", 0, null, 8, null);
                this.f107453l = 13;
                if (queryResultM42652a10.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a11 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "UPDATE book_statistics SET file_name = REPLACE(file_name, '\\\\','')", 0, null, 8, null);
                this.f107453l = 14;
                if (queryResultM42652a11.mo42628d(this) == objF) {
                    return objF;
                }
                if (this.f107454m > 5) {
                    break;
                }
                if (this.f107454m <= 6) {
                    break;
                }
                if (this.f107454m > 7) {
                    break;
                }
                if (this.f107454m > 8) {
                    break;
                }
                if (this.f107454m <= 9) {
                    break;
                }
                if (this.f107454m > 10) {
                    break;
                }
                if (this.f107454m > 11) {
                    break;
                }
                if (this.f107454m <= 12) {
                    queryResultM42652a23 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE TABLE IF NOT EXISTS `notification` (`title` TEXT, `description` TEXT NOT NULL, `image` TEXT,`link` TEXT, `_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL)", 0, null, 8, null);
                    this.f107453l = 33;
                    if (queryResultM42652a23.mo42628d(this) == objF) {
                        return objF;
                    }
                }
                if (this.f107454m > 13) {
                    break;
                }
                if (this.f107454m <= 14) {
                    queryResultM42652a25 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "ALTER TABLE `notification` ADD COLUMN `receive_date` TEXT NOT NULL DEFAULT '2024-01-01'", 0, null, 8, null);
                    this.f107453l = 36;
                    if (queryResultM42652a25.mo42628d(this) == objF) {
                        return objF;
                    }
                }
                if (this.f107454m > 15) {
                    break;
                }
                if (this.f107454m <= 16) {
                    queryResultM42652a27 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "DELETE FROM dividing", 0, null, 8, null);
                    this.f107453l = 39;
                    if (queryResultM42652a27.mo42628d(this) == objF) {
                        return objF;
                    }
                }
                j3 = this.f107454m;
                long j1116 = this.f107455n;
                if (j3 <= 18) {
                    break;
                }
                j4 = this.f107454m;
                long j1117 = this.f107455n;
                if (j4 <= 20) {
                    queryResultM42652a29 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "INSERT INTO reading_time_v2 (book,  translation, seconds, clicks, sent, day) SELECT book, translation, seconds, clicks, sent, day || \"!\" FROM reading_time_v2 GROUP BY book, translation, day HAVING COUNT(*) > 1", 0, null, 8, null);
                    this.f107453l = 42;
                    if (queryResultM42652a29.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a30 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "DELETE FROM reading_time_v2 WHERE book || translation || day IN (SELECT book || translation || day  FROM reading_time_v2 GROUP BY  book, translation, day HAVING  COUNT(*) > 1)", 0, null, 8, null);
                    this.f107453l = 43;
                    if (queryResultM42652a30.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a31 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "UPDATE reading_time_v2 SET day = SUBSTR(day, 0, 11) WHERE day LIKE \"%!\"", 0, null, 8, null);
                    this.f107453l = 44;
                    if (queryResultM42652a31.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a32 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE INDEX IF NOT EXISTS `reading_time_book_index_v2` ON `reading_time_v2` (`book`)", 0, null, 8, null);
                    this.f107453l = 45;
                    if (queryResultM42652a32.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a33 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE INDEX IF NOT EXISTS `reading_time_day_index` ON `reading_time_v2` (`day`)", 0, null, 8, null);
                    this.f107453l = 46;
                    if (queryResultM42652a33.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a34 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE INDEX IF NOT EXISTS `reading_time_day_sent_index` ON `reading_time_v2` (`day`, `sent`)", 0, null, 8, null);
                    this.f107453l = 47;
                    if (queryResultM42652a34.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a35 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE UNIQUE INDEX IF NOT EXISTS `reading_time_unique_index_v2` ON `reading_time_v2` (`book`, `day`, `translation`)", 0, null, 8, null);
                    this.f107453l = 48;
                    if (queryResultM42652a35.mo42628d(this) == objF) {
                        return objF;
                    }
                }
                return Unit.f175455a;
            case 13:
                ResultKt.m150695b(obj);
                queryResultM42652a11 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "UPDATE book_statistics SET file_name = REPLACE(file_name, '\\\\','')", 0, null, 8, null);
                this.f107453l = 14;
                if (queryResultM42652a11.mo42628d(this) == objF) {
                    return objF;
                }
                if (this.f107454m > 5) {
                    break;
                }
                if (this.f107454m <= 6) {
                    break;
                }
                if (this.f107454m > 7) {
                    break;
                }
                if (this.f107454m > 8) {
                    break;
                }
                if (this.f107454m <= 9) {
                    break;
                }
                if (this.f107454m > 10) {
                    break;
                }
                if (this.f107454m > 11) {
                    break;
                }
                if (this.f107454m <= 12) {
                    queryResultM42652a23 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE TABLE IF NOT EXISTS `notification` (`title` TEXT, `description` TEXT NOT NULL, `image` TEXT,`link` TEXT, `_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL)", 0, null, 8, null);
                    this.f107453l = 33;
                    if (queryResultM42652a23.mo42628d(this) == objF) {
                        return objF;
                    }
                }
                if (this.f107454m > 13) {
                    break;
                }
                if (this.f107454m <= 14) {
                    queryResultM42652a25 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "ALTER TABLE `notification` ADD COLUMN `receive_date` TEXT NOT NULL DEFAULT '2024-01-01'", 0, null, 8, null);
                    this.f107453l = 36;
                    if (queryResultM42652a25.mo42628d(this) == objF) {
                        return objF;
                    }
                }
                if (this.f107454m > 15) {
                    break;
                }
                if (this.f107454m <= 16) {
                    queryResultM42652a27 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "DELETE FROM dividing", 0, null, 8, null);
                    this.f107453l = 39;
                    if (queryResultM42652a27.mo42628d(this) == objF) {
                        return objF;
                    }
                }
                j3 = this.f107454m;
                long j1118 = this.f107455n;
                if (j3 <= 18) {
                    break;
                }
                j4 = this.f107454m;
                long j1119 = this.f107455n;
                if (j4 <= 20) {
                    queryResultM42652a29 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "INSERT INTO reading_time_v2 (book,  translation, seconds, clicks, sent, day) SELECT book, translation, seconds, clicks, sent, day || \"!\" FROM reading_time_v2 GROUP BY book, translation, day HAVING COUNT(*) > 1", 0, null, 8, null);
                    this.f107453l = 42;
                    if (queryResultM42652a29.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a30 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "DELETE FROM reading_time_v2 WHERE book || translation || day IN (SELECT book || translation || day  FROM reading_time_v2 GROUP BY  book, translation, day HAVING  COUNT(*) > 1)", 0, null, 8, null);
                    this.f107453l = 43;
                    if (queryResultM42652a30.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a31 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "UPDATE reading_time_v2 SET day = SUBSTR(day, 0, 11) WHERE day LIKE \"%!\"", 0, null, 8, null);
                    this.f107453l = 44;
                    if (queryResultM42652a31.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a32 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE INDEX IF NOT EXISTS `reading_time_book_index_v2` ON `reading_time_v2` (`book`)", 0, null, 8, null);
                    this.f107453l = 45;
                    if (queryResultM42652a32.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a33 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE INDEX IF NOT EXISTS `reading_time_day_index` ON `reading_time_v2` (`day`)", 0, null, 8, null);
                    this.f107453l = 46;
                    if (queryResultM42652a33.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a34 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE INDEX IF NOT EXISTS `reading_time_day_sent_index` ON `reading_time_v2` (`day`, `sent`)", 0, null, 8, null);
                    this.f107453l = 47;
                    if (queryResultM42652a34.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a35 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE UNIQUE INDEX IF NOT EXISTS `reading_time_unique_index_v2` ON `reading_time_v2` (`book`, `day`, `translation`)", 0, null, 8, null);
                    this.f107453l = 48;
                    if (queryResultM42652a35.mo42628d(this) == objF) {
                        return objF;
                    }
                }
                return Unit.f175455a;
            case 14:
                ResultKt.m150695b(obj);
                if (this.f107454m > 5) {
                    break;
                }
                if (this.f107454m <= 6) {
                    break;
                }
                if (this.f107454m > 7) {
                    break;
                }
                if (this.f107454m > 8) {
                    break;
                }
                if (this.f107454m <= 9) {
                    break;
                }
                if (this.f107454m > 10) {
                    break;
                }
                if (this.f107454m > 11) {
                    break;
                }
                if (this.f107454m <= 12) {
                    queryResultM42652a23 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE TABLE IF NOT EXISTS `notification` (`title` TEXT, `description` TEXT NOT NULL, `image` TEXT,`link` TEXT, `_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL)", 0, null, 8, null);
                    this.f107453l = 33;
                    if (queryResultM42652a23.mo42628d(this) == objF) {
                        return objF;
                    }
                }
                if (this.f107454m > 13) {
                    break;
                }
                if (this.f107454m <= 14) {
                    queryResultM42652a25 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "ALTER TABLE `notification` ADD COLUMN `receive_date` TEXT NOT NULL DEFAULT '2024-01-01'", 0, null, 8, null);
                    this.f107453l = 36;
                    if (queryResultM42652a25.mo42628d(this) == objF) {
                        return objF;
                    }
                }
                if (this.f107454m > 15) {
                    break;
                }
                if (this.f107454m <= 16) {
                    queryResultM42652a27 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "DELETE FROM dividing", 0, null, 8, null);
                    this.f107453l = 39;
                    if (queryResultM42652a27.mo42628d(this) == objF) {
                        return objF;
                    }
                }
                j3 = this.f107454m;
                long j11110 = this.f107455n;
                if (j3 <= 18) {
                    break;
                }
                j4 = this.f107454m;
                long j11111 = this.f107455n;
                if (j4 <= 20) {
                    queryResultM42652a29 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "INSERT INTO reading_time_v2 (book,  translation, seconds, clicks, sent, day) SELECT book, translation, seconds, clicks, sent, day || \"!\" FROM reading_time_v2 GROUP BY book, translation, day HAVING COUNT(*) > 1", 0, null, 8, null);
                    this.f107453l = 42;
                    if (queryResultM42652a29.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a30 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "DELETE FROM reading_time_v2 WHERE book || translation || day IN (SELECT book || translation || day  FROM reading_time_v2 GROUP BY  book, translation, day HAVING  COUNT(*) > 1)", 0, null, 8, null);
                    this.f107453l = 43;
                    if (queryResultM42652a30.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a31 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "UPDATE reading_time_v2 SET day = SUBSTR(day, 0, 11) WHERE day LIKE \"%!\"", 0, null, 8, null);
                    this.f107453l = 44;
                    if (queryResultM42652a31.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a32 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE INDEX IF NOT EXISTS `reading_time_book_index_v2` ON `reading_time_v2` (`book`)", 0, null, 8, null);
                    this.f107453l = 45;
                    if (queryResultM42652a32.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a33 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE INDEX IF NOT EXISTS `reading_time_day_index` ON `reading_time_v2` (`day`)", 0, null, 8, null);
                    this.f107453l = 46;
                    if (queryResultM42652a33.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a34 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE INDEX IF NOT EXISTS `reading_time_day_sent_index` ON `reading_time_v2` (`day`, `sent`)", 0, null, 8, null);
                    this.f107453l = 47;
                    if (queryResultM42652a34.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a35 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE UNIQUE INDEX IF NOT EXISTS `reading_time_unique_index_v2` ON `reading_time_v2` (`book`, `day`, `translation`)", 0, null, 8, null);
                    this.f107453l = 48;
                    if (queryResultM42652a35.mo42628d(this) == objF) {
                        return objF;
                    }
                }
                return Unit.f175455a;
            case 15:
                ResultKt.m150695b(obj);
                queryResultM42652a12 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE UNIQUE INDEX offline_translation_index ON offline_translation (word, direction, translator)", 0, null, 8, null);
                this.f107453l = 16;
                if (queryResultM42652a12.mo42628d(this) == objF) {
                    return objF;
                }
                if (this.f107454m <= 6) {
                    break;
                }
                if (this.f107454m > 7) {
                    break;
                }
                if (this.f107454m > 8) {
                    break;
                }
                if (this.f107454m <= 9) {
                    break;
                }
                if (this.f107454m > 10) {
                    break;
                }
                if (this.f107454m > 11) {
                    break;
                }
                if (this.f107454m <= 12) {
                    queryResultM42652a23 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE TABLE IF NOT EXISTS `notification` (`title` TEXT, `description` TEXT NOT NULL, `image` TEXT,`link` TEXT, `_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL)", 0, null, 8, null);
                    this.f107453l = 33;
                    if (queryResultM42652a23.mo42628d(this) == objF) {
                        return objF;
                    }
                }
                if (this.f107454m > 13) {
                    break;
                }
                if (this.f107454m <= 14) {
                    queryResultM42652a25 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "ALTER TABLE `notification` ADD COLUMN `receive_date` TEXT NOT NULL DEFAULT '2024-01-01'", 0, null, 8, null);
                    this.f107453l = 36;
                    if (queryResultM42652a25.mo42628d(this) == objF) {
                        return objF;
                    }
                }
                if (this.f107454m > 15) {
                    break;
                }
                if (this.f107454m <= 16) {
                    queryResultM42652a27 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "DELETE FROM dividing", 0, null, 8, null);
                    this.f107453l = 39;
                    if (queryResultM42652a27.mo42628d(this) == objF) {
                        return objF;
                    }
                }
                j3 = this.f107454m;
                long j11112 = this.f107455n;
                if (j3 <= 18) {
                    break;
                }
                j4 = this.f107454m;
                long j11113 = this.f107455n;
                if (j4 <= 20) {
                    queryResultM42652a29 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "INSERT INTO reading_time_v2 (book,  translation, seconds, clicks, sent, day) SELECT book, translation, seconds, clicks, sent, day || \"!\" FROM reading_time_v2 GROUP BY book, translation, day HAVING COUNT(*) > 1", 0, null, 8, null);
                    this.f107453l = 42;
                    if (queryResultM42652a29.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a30 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "DELETE FROM reading_time_v2 WHERE book || translation || day IN (SELECT book || translation || day  FROM reading_time_v2 GROUP BY  book, translation, day HAVING  COUNT(*) > 1)", 0, null, 8, null);
                    this.f107453l = 43;
                    if (queryResultM42652a30.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a31 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "UPDATE reading_time_v2 SET day = SUBSTR(day, 0, 11) WHERE day LIKE \"%!\"", 0, null, 8, null);
                    this.f107453l = 44;
                    if (queryResultM42652a31.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a32 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE INDEX IF NOT EXISTS `reading_time_book_index_v2` ON `reading_time_v2` (`book`)", 0, null, 8, null);
                    this.f107453l = 45;
                    if (queryResultM42652a32.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a33 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE INDEX IF NOT EXISTS `reading_time_day_index` ON `reading_time_v2` (`day`)", 0, null, 8, null);
                    this.f107453l = 46;
                    if (queryResultM42652a33.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a34 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE INDEX IF NOT EXISTS `reading_time_day_sent_index` ON `reading_time_v2` (`day`, `sent`)", 0, null, 8, null);
                    this.f107453l = 47;
                    if (queryResultM42652a34.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a35 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE UNIQUE INDEX IF NOT EXISTS `reading_time_unique_index_v2` ON `reading_time_v2` (`book`, `day`, `translation`)", 0, null, 8, null);
                    this.f107453l = 48;
                    if (queryResultM42652a35.mo42628d(this) == objF) {
                        return objF;
                    }
                }
                return Unit.f175455a;
            case 16:
                ResultKt.m150695b(obj);
                if (this.f107454m <= 6) {
                    break;
                }
                if (this.f107454m > 7) {
                    break;
                }
                if (this.f107454m > 8) {
                    break;
                }
                if (this.f107454m <= 9) {
                    break;
                }
                if (this.f107454m > 10) {
                    break;
                }
                if (this.f107454m > 11) {
                    break;
                }
                if (this.f107454m <= 12) {
                    queryResultM42652a23 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE TABLE IF NOT EXISTS `notification` (`title` TEXT, `description` TEXT NOT NULL, `image` TEXT,`link` TEXT, `_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL)", 0, null, 8, null);
                    this.f107453l = 33;
                    if (queryResultM42652a23.mo42628d(this) == objF) {
                        return objF;
                    }
                }
                if (this.f107454m > 13) {
                    break;
                }
                if (this.f107454m <= 14) {
                    queryResultM42652a25 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "ALTER TABLE `notification` ADD COLUMN `receive_date` TEXT NOT NULL DEFAULT '2024-01-01'", 0, null, 8, null);
                    this.f107453l = 36;
                    if (queryResultM42652a25.mo42628d(this) == objF) {
                        return objF;
                    }
                }
                if (this.f107454m > 15) {
                    break;
                }
                if (this.f107454m <= 16) {
                    queryResultM42652a27 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "DELETE FROM dividing", 0, null, 8, null);
                    this.f107453l = 39;
                    if (queryResultM42652a27.mo42628d(this) == objF) {
                        return objF;
                    }
                }
                j3 = this.f107454m;
                long j11114 = this.f107455n;
                if (j3 <= 18) {
                    break;
                }
                j4 = this.f107454m;
                long j11115 = this.f107455n;
                if (j4 <= 20) {
                    queryResultM42652a29 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "INSERT INTO reading_time_v2 (book,  translation, seconds, clicks, sent, day) SELECT book, translation, seconds, clicks, sent, day || \"!\" FROM reading_time_v2 GROUP BY book, translation, day HAVING COUNT(*) > 1", 0, null, 8, null);
                    this.f107453l = 42;
                    if (queryResultM42652a29.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a30 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "DELETE FROM reading_time_v2 WHERE book || translation || day IN (SELECT book || translation || day  FROM reading_time_v2 GROUP BY  book, translation, day HAVING  COUNT(*) > 1)", 0, null, 8, null);
                    this.f107453l = 43;
                    if (queryResultM42652a30.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a31 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "UPDATE reading_time_v2 SET day = SUBSTR(day, 0, 11) WHERE day LIKE \"%!\"", 0, null, 8, null);
                    this.f107453l = 44;
                    if (queryResultM42652a31.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a32 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE INDEX IF NOT EXISTS `reading_time_book_index_v2` ON `reading_time_v2` (`book`)", 0, null, 8, null);
                    this.f107453l = 45;
                    if (queryResultM42652a32.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a33 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE INDEX IF NOT EXISTS `reading_time_day_index` ON `reading_time_v2` (`day`)", 0, null, 8, null);
                    this.f107453l = 46;
                    if (queryResultM42652a33.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a34 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE INDEX IF NOT EXISTS `reading_time_day_sent_index` ON `reading_time_v2` (`day`, `sent`)", 0, null, 8, null);
                    this.f107453l = 47;
                    if (queryResultM42652a34.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a35 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE UNIQUE INDEX IF NOT EXISTS `reading_time_unique_index_v2` ON `reading_time_v2` (`book`, `day`, `translation`)", 0, null, 8, null);
                    this.f107453l = 48;
                    if (queryResultM42652a35.mo42628d(this) == objF) {
                        return objF;
                    }
                }
                return Unit.f175455a;
            case 17:
                ResultKt.m150695b(obj);
                queryResultM42652a13 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE UNIQUE INDEX not_translatable_index ON not_translatable (text, direction, translator)", 0, null, 8, null);
                this.f107453l = 18;
                if (queryResultM42652a13.mo42628d(this) == objF) {
                    return objF;
                }
                if (this.f107454m > 7) {
                    break;
                }
                if (this.f107454m > 8) {
                    break;
                }
                if (this.f107454m <= 9) {
                    break;
                }
                if (this.f107454m > 10) {
                    break;
                }
                if (this.f107454m > 11) {
                    break;
                }
                if (this.f107454m <= 12) {
                    queryResultM42652a23 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE TABLE IF NOT EXISTS `notification` (`title` TEXT, `description` TEXT NOT NULL, `image` TEXT,`link` TEXT, `_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL)", 0, null, 8, null);
                    this.f107453l = 33;
                    if (queryResultM42652a23.mo42628d(this) == objF) {
                        return objF;
                    }
                }
                if (this.f107454m > 13) {
                    break;
                }
                if (this.f107454m <= 14) {
                    queryResultM42652a25 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "ALTER TABLE `notification` ADD COLUMN `receive_date` TEXT NOT NULL DEFAULT '2024-01-01'", 0, null, 8, null);
                    this.f107453l = 36;
                    if (queryResultM42652a25.mo42628d(this) == objF) {
                        return objF;
                    }
                }
                if (this.f107454m > 15) {
                    break;
                }
                if (this.f107454m <= 16) {
                    queryResultM42652a27 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "DELETE FROM dividing", 0, null, 8, null);
                    this.f107453l = 39;
                    if (queryResultM42652a27.mo42628d(this) == objF) {
                        return objF;
                    }
                }
                j3 = this.f107454m;
                long j11116 = this.f107455n;
                if (j3 <= 18) {
                    break;
                }
                j4 = this.f107454m;
                long j11117 = this.f107455n;
                if (j4 <= 20) {
                    queryResultM42652a29 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "INSERT INTO reading_time_v2 (book,  translation, seconds, clicks, sent, day) SELECT book, translation, seconds, clicks, sent, day || \"!\" FROM reading_time_v2 GROUP BY book, translation, day HAVING COUNT(*) > 1", 0, null, 8, null);
                    this.f107453l = 42;
                    if (queryResultM42652a29.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a30 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "DELETE FROM reading_time_v2 WHERE book || translation || day IN (SELECT book || translation || day  FROM reading_time_v2 GROUP BY  book, translation, day HAVING  COUNT(*) > 1)", 0, null, 8, null);
                    this.f107453l = 43;
                    if (queryResultM42652a30.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a31 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "UPDATE reading_time_v2 SET day = SUBSTR(day, 0, 11) WHERE day LIKE \"%!\"", 0, null, 8, null);
                    this.f107453l = 44;
                    if (queryResultM42652a31.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a32 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE INDEX IF NOT EXISTS `reading_time_book_index_v2` ON `reading_time_v2` (`book`)", 0, null, 8, null);
                    this.f107453l = 45;
                    if (queryResultM42652a32.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a33 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE INDEX IF NOT EXISTS `reading_time_day_index` ON `reading_time_v2` (`day`)", 0, null, 8, null);
                    this.f107453l = 46;
                    if (queryResultM42652a33.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a34 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE INDEX IF NOT EXISTS `reading_time_day_sent_index` ON `reading_time_v2` (`day`, `sent`)", 0, null, 8, null);
                    this.f107453l = 47;
                    if (queryResultM42652a34.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a35 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE UNIQUE INDEX IF NOT EXISTS `reading_time_unique_index_v2` ON `reading_time_v2` (`book`, `day`, `translation`)", 0, null, 8, null);
                    this.f107453l = 48;
                    if (queryResultM42652a35.mo42628d(this) == objF) {
                        return objF;
                    }
                }
                return Unit.f175455a;
            case 18:
                ResultKt.m150695b(obj);
                if (this.f107454m > 7) {
                    break;
                }
                if (this.f107454m > 8) {
                    break;
                }
                if (this.f107454m <= 9) {
                    break;
                }
                if (this.f107454m > 10) {
                    break;
                }
                if (this.f107454m > 11) {
                    break;
                }
                if (this.f107454m <= 12) {
                    queryResultM42652a23 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE TABLE IF NOT EXISTS `notification` (`title` TEXT, `description` TEXT NOT NULL, `image` TEXT,`link` TEXT, `_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL)", 0, null, 8, null);
                    this.f107453l = 33;
                    if (queryResultM42652a23.mo42628d(this) == objF) {
                        return objF;
                    }
                }
                if (this.f107454m > 13) {
                    break;
                }
                if (this.f107454m <= 14) {
                    queryResultM42652a25 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "ALTER TABLE `notification` ADD COLUMN `receive_date` TEXT NOT NULL DEFAULT '2024-01-01'", 0, null, 8, null);
                    this.f107453l = 36;
                    if (queryResultM42652a25.mo42628d(this) == objF) {
                        return objF;
                    }
                }
                if (this.f107454m > 15) {
                    break;
                }
                if (this.f107454m <= 16) {
                    queryResultM42652a27 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "DELETE FROM dividing", 0, null, 8, null);
                    this.f107453l = 39;
                    if (queryResultM42652a27.mo42628d(this) == objF) {
                        return objF;
                    }
                }
                j3 = this.f107454m;
                long j11118 = this.f107455n;
                if (j3 <= 18) {
                    break;
                }
                j4 = this.f107454m;
                long j11119 = this.f107455n;
                if (j4 <= 20) {
                    queryResultM42652a29 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "INSERT INTO reading_time_v2 (book,  translation, seconds, clicks, sent, day) SELECT book, translation, seconds, clicks, sent, day || \"!\" FROM reading_time_v2 GROUP BY book, translation, day HAVING COUNT(*) > 1", 0, null, 8, null);
                    this.f107453l = 42;
                    if (queryResultM42652a29.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a30 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "DELETE FROM reading_time_v2 WHERE book || translation || day IN (SELECT book || translation || day  FROM reading_time_v2 GROUP BY  book, translation, day HAVING  COUNT(*) > 1)", 0, null, 8, null);
                    this.f107453l = 43;
                    if (queryResultM42652a30.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a31 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "UPDATE reading_time_v2 SET day = SUBSTR(day, 0, 11) WHERE day LIKE \"%!\"", 0, null, 8, null);
                    this.f107453l = 44;
                    if (queryResultM42652a31.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a32 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE INDEX IF NOT EXISTS `reading_time_book_index_v2` ON `reading_time_v2` (`book`)", 0, null, 8, null);
                    this.f107453l = 45;
                    if (queryResultM42652a32.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a33 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE INDEX IF NOT EXISTS `reading_time_day_index` ON `reading_time_v2` (`day`)", 0, null, 8, null);
                    this.f107453l = 46;
                    if (queryResultM42652a33.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a34 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE INDEX IF NOT EXISTS `reading_time_day_sent_index` ON `reading_time_v2` (`day`, `sent`)", 0, null, 8, null);
                    this.f107453l = 47;
                    if (queryResultM42652a34.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a35 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE UNIQUE INDEX IF NOT EXISTS `reading_time_unique_index_v2` ON `reading_time_v2` (`book`, `day`, `translation`)", 0, null, 8, null);
                    this.f107453l = 48;
                    if (queryResultM42652a35.mo42628d(this) == objF) {
                        return objF;
                    }
                }
                return Unit.f175455a;
            case 19:
                ResultKt.m150695b(obj);
                queryResultM42652a14 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE UNIQUE INDEX recommendation_index ON recommendation (word, language)", 0, null, 8, null);
                this.f107453l = 20;
                if (queryResultM42652a14.mo42628d(this) == objF) {
                    return objF;
                }
                if (this.f107454m > 8) {
                    break;
                }
                if (this.f107454m <= 9) {
                    break;
                }
                if (this.f107454m > 10) {
                    break;
                }
                if (this.f107454m > 11) {
                    break;
                }
                if (this.f107454m <= 12) {
                    queryResultM42652a23 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE TABLE IF NOT EXISTS `notification` (`title` TEXT, `description` TEXT NOT NULL, `image` TEXT,`link` TEXT, `_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL)", 0, null, 8, null);
                    this.f107453l = 33;
                    if (queryResultM42652a23.mo42628d(this) == objF) {
                        return objF;
                    }
                }
                if (this.f107454m > 13) {
                    break;
                }
                if (this.f107454m <= 14) {
                    queryResultM42652a25 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "ALTER TABLE `notification` ADD COLUMN `receive_date` TEXT NOT NULL DEFAULT '2024-01-01'", 0, null, 8, null);
                    this.f107453l = 36;
                    if (queryResultM42652a25.mo42628d(this) == objF) {
                        return objF;
                    }
                }
                if (this.f107454m > 15) {
                    break;
                }
                if (this.f107454m <= 16) {
                    queryResultM42652a27 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "DELETE FROM dividing", 0, null, 8, null);
                    this.f107453l = 39;
                    if (queryResultM42652a27.mo42628d(this) == objF) {
                        return objF;
                    }
                }
                j3 = this.f107454m;
                long j111110 = this.f107455n;
                if (j3 <= 18) {
                    break;
                }
                j4 = this.f107454m;
                long j111111 = this.f107455n;
                if (j4 <= 20) {
                    queryResultM42652a29 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "INSERT INTO reading_time_v2 (book,  translation, seconds, clicks, sent, day) SELECT book, translation, seconds, clicks, sent, day || \"!\" FROM reading_time_v2 GROUP BY book, translation, day HAVING COUNT(*) > 1", 0, null, 8, null);
                    this.f107453l = 42;
                    if (queryResultM42652a29.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a30 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "DELETE FROM reading_time_v2 WHERE book || translation || day IN (SELECT book || translation || day  FROM reading_time_v2 GROUP BY  book, translation, day HAVING  COUNT(*) > 1)", 0, null, 8, null);
                    this.f107453l = 43;
                    if (queryResultM42652a30.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a31 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "UPDATE reading_time_v2 SET day = SUBSTR(day, 0, 11) WHERE day LIKE \"%!\"", 0, null, 8, null);
                    this.f107453l = 44;
                    if (queryResultM42652a31.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a32 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE INDEX IF NOT EXISTS `reading_time_book_index_v2` ON `reading_time_v2` (`book`)", 0, null, 8, null);
                    this.f107453l = 45;
                    if (queryResultM42652a32.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a33 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE INDEX IF NOT EXISTS `reading_time_day_index` ON `reading_time_v2` (`day`)", 0, null, 8, null);
                    this.f107453l = 46;
                    if (queryResultM42652a33.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a34 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE INDEX IF NOT EXISTS `reading_time_day_sent_index` ON `reading_time_v2` (`day`, `sent`)", 0, null, 8, null);
                    this.f107453l = 47;
                    if (queryResultM42652a34.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a35 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE UNIQUE INDEX IF NOT EXISTS `reading_time_unique_index_v2` ON `reading_time_v2` (`book`, `day`, `translation`)", 0, null, 8, null);
                    this.f107453l = 48;
                    if (queryResultM42652a35.mo42628d(this) == objF) {
                        return objF;
                    }
                }
                return Unit.f175455a;
            case 20:
                ResultKt.m150695b(obj);
                if (this.f107454m > 8) {
                    break;
                }
                if (this.f107454m <= 9) {
                    break;
                }
                if (this.f107454m > 10) {
                    break;
                }
                if (this.f107454m > 11) {
                    break;
                }
                if (this.f107454m <= 12) {
                    queryResultM42652a23 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE TABLE IF NOT EXISTS `notification` (`title` TEXT, `description` TEXT NOT NULL, `image` TEXT,`link` TEXT, `_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL)", 0, null, 8, null);
                    this.f107453l = 33;
                    if (queryResultM42652a23.mo42628d(this) == objF) {
                        return objF;
                    }
                }
                if (this.f107454m > 13) {
                    break;
                }
                if (this.f107454m <= 14) {
                    queryResultM42652a25 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "ALTER TABLE `notification` ADD COLUMN `receive_date` TEXT NOT NULL DEFAULT '2024-01-01'", 0, null, 8, null);
                    this.f107453l = 36;
                    if (queryResultM42652a25.mo42628d(this) == objF) {
                        return objF;
                    }
                }
                if (this.f107454m > 15) {
                    break;
                }
                if (this.f107454m <= 16) {
                    queryResultM42652a27 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "DELETE FROM dividing", 0, null, 8, null);
                    this.f107453l = 39;
                    if (queryResultM42652a27.mo42628d(this) == objF) {
                        return objF;
                    }
                }
                j3 = this.f107454m;
                long j111112 = this.f107455n;
                if (j3 <= 18) {
                    break;
                }
                j4 = this.f107454m;
                long j111113 = this.f107455n;
                if (j4 <= 20) {
                    queryResultM42652a29 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "INSERT INTO reading_time_v2 (book,  translation, seconds, clicks, sent, day) SELECT book, translation, seconds, clicks, sent, day || \"!\" FROM reading_time_v2 GROUP BY book, translation, day HAVING COUNT(*) > 1", 0, null, 8, null);
                    this.f107453l = 42;
                    if (queryResultM42652a29.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a30 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "DELETE FROM reading_time_v2 WHERE book || translation || day IN (SELECT book || translation || day  FROM reading_time_v2 GROUP BY  book, translation, day HAVING  COUNT(*) > 1)", 0, null, 8, null);
                    this.f107453l = 43;
                    if (queryResultM42652a30.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a31 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "UPDATE reading_time_v2 SET day = SUBSTR(day, 0, 11) WHERE day LIKE \"%!\"", 0, null, 8, null);
                    this.f107453l = 44;
                    if (queryResultM42652a31.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a32 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE INDEX IF NOT EXISTS `reading_time_book_index_v2` ON `reading_time_v2` (`book`)", 0, null, 8, null);
                    this.f107453l = 45;
                    if (queryResultM42652a32.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a33 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE INDEX IF NOT EXISTS `reading_time_day_index` ON `reading_time_v2` (`day`)", 0, null, 8, null);
                    this.f107453l = 46;
                    if (queryResultM42652a33.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a34 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE INDEX IF NOT EXISTS `reading_time_day_sent_index` ON `reading_time_v2` (`day`, `sent`)", 0, null, 8, null);
                    this.f107453l = 47;
                    if (queryResultM42652a34.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a35 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE UNIQUE INDEX IF NOT EXISTS `reading_time_unique_index_v2` ON `reading_time_v2` (`book`, `day`, `translation`)", 0, null, 8, null);
                    this.f107453l = 48;
                    if (queryResultM42652a35.mo42628d(this) == objF) {
                        return objF;
                    }
                }
                return Unit.f175455a;
            case 21:
                ResultKt.m150695b(obj);
                queryResultM42652a15 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE UNIQUE INDEX IF NOT EXISTS `reword_reference_index` ON `reword_reference` (`word`, `part_of_speech`)", 0, null, 8, null);
                this.f107453l = 22;
                if (queryResultM42652a15.mo42628d(this) == objF) {
                    return objF;
                }
                if (this.f107454m <= 9) {
                    break;
                }
                if (this.f107454m > 10) {
                    break;
                }
                if (this.f107454m > 11) {
                    break;
                }
                if (this.f107454m <= 12) {
                    queryResultM42652a23 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE TABLE IF NOT EXISTS `notification` (`title` TEXT, `description` TEXT NOT NULL, `image` TEXT,`link` TEXT, `_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL)", 0, null, 8, null);
                    this.f107453l = 33;
                    if (queryResultM42652a23.mo42628d(this) == objF) {
                        return objF;
                    }
                }
                if (this.f107454m > 13) {
                    break;
                }
                if (this.f107454m <= 14) {
                    queryResultM42652a25 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "ALTER TABLE `notification` ADD COLUMN `receive_date` TEXT NOT NULL DEFAULT '2024-01-01'", 0, null, 8, null);
                    this.f107453l = 36;
                    if (queryResultM42652a25.mo42628d(this) == objF) {
                        return objF;
                    }
                }
                if (this.f107454m > 15) {
                    break;
                }
                if (this.f107454m <= 16) {
                    queryResultM42652a27 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "DELETE FROM dividing", 0, null, 8, null);
                    this.f107453l = 39;
                    if (queryResultM42652a27.mo42628d(this) == objF) {
                        return objF;
                    }
                }
                j3 = this.f107454m;
                long j111114 = this.f107455n;
                if (j3 <= 18) {
                    break;
                }
                j4 = this.f107454m;
                long j111115 = this.f107455n;
                if (j4 <= 20) {
                    queryResultM42652a29 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "INSERT INTO reading_time_v2 (book,  translation, seconds, clicks, sent, day) SELECT book, translation, seconds, clicks, sent, day || \"!\" FROM reading_time_v2 GROUP BY book, translation, day HAVING COUNT(*) > 1", 0, null, 8, null);
                    this.f107453l = 42;
                    if (queryResultM42652a29.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a30 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "DELETE FROM reading_time_v2 WHERE book || translation || day IN (SELECT book || translation || day  FROM reading_time_v2 GROUP BY  book, translation, day HAVING  COUNT(*) > 1)", 0, null, 8, null);
                    this.f107453l = 43;
                    if (queryResultM42652a30.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a31 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "UPDATE reading_time_v2 SET day = SUBSTR(day, 0, 11) WHERE day LIKE \"%!\"", 0, null, 8, null);
                    this.f107453l = 44;
                    if (queryResultM42652a31.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a32 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE INDEX IF NOT EXISTS `reading_time_book_index_v2` ON `reading_time_v2` (`book`)", 0, null, 8, null);
                    this.f107453l = 45;
                    if (queryResultM42652a32.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a33 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE INDEX IF NOT EXISTS `reading_time_day_index` ON `reading_time_v2` (`day`)", 0, null, 8, null);
                    this.f107453l = 46;
                    if (queryResultM42652a33.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a34 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE INDEX IF NOT EXISTS `reading_time_day_sent_index` ON `reading_time_v2` (`day`, `sent`)", 0, null, 8, null);
                    this.f107453l = 47;
                    if (queryResultM42652a34.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a35 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE UNIQUE INDEX IF NOT EXISTS `reading_time_unique_index_v2` ON `reading_time_v2` (`book`, `day`, `translation`)", 0, null, 8, null);
                    this.f107453l = 48;
                    if (queryResultM42652a35.mo42628d(this) == objF) {
                        return objF;
                    }
                }
                return Unit.f175455a;
            case 22:
                ResultKt.m150695b(obj);
                if (this.f107454m <= 9) {
                    break;
                }
                if (this.f107454m > 10) {
                    break;
                }
                if (this.f107454m > 11) {
                    break;
                }
                if (this.f107454m <= 12) {
                    queryResultM42652a23 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE TABLE IF NOT EXISTS `notification` (`title` TEXT, `description` TEXT NOT NULL, `image` TEXT,`link` TEXT, `_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL)", 0, null, 8, null);
                    this.f107453l = 33;
                    if (queryResultM42652a23.mo42628d(this) == objF) {
                        return objF;
                    }
                }
                if (this.f107454m > 13) {
                    break;
                }
                if (this.f107454m <= 14) {
                    queryResultM42652a25 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "ALTER TABLE `notification` ADD COLUMN `receive_date` TEXT NOT NULL DEFAULT '2024-01-01'", 0, null, 8, null);
                    this.f107453l = 36;
                    if (queryResultM42652a25.mo42628d(this) == objF) {
                        return objF;
                    }
                }
                if (this.f107454m > 15) {
                    break;
                }
                if (this.f107454m <= 16) {
                    queryResultM42652a27 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "DELETE FROM dividing", 0, null, 8, null);
                    this.f107453l = 39;
                    if (queryResultM42652a27.mo42628d(this) == objF) {
                        return objF;
                    }
                }
                j3 = this.f107454m;
                long j111116 = this.f107455n;
                if (j3 <= 18) {
                    break;
                }
                j4 = this.f107454m;
                long j111117 = this.f107455n;
                if (j4 <= 20) {
                    queryResultM42652a29 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "INSERT INTO reading_time_v2 (book,  translation, seconds, clicks, sent, day) SELECT book, translation, seconds, clicks, sent, day || \"!\" FROM reading_time_v2 GROUP BY book, translation, day HAVING COUNT(*) > 1", 0, null, 8, null);
                    this.f107453l = 42;
                    if (queryResultM42652a29.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a30 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "DELETE FROM reading_time_v2 WHERE book || translation || day IN (SELECT book || translation || day  FROM reading_time_v2 GROUP BY  book, translation, day HAVING  COUNT(*) > 1)", 0, null, 8, null);
                    this.f107453l = 43;
                    if (queryResultM42652a30.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a31 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "UPDATE reading_time_v2 SET day = SUBSTR(day, 0, 11) WHERE day LIKE \"%!\"", 0, null, 8, null);
                    this.f107453l = 44;
                    if (queryResultM42652a31.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a32 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE INDEX IF NOT EXISTS `reading_time_book_index_v2` ON `reading_time_v2` (`book`)", 0, null, 8, null);
                    this.f107453l = 45;
                    if (queryResultM42652a32.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a33 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE INDEX IF NOT EXISTS `reading_time_day_index` ON `reading_time_v2` (`day`)", 0, null, 8, null);
                    this.f107453l = 46;
                    if (queryResultM42652a33.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a34 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE INDEX IF NOT EXISTS `reading_time_day_sent_index` ON `reading_time_v2` (`day`, `sent`)", 0, null, 8, null);
                    this.f107453l = 47;
                    if (queryResultM42652a34.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a35 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE UNIQUE INDEX IF NOT EXISTS `reading_time_unique_index_v2` ON `reading_time_v2` (`book`, `day`, `translation`)", 0, null, 8, null);
                    this.f107453l = 48;
                    if (queryResultM42652a35.mo42628d(this) == objF) {
                        return objF;
                    }
                }
                return Unit.f175455a;
            case 23:
                ResultKt.m150695b(obj);
                queryResultM42652a16 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE UNIQUE INDEX IF NOT EXISTS `reading_time_unique_index` ON `reading_time` (`book`, `date`, `translation`)", 0, null, 8, null);
                this.f107453l = 24;
                if (queryResultM42652a16.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a17 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE INDEX IF NOT EXISTS `reading_time_book_index` ON `reading_time` (`book`)", 0, null, 8, null);
                this.f107453l = 25;
                if (queryResultM42652a17.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a18 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE INDEX IF NOT EXISTS `reading_time_date_index` ON `reading_time` (`date`)", 0, null, 8, null);
                this.f107453l = 26;
                if (queryResultM42652a18.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a19 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE INDEX IF NOT EXISTS `reading_time_date_sent_index` ON `reading_time` (`date`, `sent`)", 0, null, 8, null);
                this.f107453l = 27;
                if (queryResultM42652a19.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a20 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE INDEX IF NOT EXISTS `reading_time_id_index` ON `reading_time` (`_id`)", 0, null, 8, null);
                this.f107453l = 28;
                if (queryResultM42652a20.mo42628d(this) == objF) {
                    return objF;
                }
                if (this.f107454m > 10) {
                    break;
                }
                if (this.f107454m > 11) {
                    break;
                }
                if (this.f107454m <= 12) {
                    queryResultM42652a23 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE TABLE IF NOT EXISTS `notification` (`title` TEXT, `description` TEXT NOT NULL, `image` TEXT,`link` TEXT, `_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL)", 0, null, 8, null);
                    this.f107453l = 33;
                    if (queryResultM42652a23.mo42628d(this) == objF) {
                        return objF;
                    }
                }
                if (this.f107454m > 13) {
                    break;
                }
                if (this.f107454m <= 14) {
                    queryResultM42652a25 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "ALTER TABLE `notification` ADD COLUMN `receive_date` TEXT NOT NULL DEFAULT '2024-01-01'", 0, null, 8, null);
                    this.f107453l = 36;
                    if (queryResultM42652a25.mo42628d(this) == objF) {
                        return objF;
                    }
                }
                if (this.f107454m > 15) {
                    break;
                }
                if (this.f107454m <= 16) {
                    queryResultM42652a27 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "DELETE FROM dividing", 0, null, 8, null);
                    this.f107453l = 39;
                    if (queryResultM42652a27.mo42628d(this) == objF) {
                        return objF;
                    }
                }
                j3 = this.f107454m;
                long j111118 = this.f107455n;
                if (j3 <= 18) {
                    break;
                }
                j4 = this.f107454m;
                long j111119 = this.f107455n;
                if (j4 <= 20) {
                    queryResultM42652a29 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "INSERT INTO reading_time_v2 (book,  translation, seconds, clicks, sent, day) SELECT book, translation, seconds, clicks, sent, day || \"!\" FROM reading_time_v2 GROUP BY book, translation, day HAVING COUNT(*) > 1", 0, null, 8, null);
                    this.f107453l = 42;
                    if (queryResultM42652a29.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a30 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "DELETE FROM reading_time_v2 WHERE book || translation || day IN (SELECT book || translation || day  FROM reading_time_v2 GROUP BY  book, translation, day HAVING  COUNT(*) > 1)", 0, null, 8, null);
                    this.f107453l = 43;
                    if (queryResultM42652a30.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a31 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "UPDATE reading_time_v2 SET day = SUBSTR(day, 0, 11) WHERE day LIKE \"%!\"", 0, null, 8, null);
                    this.f107453l = 44;
                    if (queryResultM42652a31.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a32 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE INDEX IF NOT EXISTS `reading_time_book_index_v2` ON `reading_time_v2` (`book`)", 0, null, 8, null);
                    this.f107453l = 45;
                    if (queryResultM42652a32.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a33 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE INDEX IF NOT EXISTS `reading_time_day_index` ON `reading_time_v2` (`day`)", 0, null, 8, null);
                    this.f107453l = 46;
                    if (queryResultM42652a33.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a34 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE INDEX IF NOT EXISTS `reading_time_day_sent_index` ON `reading_time_v2` (`day`, `sent`)", 0, null, 8, null);
                    this.f107453l = 47;
                    if (queryResultM42652a34.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a35 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE UNIQUE INDEX IF NOT EXISTS `reading_time_unique_index_v2` ON `reading_time_v2` (`book`, `day`, `translation`)", 0, null, 8, null);
                    this.f107453l = 48;
                    if (queryResultM42652a35.mo42628d(this) == objF) {
                        return objF;
                    }
                }
                return Unit.f175455a;
            case 24:
                ResultKt.m150695b(obj);
                queryResultM42652a17 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE INDEX IF NOT EXISTS `reading_time_book_index` ON `reading_time` (`book`)", 0, null, 8, null);
                this.f107453l = 25;
                if (queryResultM42652a17.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a18 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE INDEX IF NOT EXISTS `reading_time_date_index` ON `reading_time` (`date`)", 0, null, 8, null);
                this.f107453l = 26;
                if (queryResultM42652a18.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a19 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE INDEX IF NOT EXISTS `reading_time_date_sent_index` ON `reading_time` (`date`, `sent`)", 0, null, 8, null);
                this.f107453l = 27;
                if (queryResultM42652a19.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a20 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE INDEX IF NOT EXISTS `reading_time_id_index` ON `reading_time` (`_id`)", 0, null, 8, null);
                this.f107453l = 28;
                if (queryResultM42652a20.mo42628d(this) == objF) {
                    return objF;
                }
                if (this.f107454m > 10) {
                    break;
                }
                if (this.f107454m > 11) {
                    break;
                }
                if (this.f107454m <= 12) {
                    queryResultM42652a23 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE TABLE IF NOT EXISTS `notification` (`title` TEXT, `description` TEXT NOT NULL, `image` TEXT,`link` TEXT, `_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL)", 0, null, 8, null);
                    this.f107453l = 33;
                    if (queryResultM42652a23.mo42628d(this) == objF) {
                        return objF;
                    }
                }
                if (this.f107454m > 13) {
                    break;
                }
                if (this.f107454m <= 14) {
                    queryResultM42652a25 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "ALTER TABLE `notification` ADD COLUMN `receive_date` TEXT NOT NULL DEFAULT '2024-01-01'", 0, null, 8, null);
                    this.f107453l = 36;
                    if (queryResultM42652a25.mo42628d(this) == objF) {
                        return objF;
                    }
                }
                if (this.f107454m > 15) {
                    break;
                }
                if (this.f107454m <= 16) {
                    queryResultM42652a27 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "DELETE FROM dividing", 0, null, 8, null);
                    this.f107453l = 39;
                    if (queryResultM42652a27.mo42628d(this) == objF) {
                        return objF;
                    }
                }
                j3 = this.f107454m;
                long j1111110 = this.f107455n;
                if (j3 <= 18) {
                    break;
                }
                j4 = this.f107454m;
                long j1111111 = this.f107455n;
                if (j4 <= 20) {
                    queryResultM42652a29 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "INSERT INTO reading_time_v2 (book,  translation, seconds, clicks, sent, day) SELECT book, translation, seconds, clicks, sent, day || \"!\" FROM reading_time_v2 GROUP BY book, translation, day HAVING COUNT(*) > 1", 0, null, 8, null);
                    this.f107453l = 42;
                    if (queryResultM42652a29.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a30 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "DELETE FROM reading_time_v2 WHERE book || translation || day IN (SELECT book || translation || day  FROM reading_time_v2 GROUP BY  book, translation, day HAVING  COUNT(*) > 1)", 0, null, 8, null);
                    this.f107453l = 43;
                    if (queryResultM42652a30.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a31 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "UPDATE reading_time_v2 SET day = SUBSTR(day, 0, 11) WHERE day LIKE \"%!\"", 0, null, 8, null);
                    this.f107453l = 44;
                    if (queryResultM42652a31.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a32 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE INDEX IF NOT EXISTS `reading_time_book_index_v2` ON `reading_time_v2` (`book`)", 0, null, 8, null);
                    this.f107453l = 45;
                    if (queryResultM42652a32.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a33 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE INDEX IF NOT EXISTS `reading_time_day_index` ON `reading_time_v2` (`day`)", 0, null, 8, null);
                    this.f107453l = 46;
                    if (queryResultM42652a33.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a34 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE INDEX IF NOT EXISTS `reading_time_day_sent_index` ON `reading_time_v2` (`day`, `sent`)", 0, null, 8, null);
                    this.f107453l = 47;
                    if (queryResultM42652a34.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a35 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE UNIQUE INDEX IF NOT EXISTS `reading_time_unique_index_v2` ON `reading_time_v2` (`book`, `day`, `translation`)", 0, null, 8, null);
                    this.f107453l = 48;
                    if (queryResultM42652a35.mo42628d(this) == objF) {
                        return objF;
                    }
                }
                return Unit.f175455a;
            case 25:
                ResultKt.m150695b(obj);
                queryResultM42652a18 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE INDEX IF NOT EXISTS `reading_time_date_index` ON `reading_time` (`date`)", 0, null, 8, null);
                this.f107453l = 26;
                if (queryResultM42652a18.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a19 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE INDEX IF NOT EXISTS `reading_time_date_sent_index` ON `reading_time` (`date`, `sent`)", 0, null, 8, null);
                this.f107453l = 27;
                if (queryResultM42652a19.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a20 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE INDEX IF NOT EXISTS `reading_time_id_index` ON `reading_time` (`_id`)", 0, null, 8, null);
                this.f107453l = 28;
                if (queryResultM42652a20.mo42628d(this) == objF) {
                    return objF;
                }
                if (this.f107454m > 10) {
                    break;
                }
                if (this.f107454m > 11) {
                    break;
                }
                if (this.f107454m <= 12) {
                    queryResultM42652a23 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE TABLE IF NOT EXISTS `notification` (`title` TEXT, `description` TEXT NOT NULL, `image` TEXT,`link` TEXT, `_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL)", 0, null, 8, null);
                    this.f107453l = 33;
                    if (queryResultM42652a23.mo42628d(this) == objF) {
                        return objF;
                    }
                }
                if (this.f107454m > 13) {
                    break;
                }
                if (this.f107454m <= 14) {
                    queryResultM42652a25 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "ALTER TABLE `notification` ADD COLUMN `receive_date` TEXT NOT NULL DEFAULT '2024-01-01'", 0, null, 8, null);
                    this.f107453l = 36;
                    if (queryResultM42652a25.mo42628d(this) == objF) {
                        return objF;
                    }
                }
                if (this.f107454m > 15) {
                    break;
                }
                if (this.f107454m <= 16) {
                    queryResultM42652a27 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "DELETE FROM dividing", 0, null, 8, null);
                    this.f107453l = 39;
                    if (queryResultM42652a27.mo42628d(this) == objF) {
                        return objF;
                    }
                }
                j3 = this.f107454m;
                long j1111112 = this.f107455n;
                if (j3 <= 18) {
                    break;
                }
                j4 = this.f107454m;
                long j1111113 = this.f107455n;
                if (j4 <= 20) {
                    queryResultM42652a29 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "INSERT INTO reading_time_v2 (book,  translation, seconds, clicks, sent, day) SELECT book, translation, seconds, clicks, sent, day || \"!\" FROM reading_time_v2 GROUP BY book, translation, day HAVING COUNT(*) > 1", 0, null, 8, null);
                    this.f107453l = 42;
                    if (queryResultM42652a29.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a30 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "DELETE FROM reading_time_v2 WHERE book || translation || day IN (SELECT book || translation || day  FROM reading_time_v2 GROUP BY  book, translation, day HAVING  COUNT(*) > 1)", 0, null, 8, null);
                    this.f107453l = 43;
                    if (queryResultM42652a30.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a31 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "UPDATE reading_time_v2 SET day = SUBSTR(day, 0, 11) WHERE day LIKE \"%!\"", 0, null, 8, null);
                    this.f107453l = 44;
                    if (queryResultM42652a31.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a32 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE INDEX IF NOT EXISTS `reading_time_book_index_v2` ON `reading_time_v2` (`book`)", 0, null, 8, null);
                    this.f107453l = 45;
                    if (queryResultM42652a32.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a33 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE INDEX IF NOT EXISTS `reading_time_day_index` ON `reading_time_v2` (`day`)", 0, null, 8, null);
                    this.f107453l = 46;
                    if (queryResultM42652a33.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a34 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE INDEX IF NOT EXISTS `reading_time_day_sent_index` ON `reading_time_v2` (`day`, `sent`)", 0, null, 8, null);
                    this.f107453l = 47;
                    if (queryResultM42652a34.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a35 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE UNIQUE INDEX IF NOT EXISTS `reading_time_unique_index_v2` ON `reading_time_v2` (`book`, `day`, `translation`)", 0, null, 8, null);
                    this.f107453l = 48;
                    if (queryResultM42652a35.mo42628d(this) == objF) {
                        return objF;
                    }
                }
                return Unit.f175455a;
            case 26:
                ResultKt.m150695b(obj);
                queryResultM42652a19 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE INDEX IF NOT EXISTS `reading_time_date_sent_index` ON `reading_time` (`date`, `sent`)", 0, null, 8, null);
                this.f107453l = 27;
                if (queryResultM42652a19.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a20 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE INDEX IF NOT EXISTS `reading_time_id_index` ON `reading_time` (`_id`)", 0, null, 8, null);
                this.f107453l = 28;
                if (queryResultM42652a20.mo42628d(this) == objF) {
                    return objF;
                }
                if (this.f107454m > 10) {
                    break;
                }
                if (this.f107454m > 11) {
                    break;
                }
                if (this.f107454m <= 12) {
                    queryResultM42652a23 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE TABLE IF NOT EXISTS `notification` (`title` TEXT, `description` TEXT NOT NULL, `image` TEXT,`link` TEXT, `_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL)", 0, null, 8, null);
                    this.f107453l = 33;
                    if (queryResultM42652a23.mo42628d(this) == objF) {
                        return objF;
                    }
                }
                if (this.f107454m > 13) {
                    break;
                }
                if (this.f107454m <= 14) {
                    queryResultM42652a25 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "ALTER TABLE `notification` ADD COLUMN `receive_date` TEXT NOT NULL DEFAULT '2024-01-01'", 0, null, 8, null);
                    this.f107453l = 36;
                    if (queryResultM42652a25.mo42628d(this) == objF) {
                        return objF;
                    }
                }
                if (this.f107454m > 15) {
                    break;
                }
                if (this.f107454m <= 16) {
                    queryResultM42652a27 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "DELETE FROM dividing", 0, null, 8, null);
                    this.f107453l = 39;
                    if (queryResultM42652a27.mo42628d(this) == objF) {
                        return objF;
                    }
                }
                j3 = this.f107454m;
                long j1111114 = this.f107455n;
                if (j3 <= 18) {
                    break;
                }
                j4 = this.f107454m;
                long j1111115 = this.f107455n;
                if (j4 <= 20) {
                    queryResultM42652a29 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "INSERT INTO reading_time_v2 (book,  translation, seconds, clicks, sent, day) SELECT book, translation, seconds, clicks, sent, day || \"!\" FROM reading_time_v2 GROUP BY book, translation, day HAVING COUNT(*) > 1", 0, null, 8, null);
                    this.f107453l = 42;
                    if (queryResultM42652a29.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a30 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "DELETE FROM reading_time_v2 WHERE book || translation || day IN (SELECT book || translation || day  FROM reading_time_v2 GROUP BY  book, translation, day HAVING  COUNT(*) > 1)", 0, null, 8, null);
                    this.f107453l = 43;
                    if (queryResultM42652a30.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a31 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "UPDATE reading_time_v2 SET day = SUBSTR(day, 0, 11) WHERE day LIKE \"%!\"", 0, null, 8, null);
                    this.f107453l = 44;
                    if (queryResultM42652a31.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a32 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE INDEX IF NOT EXISTS `reading_time_book_index_v2` ON `reading_time_v2` (`book`)", 0, null, 8, null);
                    this.f107453l = 45;
                    if (queryResultM42652a32.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a33 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE INDEX IF NOT EXISTS `reading_time_day_index` ON `reading_time_v2` (`day`)", 0, null, 8, null);
                    this.f107453l = 46;
                    if (queryResultM42652a33.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a34 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE INDEX IF NOT EXISTS `reading_time_day_sent_index` ON `reading_time_v2` (`day`, `sent`)", 0, null, 8, null);
                    this.f107453l = 47;
                    if (queryResultM42652a34.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a35 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE UNIQUE INDEX IF NOT EXISTS `reading_time_unique_index_v2` ON `reading_time_v2` (`book`, `day`, `translation`)", 0, null, 8, null);
                    this.f107453l = 48;
                    if (queryResultM42652a35.mo42628d(this) == objF) {
                        return objF;
                    }
                }
                return Unit.f175455a;
            case 27:
                ResultKt.m150695b(obj);
                queryResultM42652a20 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE INDEX IF NOT EXISTS `reading_time_id_index` ON `reading_time` (`_id`)", 0, null, 8, null);
                this.f107453l = 28;
                if (queryResultM42652a20.mo42628d(this) == objF) {
                    return objF;
                }
                if (this.f107454m > 10) {
                    break;
                }
                if (this.f107454m > 11) {
                    break;
                }
                if (this.f107454m <= 12) {
                    queryResultM42652a23 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE TABLE IF NOT EXISTS `notification` (`title` TEXT, `description` TEXT NOT NULL, `image` TEXT,`link` TEXT, `_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL)", 0, null, 8, null);
                    this.f107453l = 33;
                    if (queryResultM42652a23.mo42628d(this) == objF) {
                        return objF;
                    }
                }
                if (this.f107454m > 13) {
                    break;
                }
                if (this.f107454m <= 14) {
                    queryResultM42652a25 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "ALTER TABLE `notification` ADD COLUMN `receive_date` TEXT NOT NULL DEFAULT '2024-01-01'", 0, null, 8, null);
                    this.f107453l = 36;
                    if (queryResultM42652a25.mo42628d(this) == objF) {
                        return objF;
                    }
                }
                if (this.f107454m > 15) {
                    break;
                }
                if (this.f107454m <= 16) {
                    queryResultM42652a27 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "DELETE FROM dividing", 0, null, 8, null);
                    this.f107453l = 39;
                    if (queryResultM42652a27.mo42628d(this) == objF) {
                        return objF;
                    }
                }
                j3 = this.f107454m;
                long j1111116 = this.f107455n;
                if (j3 <= 18) {
                    break;
                }
                j4 = this.f107454m;
                long j1111117 = this.f107455n;
                if (j4 <= 20) {
                    queryResultM42652a29 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "INSERT INTO reading_time_v2 (book,  translation, seconds, clicks, sent, day) SELECT book, translation, seconds, clicks, sent, day || \"!\" FROM reading_time_v2 GROUP BY book, translation, day HAVING COUNT(*) > 1", 0, null, 8, null);
                    this.f107453l = 42;
                    if (queryResultM42652a29.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a30 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "DELETE FROM reading_time_v2 WHERE book || translation || day IN (SELECT book || translation || day  FROM reading_time_v2 GROUP BY  book, translation, day HAVING  COUNT(*) > 1)", 0, null, 8, null);
                    this.f107453l = 43;
                    if (queryResultM42652a30.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a31 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "UPDATE reading_time_v2 SET day = SUBSTR(day, 0, 11) WHERE day LIKE \"%!\"", 0, null, 8, null);
                    this.f107453l = 44;
                    if (queryResultM42652a31.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a32 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE INDEX IF NOT EXISTS `reading_time_book_index_v2` ON `reading_time_v2` (`book`)", 0, null, 8, null);
                    this.f107453l = 45;
                    if (queryResultM42652a32.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a33 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE INDEX IF NOT EXISTS `reading_time_day_index` ON `reading_time_v2` (`day`)", 0, null, 8, null);
                    this.f107453l = 46;
                    if (queryResultM42652a33.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a34 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE INDEX IF NOT EXISTS `reading_time_day_sent_index` ON `reading_time_v2` (`day`, `sent`)", 0, null, 8, null);
                    this.f107453l = 47;
                    if (queryResultM42652a34.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a35 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE UNIQUE INDEX IF NOT EXISTS `reading_time_unique_index_v2` ON `reading_time_v2` (`book`, `day`, `translation`)", 0, null, 8, null);
                    this.f107453l = 48;
                    if (queryResultM42652a35.mo42628d(this) == objF) {
                        return objF;
                    }
                }
                return Unit.f175455a;
            case Service.MONITORING_FIELD_NUMBER /* 28 */:
                ResultKt.m150695b(obj);
                if (this.f107454m > 10) {
                    break;
                }
                if (this.f107454m > 11) {
                    break;
                }
                if (this.f107454m <= 12) {
                    queryResultM42652a23 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE TABLE IF NOT EXISTS `notification` (`title` TEXT, `description` TEXT NOT NULL, `image` TEXT,`link` TEXT, `_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL)", 0, null, 8, null);
                    this.f107453l = 33;
                    if (queryResultM42652a23.mo42628d(this) == objF) {
                        return objF;
                    }
                }
                if (this.f107454m > 13) {
                    break;
                }
                if (this.f107454m <= 14) {
                    queryResultM42652a25 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "ALTER TABLE `notification` ADD COLUMN `receive_date` TEXT NOT NULL DEFAULT '2024-01-01'", 0, null, 8, null);
                    this.f107453l = 36;
                    if (queryResultM42652a25.mo42628d(this) == objF) {
                        return objF;
                    }
                }
                if (this.f107454m > 15) {
                    break;
                }
                if (this.f107454m <= 16) {
                    queryResultM42652a27 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "DELETE FROM dividing", 0, null, 8, null);
                    this.f107453l = 39;
                    if (queryResultM42652a27.mo42628d(this) == objF) {
                        return objF;
                    }
                }
                j3 = this.f107454m;
                long j1111118 = this.f107455n;
                if (j3 <= 18) {
                    break;
                }
                j4 = this.f107454m;
                long j1111119 = this.f107455n;
                if (j4 <= 20) {
                    queryResultM42652a29 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "INSERT INTO reading_time_v2 (book,  translation, seconds, clicks, sent, day) SELECT book, translation, seconds, clicks, sent, day || \"!\" FROM reading_time_v2 GROUP BY book, translation, day HAVING COUNT(*) > 1", 0, null, 8, null);
                    this.f107453l = 42;
                    if (queryResultM42652a29.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a30 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "DELETE FROM reading_time_v2 WHERE book || translation || day IN (SELECT book || translation || day  FROM reading_time_v2 GROUP BY  book, translation, day HAVING  COUNT(*) > 1)", 0, null, 8, null);
                    this.f107453l = 43;
                    if (queryResultM42652a30.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a31 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "UPDATE reading_time_v2 SET day = SUBSTR(day, 0, 11) WHERE day LIKE \"%!\"", 0, null, 8, null);
                    this.f107453l = 44;
                    if (queryResultM42652a31.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a32 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE INDEX IF NOT EXISTS `reading_time_book_index_v2` ON `reading_time_v2` (`book`)", 0, null, 8, null);
                    this.f107453l = 45;
                    if (queryResultM42652a32.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a33 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE INDEX IF NOT EXISTS `reading_time_day_index` ON `reading_time_v2` (`day`)", 0, null, 8, null);
                    this.f107453l = 46;
                    if (queryResultM42652a33.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a34 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE INDEX IF NOT EXISTS `reading_time_day_sent_index` ON `reading_time_v2` (`day`, `sent`)", 0, null, 8, null);
                    this.f107453l = 47;
                    if (queryResultM42652a34.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a35 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE UNIQUE INDEX IF NOT EXISTS `reading_time_unique_index_v2` ON `reading_time_v2` (`book`, `day`, `translation`)", 0, null, 8, null);
                    this.f107453l = 48;
                    if (queryResultM42652a35.mo42628d(this) == objF) {
                        return objF;
                    }
                }
                return Unit.f175455a;
            case 29:
                ResultKt.m150695b(obj);
                queryResultM42652a21 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "DROP INDEX `reading_time_id_index`", 0, null, 8, null);
                this.f107453l = 30;
                if (queryResultM42652a21.mo42628d(this) == objF) {
                    return objF;
                }
                if (this.f107454m > 11) {
                    break;
                }
                if (this.f107454m <= 12) {
                    queryResultM42652a23 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE TABLE IF NOT EXISTS `notification` (`title` TEXT, `description` TEXT NOT NULL, `image` TEXT,`link` TEXT, `_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL)", 0, null, 8, null);
                    this.f107453l = 33;
                    if (queryResultM42652a23.mo42628d(this) == objF) {
                        return objF;
                    }
                }
                if (this.f107454m > 13) {
                    break;
                }
                if (this.f107454m <= 14) {
                    queryResultM42652a25 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "ALTER TABLE `notification` ADD COLUMN `receive_date` TEXT NOT NULL DEFAULT '2024-01-01'", 0, null, 8, null);
                    this.f107453l = 36;
                    if (queryResultM42652a25.mo42628d(this) == objF) {
                        return objF;
                    }
                }
                if (this.f107454m > 15) {
                    break;
                }
                if (this.f107454m <= 16) {
                    queryResultM42652a27 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "DELETE FROM dividing", 0, null, 8, null);
                    this.f107453l = 39;
                    if (queryResultM42652a27.mo42628d(this) == objF) {
                        return objF;
                    }
                }
                j3 = this.f107454m;
                long j11111110 = this.f107455n;
                if (j3 <= 18) {
                    break;
                }
                j4 = this.f107454m;
                long j11111111 = this.f107455n;
                if (j4 <= 20) {
                    queryResultM42652a29 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "INSERT INTO reading_time_v2 (book,  translation, seconds, clicks, sent, day) SELECT book, translation, seconds, clicks, sent, day || \"!\" FROM reading_time_v2 GROUP BY book, translation, day HAVING COUNT(*) > 1", 0, null, 8, null);
                    this.f107453l = 42;
                    if (queryResultM42652a29.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a30 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "DELETE FROM reading_time_v2 WHERE book || translation || day IN (SELECT book || translation || day  FROM reading_time_v2 GROUP BY  book, translation, day HAVING  COUNT(*) > 1)", 0, null, 8, null);
                    this.f107453l = 43;
                    if (queryResultM42652a30.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a31 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "UPDATE reading_time_v2 SET day = SUBSTR(day, 0, 11) WHERE day LIKE \"%!\"", 0, null, 8, null);
                    this.f107453l = 44;
                    if (queryResultM42652a31.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a32 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE INDEX IF NOT EXISTS `reading_time_book_index_v2` ON `reading_time_v2` (`book`)", 0, null, 8, null);
                    this.f107453l = 45;
                    if (queryResultM42652a32.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a33 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE INDEX IF NOT EXISTS `reading_time_day_index` ON `reading_time_v2` (`day`)", 0, null, 8, null);
                    this.f107453l = 46;
                    if (queryResultM42652a33.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a34 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE INDEX IF NOT EXISTS `reading_time_day_sent_index` ON `reading_time_v2` (`day`, `sent`)", 0, null, 8, null);
                    this.f107453l = 47;
                    if (queryResultM42652a34.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a35 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE UNIQUE INDEX IF NOT EXISTS `reading_time_unique_index_v2` ON `reading_time_v2` (`book`, `day`, `translation`)", 0, null, 8, null);
                    this.f107453l = 48;
                    if (queryResultM42652a35.mo42628d(this) == objF) {
                        return objF;
                    }
                }
                return Unit.f175455a;
            case 30:
                ResultKt.m150695b(obj);
                if (this.f107454m > 11) {
                    break;
                }
                if (this.f107454m <= 12) {
                    queryResultM42652a23 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE TABLE IF NOT EXISTS `notification` (`title` TEXT, `description` TEXT NOT NULL, `image` TEXT,`link` TEXT, `_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL)", 0, null, 8, null);
                    this.f107453l = 33;
                    if (queryResultM42652a23.mo42628d(this) == objF) {
                        return objF;
                    }
                }
                if (this.f107454m > 13) {
                    break;
                }
                if (this.f107454m <= 14) {
                    queryResultM42652a25 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "ALTER TABLE `notification` ADD COLUMN `receive_date` TEXT NOT NULL DEFAULT '2024-01-01'", 0, null, 8, null);
                    this.f107453l = 36;
                    if (queryResultM42652a25.mo42628d(this) == objF) {
                        return objF;
                    }
                }
                if (this.f107454m > 15) {
                    break;
                }
                if (this.f107454m <= 16) {
                    queryResultM42652a27 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "DELETE FROM dividing", 0, null, 8, null);
                    this.f107453l = 39;
                    if (queryResultM42652a27.mo42628d(this) == objF) {
                        return objF;
                    }
                }
                j3 = this.f107454m;
                long j11111112 = this.f107455n;
                if (j3 <= 18) {
                    break;
                }
                j4 = this.f107454m;
                long j11111113 = this.f107455n;
                if (j4 <= 20) {
                    queryResultM42652a29 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "INSERT INTO reading_time_v2 (book,  translation, seconds, clicks, sent, day) SELECT book, translation, seconds, clicks, sent, day || \"!\" FROM reading_time_v2 GROUP BY book, translation, day HAVING COUNT(*) > 1", 0, null, 8, null);
                    this.f107453l = 42;
                    if (queryResultM42652a29.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a30 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "DELETE FROM reading_time_v2 WHERE book || translation || day IN (SELECT book || translation || day  FROM reading_time_v2 GROUP BY  book, translation, day HAVING  COUNT(*) > 1)", 0, null, 8, null);
                    this.f107453l = 43;
                    if (queryResultM42652a30.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a31 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "UPDATE reading_time_v2 SET day = SUBSTR(day, 0, 11) WHERE day LIKE \"%!\"", 0, null, 8, null);
                    this.f107453l = 44;
                    if (queryResultM42652a31.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a32 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE INDEX IF NOT EXISTS `reading_time_book_index_v2` ON `reading_time_v2` (`book`)", 0, null, 8, null);
                    this.f107453l = 45;
                    if (queryResultM42652a32.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a33 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE INDEX IF NOT EXISTS `reading_time_day_index` ON `reading_time_v2` (`day`)", 0, null, 8, null);
                    this.f107453l = 46;
                    if (queryResultM42652a33.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a34 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE INDEX IF NOT EXISTS `reading_time_day_sent_index` ON `reading_time_v2` (`day`, `sent`)", 0, null, 8, null);
                    this.f107453l = 47;
                    if (queryResultM42652a34.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a35 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE UNIQUE INDEX IF NOT EXISTS `reading_time_unique_index_v2` ON `reading_time_v2` (`book`, `day`, `translation`)", 0, null, 8, null);
                    this.f107453l = 48;
                    if (queryResultM42652a35.mo42628d(this) == objF) {
                        return objF;
                    }
                }
                return Unit.f175455a;
            case DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER /* 31 */:
                ResultKt.m150695b(obj);
                queryResultM42652a22 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE UNIQUE INDEX IF NOT EXISTS `known_word_index` ON `known_word` (`word`, `language`)", 0, null, 8, null);
                this.f107453l = 32;
                if (queryResultM42652a22.mo42628d(this) == objF) {
                    return objF;
                }
                if (this.f107454m <= 12) {
                    queryResultM42652a23 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE TABLE IF NOT EXISTS `notification` (`title` TEXT, `description` TEXT NOT NULL, `image` TEXT,`link` TEXT, `_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL)", 0, null, 8, null);
                    this.f107453l = 33;
                    if (queryResultM42652a23.mo42628d(this) == objF) {
                        return objF;
                    }
                }
                if (this.f107454m > 13) {
                    break;
                }
                if (this.f107454m <= 14) {
                    queryResultM42652a25 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "ALTER TABLE `notification` ADD COLUMN `receive_date` TEXT NOT NULL DEFAULT '2024-01-01'", 0, null, 8, null);
                    this.f107453l = 36;
                    if (queryResultM42652a25.mo42628d(this) == objF) {
                        return objF;
                    }
                }
                if (this.f107454m > 15) {
                    break;
                }
                if (this.f107454m <= 16) {
                    queryResultM42652a27 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "DELETE FROM dividing", 0, null, 8, null);
                    this.f107453l = 39;
                    if (queryResultM42652a27.mo42628d(this) == objF) {
                        return objF;
                    }
                }
                j3 = this.f107454m;
                long j11111114 = this.f107455n;
                if (j3 <= 18) {
                    break;
                }
                j4 = this.f107454m;
                long j11111115 = this.f107455n;
                if (j4 <= 20) {
                    queryResultM42652a29 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "INSERT INTO reading_time_v2 (book,  translation, seconds, clicks, sent, day) SELECT book, translation, seconds, clicks, sent, day || \"!\" FROM reading_time_v2 GROUP BY book, translation, day HAVING COUNT(*) > 1", 0, null, 8, null);
                    this.f107453l = 42;
                    if (queryResultM42652a29.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a30 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "DELETE FROM reading_time_v2 WHERE book || translation || day IN (SELECT book || translation || day  FROM reading_time_v2 GROUP BY  book, translation, day HAVING  COUNT(*) > 1)", 0, null, 8, null);
                    this.f107453l = 43;
                    if (queryResultM42652a30.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a31 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "UPDATE reading_time_v2 SET day = SUBSTR(day, 0, 11) WHERE day LIKE \"%!\"", 0, null, 8, null);
                    this.f107453l = 44;
                    if (queryResultM42652a31.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a32 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE INDEX IF NOT EXISTS `reading_time_book_index_v2` ON `reading_time_v2` (`book`)", 0, null, 8, null);
                    this.f107453l = 45;
                    if (queryResultM42652a32.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a33 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE INDEX IF NOT EXISTS `reading_time_day_index` ON `reading_time_v2` (`day`)", 0, null, 8, null);
                    this.f107453l = 46;
                    if (queryResultM42652a33.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a34 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE INDEX IF NOT EXISTS `reading_time_day_sent_index` ON `reading_time_v2` (`day`, `sent`)", 0, null, 8, null);
                    this.f107453l = 47;
                    if (queryResultM42652a34.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a35 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE UNIQUE INDEX IF NOT EXISTS `reading_time_unique_index_v2` ON `reading_time_v2` (`book`, `day`, `translation`)", 0, null, 8, null);
                    this.f107453l = 48;
                    if (queryResultM42652a35.mo42628d(this) == objF) {
                        return objF;
                    }
                }
                return Unit.f175455a;
            case 32:
                ResultKt.m150695b(obj);
                if (this.f107454m <= 12) {
                    queryResultM42652a23 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE TABLE IF NOT EXISTS `notification` (`title` TEXT, `description` TEXT NOT NULL, `image` TEXT,`link` TEXT, `_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL)", 0, null, 8, null);
                    this.f107453l = 33;
                    if (queryResultM42652a23.mo42628d(this) == objF) {
                        return objF;
                    }
                }
                if (this.f107454m > 13) {
                    break;
                }
                if (this.f107454m <= 14) {
                    queryResultM42652a25 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "ALTER TABLE `notification` ADD COLUMN `receive_date` TEXT NOT NULL DEFAULT '2024-01-01'", 0, null, 8, null);
                    this.f107453l = 36;
                    if (queryResultM42652a25.mo42628d(this) == objF) {
                        return objF;
                    }
                }
                if (this.f107454m > 15) {
                    break;
                }
                if (this.f107454m <= 16) {
                    queryResultM42652a27 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "DELETE FROM dividing", 0, null, 8, null);
                    this.f107453l = 39;
                    if (queryResultM42652a27.mo42628d(this) == objF) {
                        return objF;
                    }
                }
                j3 = this.f107454m;
                long j11111116 = this.f107455n;
                if (j3 <= 18) {
                    break;
                }
                j4 = this.f107454m;
                long j11111117 = this.f107455n;
                if (j4 <= 20) {
                    queryResultM42652a29 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "INSERT INTO reading_time_v2 (book,  translation, seconds, clicks, sent, day) SELECT book, translation, seconds, clicks, sent, day || \"!\" FROM reading_time_v2 GROUP BY book, translation, day HAVING COUNT(*) > 1", 0, null, 8, null);
                    this.f107453l = 42;
                    if (queryResultM42652a29.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a30 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "DELETE FROM reading_time_v2 WHERE book || translation || day IN (SELECT book || translation || day  FROM reading_time_v2 GROUP BY  book, translation, day HAVING  COUNT(*) > 1)", 0, null, 8, null);
                    this.f107453l = 43;
                    if (queryResultM42652a30.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a31 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "UPDATE reading_time_v2 SET day = SUBSTR(day, 0, 11) WHERE day LIKE \"%!\"", 0, null, 8, null);
                    this.f107453l = 44;
                    if (queryResultM42652a31.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a32 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE INDEX IF NOT EXISTS `reading_time_book_index_v2` ON `reading_time_v2` (`book`)", 0, null, 8, null);
                    this.f107453l = 45;
                    if (queryResultM42652a32.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a33 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE INDEX IF NOT EXISTS `reading_time_day_index` ON `reading_time_v2` (`day`)", 0, null, 8, null);
                    this.f107453l = 46;
                    if (queryResultM42652a33.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a34 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE INDEX IF NOT EXISTS `reading_time_day_sent_index` ON `reading_time_v2` (`day`, `sent`)", 0, null, 8, null);
                    this.f107453l = 47;
                    if (queryResultM42652a34.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a35 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE UNIQUE INDEX IF NOT EXISTS `reading_time_unique_index_v2` ON `reading_time_v2` (`book`, `day`, `translation`)", 0, null, 8, null);
                    this.f107453l = 48;
                    if (queryResultM42652a35.mo42628d(this) == objF) {
                        return objF;
                    }
                }
                return Unit.f175455a;
            case 33:
                ResultKt.m150695b(obj);
                if (this.f107454m > 13) {
                    break;
                }
                if (this.f107454m <= 14) {
                    queryResultM42652a25 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "ALTER TABLE `notification` ADD COLUMN `receive_date` TEXT NOT NULL DEFAULT '2024-01-01'", 0, null, 8, null);
                    this.f107453l = 36;
                    if (queryResultM42652a25.mo42628d(this) == objF) {
                        return objF;
                    }
                }
                if (this.f107454m > 15) {
                    break;
                }
                if (this.f107454m <= 16) {
                    queryResultM42652a27 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "DELETE FROM dividing", 0, null, 8, null);
                    this.f107453l = 39;
                    if (queryResultM42652a27.mo42628d(this) == objF) {
                        return objF;
                    }
                }
                j3 = this.f107454m;
                long j11111118 = this.f107455n;
                if (j3 <= 18) {
                    break;
                }
                j4 = this.f107454m;
                long j11111119 = this.f107455n;
                if (j4 <= 20) {
                    queryResultM42652a29 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "INSERT INTO reading_time_v2 (book,  translation, seconds, clicks, sent, day) SELECT book, translation, seconds, clicks, sent, day || \"!\" FROM reading_time_v2 GROUP BY book, translation, day HAVING COUNT(*) > 1", 0, null, 8, null);
                    this.f107453l = 42;
                    if (queryResultM42652a29.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a30 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "DELETE FROM reading_time_v2 WHERE book || translation || day IN (SELECT book || translation || day  FROM reading_time_v2 GROUP BY  book, translation, day HAVING  COUNT(*) > 1)", 0, null, 8, null);
                    this.f107453l = 43;
                    if (queryResultM42652a30.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a31 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "UPDATE reading_time_v2 SET day = SUBSTR(day, 0, 11) WHERE day LIKE \"%!\"", 0, null, 8, null);
                    this.f107453l = 44;
                    if (queryResultM42652a31.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a32 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE INDEX IF NOT EXISTS `reading_time_book_index_v2` ON `reading_time_v2` (`book`)", 0, null, 8, null);
                    this.f107453l = 45;
                    if (queryResultM42652a32.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a33 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE INDEX IF NOT EXISTS `reading_time_day_index` ON `reading_time_v2` (`day`)", 0, null, 8, null);
                    this.f107453l = 46;
                    if (queryResultM42652a33.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a34 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE INDEX IF NOT EXISTS `reading_time_day_sent_index` ON `reading_time_v2` (`day`, `sent`)", 0, null, 8, null);
                    this.f107453l = 47;
                    if (queryResultM42652a34.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a35 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE UNIQUE INDEX IF NOT EXISTS `reading_time_unique_index_v2` ON `reading_time_v2` (`book`, `day`, `translation`)", 0, null, 8, null);
                    this.f107453l = 48;
                    if (queryResultM42652a35.mo42628d(this) == objF) {
                        return objF;
                    }
                }
                return Unit.f175455a;
            case DescriptorProtos.MethodOptions.IDEMPOTENCY_LEVEL_FIELD_NUMBER /* 34 */:
                ResultKt.m150695b(obj);
                queryResultM42652a24 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE UNIQUE INDEX IF NOT EXISTS `text_translation_index` ON `text_translation` (`hash`, `direction`, `translator`)", 0, null, 8, null);
                this.f107453l = 35;
                if (queryResultM42652a24.mo42628d(this) == objF) {
                    return objF;
                }
                if (this.f107454m <= 14) {
                    queryResultM42652a25 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "ALTER TABLE `notification` ADD COLUMN `receive_date` TEXT NOT NULL DEFAULT '2024-01-01'", 0, null, 8, null);
                    this.f107453l = 36;
                    if (queryResultM42652a25.mo42628d(this) == objF) {
                        return objF;
                    }
                }
                if (this.f107454m > 15) {
                    break;
                }
                if (this.f107454m <= 16) {
                    queryResultM42652a27 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "DELETE FROM dividing", 0, null, 8, null);
                    this.f107453l = 39;
                    if (queryResultM42652a27.mo42628d(this) == objF) {
                        return objF;
                    }
                }
                j3 = this.f107454m;
                long j111111110 = this.f107455n;
                if (j3 <= 18) {
                    break;
                }
                j4 = this.f107454m;
                long j111111111 = this.f107455n;
                if (j4 <= 20) {
                    queryResultM42652a29 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "INSERT INTO reading_time_v2 (book,  translation, seconds, clicks, sent, day) SELECT book, translation, seconds, clicks, sent, day || \"!\" FROM reading_time_v2 GROUP BY book, translation, day HAVING COUNT(*) > 1", 0, null, 8, null);
                    this.f107453l = 42;
                    if (queryResultM42652a29.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a30 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "DELETE FROM reading_time_v2 WHERE book || translation || day IN (SELECT book || translation || day  FROM reading_time_v2 GROUP BY  book, translation, day HAVING  COUNT(*) > 1)", 0, null, 8, null);
                    this.f107453l = 43;
                    if (queryResultM42652a30.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a31 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "UPDATE reading_time_v2 SET day = SUBSTR(day, 0, 11) WHERE day LIKE \"%!\"", 0, null, 8, null);
                    this.f107453l = 44;
                    if (queryResultM42652a31.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a32 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE INDEX IF NOT EXISTS `reading_time_book_index_v2` ON `reading_time_v2` (`book`)", 0, null, 8, null);
                    this.f107453l = 45;
                    if (queryResultM42652a32.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a33 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE INDEX IF NOT EXISTS `reading_time_day_index` ON `reading_time_v2` (`day`)", 0, null, 8, null);
                    this.f107453l = 46;
                    if (queryResultM42652a33.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a34 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE INDEX IF NOT EXISTS `reading_time_day_sent_index` ON `reading_time_v2` (`day`, `sent`)", 0, null, 8, null);
                    this.f107453l = 47;
                    if (queryResultM42652a34.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a35 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE UNIQUE INDEX IF NOT EXISTS `reading_time_unique_index_v2` ON `reading_time_v2` (`book`, `day`, `translation`)", 0, null, 8, null);
                    this.f107453l = 48;
                    if (queryResultM42652a35.mo42628d(this) == objF) {
                        return objF;
                    }
                }
                return Unit.f175455a;
            case C24020c9.f164483J /* 35 */:
                ResultKt.m150695b(obj);
                if (this.f107454m <= 14) {
                    queryResultM42652a25 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "ALTER TABLE `notification` ADD COLUMN `receive_date` TEXT NOT NULL DEFAULT '2024-01-01'", 0, null, 8, null);
                    this.f107453l = 36;
                    if (queryResultM42652a25.mo42628d(this) == objF) {
                        return objF;
                    }
                }
                if (this.f107454m > 15) {
                    break;
                }
                if (this.f107454m <= 16) {
                    queryResultM42652a27 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "DELETE FROM dividing", 0, null, 8, null);
                    this.f107453l = 39;
                    if (queryResultM42652a27.mo42628d(this) == objF) {
                        return objF;
                    }
                }
                j3 = this.f107454m;
                long j111111112 = this.f107455n;
                if (j3 <= 18) {
                    break;
                }
                j4 = this.f107454m;
                long j111111113 = this.f107455n;
                if (j4 <= 20) {
                    queryResultM42652a29 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "INSERT INTO reading_time_v2 (book,  translation, seconds, clicks, sent, day) SELECT book, translation, seconds, clicks, sent, day || \"!\" FROM reading_time_v2 GROUP BY book, translation, day HAVING COUNT(*) > 1", 0, null, 8, null);
                    this.f107453l = 42;
                    if (queryResultM42652a29.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a30 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "DELETE FROM reading_time_v2 WHERE book || translation || day IN (SELECT book || translation || day  FROM reading_time_v2 GROUP BY  book, translation, day HAVING  COUNT(*) > 1)", 0, null, 8, null);
                    this.f107453l = 43;
                    if (queryResultM42652a30.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a31 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "UPDATE reading_time_v2 SET day = SUBSTR(day, 0, 11) WHERE day LIKE \"%!\"", 0, null, 8, null);
                    this.f107453l = 44;
                    if (queryResultM42652a31.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a32 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE INDEX IF NOT EXISTS `reading_time_book_index_v2` ON `reading_time_v2` (`book`)", 0, null, 8, null);
                    this.f107453l = 45;
                    if (queryResultM42652a32.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a33 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE INDEX IF NOT EXISTS `reading_time_day_index` ON `reading_time_v2` (`day`)", 0, null, 8, null);
                    this.f107453l = 46;
                    if (queryResultM42652a33.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a34 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE INDEX IF NOT EXISTS `reading_time_day_sent_index` ON `reading_time_v2` (`day`, `sent`)", 0, null, 8, null);
                    this.f107453l = 47;
                    if (queryResultM42652a34.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a35 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE UNIQUE INDEX IF NOT EXISTS `reading_time_unique_index_v2` ON `reading_time_v2` (`book`, `day`, `translation`)", 0, null, 8, null);
                    this.f107453l = 48;
                    if (queryResultM42652a35.mo42628d(this) == objF) {
                        return objF;
                    }
                }
                return Unit.f175455a;
            case 36:
                ResultKt.m150695b(obj);
                if (this.f107454m > 15) {
                    break;
                }
                if (this.f107454m <= 16) {
                    queryResultM42652a27 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "DELETE FROM dividing", 0, null, 8, null);
                    this.f107453l = 39;
                    if (queryResultM42652a27.mo42628d(this) == objF) {
                        return objF;
                    }
                }
                j3 = this.f107454m;
                long j111111114 = this.f107455n;
                if (j3 <= 18) {
                    break;
                }
                j4 = this.f107454m;
                long j111111115 = this.f107455n;
                if (j4 <= 20) {
                    queryResultM42652a29 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "INSERT INTO reading_time_v2 (book,  translation, seconds, clicks, sent, day) SELECT book, translation, seconds, clicks, sent, day || \"!\" FROM reading_time_v2 GROUP BY book, translation, day HAVING COUNT(*) > 1", 0, null, 8, null);
                    this.f107453l = 42;
                    if (queryResultM42652a29.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a30 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "DELETE FROM reading_time_v2 WHERE book || translation || day IN (SELECT book || translation || day  FROM reading_time_v2 GROUP BY  book, translation, day HAVING  COUNT(*) > 1)", 0, null, 8, null);
                    this.f107453l = 43;
                    if (queryResultM42652a30.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a31 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "UPDATE reading_time_v2 SET day = SUBSTR(day, 0, 11) WHERE day LIKE \"%!\"", 0, null, 8, null);
                    this.f107453l = 44;
                    if (queryResultM42652a31.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a32 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE INDEX IF NOT EXISTS `reading_time_book_index_v2` ON `reading_time_v2` (`book`)", 0, null, 8, null);
                    this.f107453l = 45;
                    if (queryResultM42652a32.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a33 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE INDEX IF NOT EXISTS `reading_time_day_index` ON `reading_time_v2` (`day`)", 0, null, 8, null);
                    this.f107453l = 46;
                    if (queryResultM42652a33.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a34 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE INDEX IF NOT EXISTS `reading_time_day_sent_index` ON `reading_time_v2` (`day`, `sent`)", 0, null, 8, null);
                    this.f107453l = 47;
                    if (queryResultM42652a34.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a35 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE UNIQUE INDEX IF NOT EXISTS `reading_time_unique_index_v2` ON `reading_time_v2` (`book`, `day`, `translation`)", 0, null, 8, null);
                    this.f107453l = 48;
                    if (queryResultM42652a35.mo42628d(this) == objF) {
                        return objF;
                    }
                }
                return Unit.f175455a;
            case 37:
                ResultKt.m150695b(obj);
                queryResultM42652a26 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE UNIQUE INDEX IF NOT EXISTS `dividing_index` ON `dividing` (`book_id`, `type`, `chapter`)", 0, null, 8, null);
                this.f107453l = 38;
                if (queryResultM42652a26.mo42628d(this) == objF) {
                    return objF;
                }
                if (this.f107454m <= 16) {
                    queryResultM42652a27 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "DELETE FROM dividing", 0, null, 8, null);
                    this.f107453l = 39;
                    if (queryResultM42652a27.mo42628d(this) == objF) {
                        return objF;
                    }
                }
                j3 = this.f107454m;
                long j111111116 = this.f107455n;
                if (j3 <= 18) {
                    break;
                }
                j4 = this.f107454m;
                long j111111117 = this.f107455n;
                if (j4 <= 20) {
                    queryResultM42652a29 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "INSERT INTO reading_time_v2 (book,  translation, seconds, clicks, sent, day) SELECT book, translation, seconds, clicks, sent, day || \"!\" FROM reading_time_v2 GROUP BY book, translation, day HAVING COUNT(*) > 1", 0, null, 8, null);
                    this.f107453l = 42;
                    if (queryResultM42652a29.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a30 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "DELETE FROM reading_time_v2 WHERE book || translation || day IN (SELECT book || translation || day  FROM reading_time_v2 GROUP BY  book, translation, day HAVING  COUNT(*) > 1)", 0, null, 8, null);
                    this.f107453l = 43;
                    if (queryResultM42652a30.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a31 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "UPDATE reading_time_v2 SET day = SUBSTR(day, 0, 11) WHERE day LIKE \"%!\"", 0, null, 8, null);
                    this.f107453l = 44;
                    if (queryResultM42652a31.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a32 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE INDEX IF NOT EXISTS `reading_time_book_index_v2` ON `reading_time_v2` (`book`)", 0, null, 8, null);
                    this.f107453l = 45;
                    if (queryResultM42652a32.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a33 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE INDEX IF NOT EXISTS `reading_time_day_index` ON `reading_time_v2` (`day`)", 0, null, 8, null);
                    this.f107453l = 46;
                    if (queryResultM42652a33.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a34 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE INDEX IF NOT EXISTS `reading_time_day_sent_index` ON `reading_time_v2` (`day`, `sent`)", 0, null, 8, null);
                    this.f107453l = 47;
                    if (queryResultM42652a34.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a35 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE UNIQUE INDEX IF NOT EXISTS `reading_time_unique_index_v2` ON `reading_time_v2` (`book`, `day`, `translation`)", 0, null, 8, null);
                    this.f107453l = 48;
                    if (queryResultM42652a35.mo42628d(this) == objF) {
                        return objF;
                    }
                }
                return Unit.f175455a;
            case C24020c9.f164484K /* 38 */:
                ResultKt.m150695b(obj);
                if (this.f107454m <= 16) {
                    queryResultM42652a27 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "DELETE FROM dividing", 0, null, 8, null);
                    this.f107453l = 39;
                    if (queryResultM42652a27.mo42628d(this) == objF) {
                        return objF;
                    }
                }
                j3 = this.f107454m;
                long j111111118 = this.f107455n;
                if (j3 <= 18) {
                    break;
                }
                j4 = this.f107454m;
                long j111111119 = this.f107455n;
                if (j4 <= 20) {
                    queryResultM42652a29 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "INSERT INTO reading_time_v2 (book,  translation, seconds, clicks, sent, day) SELECT book, translation, seconds, clicks, sent, day || \"!\" FROM reading_time_v2 GROUP BY book, translation, day HAVING COUNT(*) > 1", 0, null, 8, null);
                    this.f107453l = 42;
                    if (queryResultM42652a29.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a30 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "DELETE FROM reading_time_v2 WHERE book || translation || day IN (SELECT book || translation || day  FROM reading_time_v2 GROUP BY  book, translation, day HAVING  COUNT(*) > 1)", 0, null, 8, null);
                    this.f107453l = 43;
                    if (queryResultM42652a30.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a31 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "UPDATE reading_time_v2 SET day = SUBSTR(day, 0, 11) WHERE day LIKE \"%!\"", 0, null, 8, null);
                    this.f107453l = 44;
                    if (queryResultM42652a31.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a32 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE INDEX IF NOT EXISTS `reading_time_book_index_v2` ON `reading_time_v2` (`book`)", 0, null, 8, null);
                    this.f107453l = 45;
                    if (queryResultM42652a32.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a33 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE INDEX IF NOT EXISTS `reading_time_day_index` ON `reading_time_v2` (`day`)", 0, null, 8, null);
                    this.f107453l = 46;
                    if (queryResultM42652a33.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a34 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE INDEX IF NOT EXISTS `reading_time_day_sent_index` ON `reading_time_v2` (`day`, `sent`)", 0, null, 8, null);
                    this.f107453l = 47;
                    if (queryResultM42652a34.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a35 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE UNIQUE INDEX IF NOT EXISTS `reading_time_unique_index_v2` ON `reading_time_v2` (`book`, `day`, `translation`)", 0, null, 8, null);
                    this.f107453l = 48;
                    if (queryResultM42652a35.mo42628d(this) == objF) {
                        return objF;
                    }
                }
                return Unit.f175455a;
            case DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER /* 39 */:
                ResultKt.m150695b(obj);
                j3 = this.f107454m;
                long j1111111110 = this.f107455n;
                if (j3 <= 18) {
                    break;
                }
                j4 = this.f107454m;
                long j1111111111 = this.f107455n;
                if (j4 <= 20) {
                    queryResultM42652a29 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "INSERT INTO reading_time_v2 (book,  translation, seconds, clicks, sent, day) SELECT book, translation, seconds, clicks, sent, day || \"!\" FROM reading_time_v2 GROUP BY book, translation, day HAVING COUNT(*) > 1", 0, null, 8, null);
                    this.f107453l = 42;
                    if (queryResultM42652a29.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a30 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "DELETE FROM reading_time_v2 WHERE book || translation || day IN (SELECT book || translation || day  FROM reading_time_v2 GROUP BY  book, translation, day HAVING  COUNT(*) > 1)", 0, null, 8, null);
                    this.f107453l = 43;
                    if (queryResultM42652a30.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a31 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "UPDATE reading_time_v2 SET day = SUBSTR(day, 0, 11) WHERE day LIKE \"%!\"", 0, null, 8, null);
                    this.f107453l = 44;
                    if (queryResultM42652a31.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a32 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE INDEX IF NOT EXISTS `reading_time_book_index_v2` ON `reading_time_v2` (`book`)", 0, null, 8, null);
                    this.f107453l = 45;
                    if (queryResultM42652a32.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a33 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE INDEX IF NOT EXISTS `reading_time_day_index` ON `reading_time_v2` (`day`)", 0, null, 8, null);
                    this.f107453l = 46;
                    if (queryResultM42652a33.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a34 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE INDEX IF NOT EXISTS `reading_time_day_sent_index` ON `reading_time_v2` (`day`, `sent`)", 0, null, 8, null);
                    this.f107453l = 47;
                    if (queryResultM42652a34.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a35 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE UNIQUE INDEX IF NOT EXISTS `reading_time_unique_index_v2` ON `reading_time_v2` (`book`, `day`, `translation`)", 0, null, 8, null);
                    this.f107453l = 48;
                    if (queryResultM42652a35.mo42628d(this) == objF) {
                        return objF;
                    }
                }
                return Unit.f175455a;
            case 40:
                ResultKt.m150695b(obj);
                queryResultM42652a28 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "INSERT INTO `reading_time_v2` SELECT `book`, `translation`, `seconds`, `clicks`, `sent`, `_id`, `date` FROM `reading_time`", 0, null, 8, null);
                this.f107453l = 41;
                if (queryResultM42652a28.mo42628d(this) == objF) {
                    return objF;
                }
                j4 = this.f107454m;
                long j1111111112 = this.f107455n;
                if (j4 <= 20) {
                    queryResultM42652a29 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "INSERT INTO reading_time_v2 (book,  translation, seconds, clicks, sent, day) SELECT book, translation, seconds, clicks, sent, day || \"!\" FROM reading_time_v2 GROUP BY book, translation, day HAVING COUNT(*) > 1", 0, null, 8, null);
                    this.f107453l = 42;
                    if (queryResultM42652a29.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a30 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "DELETE FROM reading_time_v2 WHERE book || translation || day IN (SELECT book || translation || day  FROM reading_time_v2 GROUP BY  book, translation, day HAVING  COUNT(*) > 1)", 0, null, 8, null);
                    this.f107453l = 43;
                    if (queryResultM42652a30.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a31 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "UPDATE reading_time_v2 SET day = SUBSTR(day, 0, 11) WHERE day LIKE \"%!\"", 0, null, 8, null);
                    this.f107453l = 44;
                    if (queryResultM42652a31.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a32 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE INDEX IF NOT EXISTS `reading_time_book_index_v2` ON `reading_time_v2` (`book`)", 0, null, 8, null);
                    this.f107453l = 45;
                    if (queryResultM42652a32.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a33 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE INDEX IF NOT EXISTS `reading_time_day_index` ON `reading_time_v2` (`day`)", 0, null, 8, null);
                    this.f107453l = 46;
                    if (queryResultM42652a33.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a34 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE INDEX IF NOT EXISTS `reading_time_day_sent_index` ON `reading_time_v2` (`day`, `sent`)", 0, null, 8, null);
                    this.f107453l = 47;
                    if (queryResultM42652a34.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a35 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE UNIQUE INDEX IF NOT EXISTS `reading_time_unique_index_v2` ON `reading_time_v2` (`book`, `day`, `translation`)", 0, null, 8, null);
                    this.f107453l = 48;
                    if (queryResultM42652a35.mo42628d(this) == objF) {
                        return objF;
                    }
                }
                return Unit.f175455a;
            case 41:
                ResultKt.m150695b(obj);
                j4 = this.f107454m;
                long j1111111113 = this.f107455n;
                if (j4 <= 20) {
                    queryResultM42652a29 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "INSERT INTO reading_time_v2 (book,  translation, seconds, clicks, sent, day) SELECT book, translation, seconds, clicks, sent, day || \"!\" FROM reading_time_v2 GROUP BY book, translation, day HAVING COUNT(*) > 1", 0, null, 8, null);
                    this.f107453l = 42;
                    if (queryResultM42652a29.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a30 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "DELETE FROM reading_time_v2 WHERE book || translation || day IN (SELECT book || translation || day  FROM reading_time_v2 GROUP BY  book, translation, day HAVING  COUNT(*) > 1)", 0, null, 8, null);
                    this.f107453l = 43;
                    if (queryResultM42652a30.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a31 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "UPDATE reading_time_v2 SET day = SUBSTR(day, 0, 11) WHERE day LIKE \"%!\"", 0, null, 8, null);
                    this.f107453l = 44;
                    if (queryResultM42652a31.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a32 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE INDEX IF NOT EXISTS `reading_time_book_index_v2` ON `reading_time_v2` (`book`)", 0, null, 8, null);
                    this.f107453l = 45;
                    if (queryResultM42652a32.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a33 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE INDEX IF NOT EXISTS `reading_time_day_index` ON `reading_time_v2` (`day`)", 0, null, 8, null);
                    this.f107453l = 46;
                    if (queryResultM42652a33.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a34 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE INDEX IF NOT EXISTS `reading_time_day_sent_index` ON `reading_time_v2` (`day`, `sent`)", 0, null, 8, null);
                    this.f107453l = 47;
                    if (queryResultM42652a34.mo42628d(this) == objF) {
                        return objF;
                    }
                    queryResultM42652a35 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE UNIQUE INDEX IF NOT EXISTS `reading_time_unique_index_v2` ON `reading_time_v2` (`book`, `day`, `translation`)", 0, null, 8, null);
                    this.f107453l = 48;
                    if (queryResultM42652a35.mo42628d(this) == objF) {
                        return objF;
                    }
                }
                return Unit.f175455a;
            case 42:
                ResultKt.m150695b(obj);
                queryResultM42652a30 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "DELETE FROM reading_time_v2 WHERE book || translation || day IN (SELECT book || translation || day  FROM reading_time_v2 GROUP BY  book, translation, day HAVING  COUNT(*) > 1)", 0, null, 8, null);
                this.f107453l = 43;
                if (queryResultM42652a30.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a31 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "UPDATE reading_time_v2 SET day = SUBSTR(day, 0, 11) WHERE day LIKE \"%!\"", 0, null, 8, null);
                this.f107453l = 44;
                if (queryResultM42652a31.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a32 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE INDEX IF NOT EXISTS `reading_time_book_index_v2` ON `reading_time_v2` (`book`)", 0, null, 8, null);
                this.f107453l = 45;
                if (queryResultM42652a32.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a33 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE INDEX IF NOT EXISTS `reading_time_day_index` ON `reading_time_v2` (`day`)", 0, null, 8, null);
                this.f107453l = 46;
                if (queryResultM42652a33.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a34 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE INDEX IF NOT EXISTS `reading_time_day_sent_index` ON `reading_time_v2` (`day`, `sent`)", 0, null, 8, null);
                this.f107453l = 47;
                if (queryResultM42652a34.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a35 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE UNIQUE INDEX IF NOT EXISTS `reading_time_unique_index_v2` ON `reading_time_v2` (`book`, `day`, `translation`)", 0, null, 8, null);
                this.f107453l = 48;
                if (queryResultM42652a35.mo42628d(this) == objF) {
                    return objF;
                }
                return Unit.f175455a;
            case 43:
                ResultKt.m150695b(obj);
                queryResultM42652a31 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "UPDATE reading_time_v2 SET day = SUBSTR(day, 0, 11) WHERE day LIKE \"%!\"", 0, null, 8, null);
                this.f107453l = 44;
                if (queryResultM42652a31.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a32 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE INDEX IF NOT EXISTS `reading_time_book_index_v2` ON `reading_time_v2` (`book`)", 0, null, 8, null);
                this.f107453l = 45;
                if (queryResultM42652a32.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a33 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE INDEX IF NOT EXISTS `reading_time_day_index` ON `reading_time_v2` (`day`)", 0, null, 8, null);
                this.f107453l = 46;
                if (queryResultM42652a33.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a34 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE INDEX IF NOT EXISTS `reading_time_day_sent_index` ON `reading_time_v2` (`day`, `sent`)", 0, null, 8, null);
                this.f107453l = 47;
                if (queryResultM42652a34.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a35 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE UNIQUE INDEX IF NOT EXISTS `reading_time_unique_index_v2` ON `reading_time_v2` (`book`, `day`, `translation`)", 0, null, 8, null);
                this.f107453l = 48;
                if (queryResultM42652a35.mo42628d(this) == objF) {
                    return objF;
                }
                return Unit.f175455a;
            case 44:
                ResultKt.m150695b(obj);
                queryResultM42652a32 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE INDEX IF NOT EXISTS `reading_time_book_index_v2` ON `reading_time_v2` (`book`)", 0, null, 8, null);
                this.f107453l = 45;
                if (queryResultM42652a32.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a33 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE INDEX IF NOT EXISTS `reading_time_day_index` ON `reading_time_v2` (`day`)", 0, null, 8, null);
                this.f107453l = 46;
                if (queryResultM42652a33.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a34 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE INDEX IF NOT EXISTS `reading_time_day_sent_index` ON `reading_time_v2` (`day`, `sent`)", 0, null, 8, null);
                this.f107453l = 47;
                if (queryResultM42652a34.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a35 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE UNIQUE INDEX IF NOT EXISTS `reading_time_unique_index_v2` ON `reading_time_v2` (`book`, `day`, `translation`)", 0, null, 8, null);
                this.f107453l = 48;
                if (queryResultM42652a35.mo42628d(this) == objF) {
                    return objF;
                }
                return Unit.f175455a;
            case 45:
                ResultKt.m150695b(obj);
                queryResultM42652a33 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE INDEX IF NOT EXISTS `reading_time_day_index` ON `reading_time_v2` (`day`)", 0, null, 8, null);
                this.f107453l = 46;
                if (queryResultM42652a33.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a34 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE INDEX IF NOT EXISTS `reading_time_day_sent_index` ON `reading_time_v2` (`day`, `sent`)", 0, null, 8, null);
                this.f107453l = 47;
                if (queryResultM42652a34.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a35 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE UNIQUE INDEX IF NOT EXISTS `reading_time_unique_index_v2` ON `reading_time_v2` (`book`, `day`, `translation`)", 0, null, 8, null);
                this.f107453l = 48;
                if (queryResultM42652a35.mo42628d(this) == objF) {
                    return objF;
                }
                return Unit.f175455a;
            case 46:
                ResultKt.m150695b(obj);
                queryResultM42652a34 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE INDEX IF NOT EXISTS `reading_time_day_sent_index` ON `reading_time_v2` (`day`, `sent`)", 0, null, 8, null);
                this.f107453l = 47;
                if (queryResultM42652a34.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a35 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE UNIQUE INDEX IF NOT EXISTS `reading_time_unique_index_v2` ON `reading_time_v2` (`book`, `day`, `translation`)", 0, null, 8, null);
                this.f107453l = 48;
                if (queryResultM42652a35.mo42628d(this) == objF) {
                    return objF;
                }
                return Unit.f175455a;
            case 47:
                ResultKt.m150695b(obj);
                queryResultM42652a35 = SqlDriver.DefaultImpls.m42652a(this.f107456o, null, "CREATE UNIQUE INDEX IF NOT EXISTS `reading_time_unique_index_v2` ON `reading_time_v2` (`book`, `day`, `translation`)", 0, null, 8, null);
                this.f107453l = 48;
                if (queryResultM42652a35.mo42628d(this) == objF) {
                    return objF;
                }
                return Unit.f175455a;
            case 48:
                ResultKt.m150695b(obj);
                return Unit.f175455a;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
