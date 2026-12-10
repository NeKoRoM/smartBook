package com.kursx.smartbook.database.database;

import app.cash.sqldelight.p011db.QueryResult;
import app.cash.sqldelight.p011db.SqlDriver;
import com.json.InterfaceC13347c3;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.TsExtractor;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import okhttp3.internal.p420ws.WebSocketProtocol;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, m150671d2 = {"<anonymous>", ""}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.database.database.SmartBookDatabaseImpl$Schema$create$1", m151441f = "SmartBookDatabaseImpl.kt", m151442l = {66, 69, IronSourceConstants.TEST_SUITE_FAILED_TO_OPEN, 75, 78, IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_INITIALIZED_SUCCESSFULLY_EVENT, IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_NOT_EXIST, 87, 90, 93, 96, 99, 102, 105, 106, 108, InterfaceC13347c3.d.b.INSTANCE_LOAD_FAILED_INIT_IN_PROGRESS, 113, 116, 118, 120, 123, WebSocketProtocol.PAYLOAD_SHORT, TsExtractor.TS_STREAM_TYPE_AC3, 132, TsExtractor.TS_STREAM_TYPE_E_AC3}, m151443m = "invokeSuspend")
final class SmartBookDatabaseImpl$Schema$create$1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f107442l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ SqlDriver f107443m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SmartBookDatabaseImpl$Schema$create$1(SqlDriver sqlDriver, Continuation continuation) {
        super(1, continuation);
        this.f107443m = sqlDriver;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new SmartBookDatabaseImpl$Schema$create$1(this.f107443m, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation continuation) {
        return ((SmartBookDatabaseImpl$Schema$create$1) create(continuation)).invokeSuspend(Unit.f175455a);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x02c9 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:103:0x02e2 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:106:0x02fb A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:109:0x0314 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:37:0x00c1 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:40:0x00d9 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:43:0x00f1 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:46:0x0109 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:49:0x0121 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:52:0x0139 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:55:0x0152 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:58:0x016b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:61:0x0184 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:64:0x019d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:67:0x01b6 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:70:0x01cf A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:73:0x01e8 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:76:0x0201 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:79:0x021a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:82:0x0233 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:85:0x024c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:88:0x0265 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:91:0x027e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:94:0x0297 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:97:0x02b0 A[RETURN] */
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
        Object objF = IntrinsicsKt.m151432f();
        switch (this.f107442l) {
            case 0:
                ResultKt.m150695b(obj);
                QueryResult queryResultM42652a26 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE TABLE `book_statistics` (`_id` INTEGER PRIMARY KEY AUTOINCREMENT, `file_name` TEXT NOT NULL, `time` INTEGER NOT NULL, `read_words` INTEGER NOT NULL, `progress` INTEGER NOT NULL, `grade` INTEGER NOT NULL, `clicks` INTEGER NOT NULL, `finished` INTEGER NOT NULL, `sent` INTEGER NOT NULL)", 0, null, 8, null);
                this.f107442l = 1;
                if (queryResultM42652a26.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE TABLE `dividing` (`book_id` INTEGER NOT NULL, `chapter` TEXT NOT NULL, `indexes` TEXT NOT NULL, `type` INTEGER NOT NULL, `_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL)", 0, null, 8, null);
                this.f107442l = 2;
                if (queryResultM42652a.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a2 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE TABLE `emphasis` (`hash` TEXT NOT NULL, `response` TEXT NOT NULL, `_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL)", 0, null, 8, null);
                this.f107442l = 3;
                if (queryResultM42652a2.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a3 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE TABLE `known_word` (`word` TEXT NOT NULL, `language` TEXT NOT NULL, `_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL)", 0, null, 8, null);
                this.f107442l = 4;
                if (queryResultM42652a3.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a4 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE TABLE `not_translatable` (`text` TEXT NOT NULL, `translator` TEXT NOT NULL, `direction` TEXT NOT NULL, `_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL)", 0, null, 8, null);
                this.f107442l = 5;
                if (queryResultM42652a4.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a5 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE TABLE `notification` (`title` TEXT, `description` TEXT NOT NULL, `image` TEXT,`link` TEXT, `_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `receive_date` TEXT NOT NULL DEFAULT '2023-12-24')", 0, null, 8, null);
                this.f107442l = 6;
                if (queryResultM42652a5.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a6 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE TABLE `offline_translation` (`word` TEXT NOT NULL, `translator` TEXT NOT NULL, `direction` TEXT NOT NULL, `response` TEXT NOT NULL, `count` INTEGER NOT NULL DEFAULT 1, `_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL)", 0, null, 8, null);
                this.f107442l = 7;
                if (queryResultM42652a6.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a7 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE TABLE `reading_time` (`book` TEXT NOT NULL, `translation` TEXT NOT NULL, `seconds` INTEGER NOT NULL, `clicks` INTEGER NOT NULL, `sent` INTEGER NOT NULL, `_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `date` TEXT NOT NULL)", 0, null, 8, null);
                this.f107442l = 8;
                if (queryResultM42652a7.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a8 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE TABLE `reading_time_v2` (`book` TEXT NOT NULL, `translation` TEXT NOT NULL, `seconds` INTEGER NOT NULL, `clicks` INTEGER NOT NULL, `sent` INTEGER NOT NULL, `_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `day` TEXT NOT NULL)", 0, null, 8, null);
                this.f107442l = 9;
                if (queryResultM42652a8.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a9 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE TABLE `recommendation` (`word` TEXT NOT NULL, `language` TEXT NOT NULL, `count` INTEGER NOT NULL DEFAULT 1, `_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL)", 0, null, 8, null);
                this.f107442l = 10;
                if (queryResultM42652a9.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a10 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE TABLE `reword_reference` (`word` TEXT NOT NULL, `part_of_speech` INTEGER NOT NULL, `_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL)", 0, null, 8, null);
                this.f107442l = 11;
                if (queryResultM42652a10.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a11 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE TABLE `text_translation` (`hash` TEXT NOT NULL, `translator` TEXT NOT NULL, `direction` TEXT NOT NULL, `translation` TEXT NOT NULL, `temporary` INTEGER NOT NULL, `_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL)", 0, null, 8, null);
                this.f107442l = 12;
                if (queryResultM42652a11.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a12 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE INDEX `index_book_statistics_file_name` ON `book_statistics` (`file_name`)", 0, null, 8, null);
                this.f107442l = 13;
                if (queryResultM42652a12.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a13 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE UNIQUE INDEX `dividing_index` ON `dividing` (`book_id`, `type`, `chapter`)", 0, null, 8, null);
                this.f107442l = 14;
                if (queryResultM42652a13.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a14 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE INDEX `index_emphasis_hash` ON `emphasis` (`hash`)", 0, null, 8, null);
                this.f107442l = 15;
                if (queryResultM42652a14.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a15 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE INDEX `index_emphasis_response` ON `emphasis` (`response`)", 0, null, 8, null);
                this.f107442l = 16;
                if (queryResultM42652a15.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a16 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE UNIQUE INDEX `known_word_index` ON `known_word` (`word`, `language`)", 0, null, 8, null);
                this.f107442l = 17;
                if (queryResultM42652a16.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a17 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE UNIQUE INDEX `not_translatable_index` ON `not_translatable` (`text`, `direction`, `translator`)", 0, null, 8, null);
                this.f107442l = 18;
                if (queryResultM42652a17.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a18 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE UNIQUE INDEX `offline_translation_index` ON `offline_translation` (`word`, `direction`, `translator`)", 0, null, 8, null);
                this.f107442l = 19;
                if (queryResultM42652a18.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a19 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE INDEX `reading_time_book_index` ON `reading_time` (`book`)", 0, null, 8, null);
                this.f107442l = 20;
                if (queryResultM42652a19.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a20 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE INDEX `reading_time_date_index` ON `reading_time` (`date`)", 0, null, 8, null);
                this.f107442l = 21;
                if (queryResultM42652a20.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a21 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE INDEX `reading_time_date_sent_index` ON `reading_time` (`date`, `sent`)", 0, null, 8, null);
                this.f107442l = 22;
                if (queryResultM42652a21.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a22 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE UNIQUE INDEX `reading_time_unique_index` ON `reading_time` (`book`, `date`, `translation`)", 0, null, 8, null);
                this.f107442l = 23;
                if (queryResultM42652a22.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a23 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE UNIQUE INDEX `recommendation_index` ON `recommendation` (`word`, `language`)", 0, null, 8, null);
                this.f107442l = 24;
                if (queryResultM42652a23.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a24 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE UNIQUE INDEX `reword_reference_index` ON `reword_reference` (`word`, `part_of_speech`)", 0, null, 8, null);
                this.f107442l = 25;
                if (queryResultM42652a24.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a25 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE UNIQUE INDEX `text_translation_index` ON `text_translation` (`hash`, `direction`, `translator`)", 0, null, 8, null);
                this.f107442l = 26;
                if (queryResultM42652a25.mo42628d(this) == objF) {
                    return objF;
                }
                return Unit.f175455a;
            case 1:
                ResultKt.m150695b(obj);
                queryResultM42652a = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE TABLE `dividing` (`book_id` INTEGER NOT NULL, `chapter` TEXT NOT NULL, `indexes` TEXT NOT NULL, `type` INTEGER NOT NULL, `_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL)", 0, null, 8, null);
                this.f107442l = 2;
                if (queryResultM42652a.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a2 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE TABLE `emphasis` (`hash` TEXT NOT NULL, `response` TEXT NOT NULL, `_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL)", 0, null, 8, null);
                this.f107442l = 3;
                if (queryResultM42652a2.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a3 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE TABLE `known_word` (`word` TEXT NOT NULL, `language` TEXT NOT NULL, `_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL)", 0, null, 8, null);
                this.f107442l = 4;
                if (queryResultM42652a3.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a4 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE TABLE `not_translatable` (`text` TEXT NOT NULL, `translator` TEXT NOT NULL, `direction` TEXT NOT NULL, `_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL)", 0, null, 8, null);
                this.f107442l = 5;
                if (queryResultM42652a4.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a5 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE TABLE `notification` (`title` TEXT, `description` TEXT NOT NULL, `image` TEXT,`link` TEXT, `_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `receive_date` TEXT NOT NULL DEFAULT '2023-12-24')", 0, null, 8, null);
                this.f107442l = 6;
                if (queryResultM42652a5.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a6 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE TABLE `offline_translation` (`word` TEXT NOT NULL, `translator` TEXT NOT NULL, `direction` TEXT NOT NULL, `response` TEXT NOT NULL, `count` INTEGER NOT NULL DEFAULT 1, `_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL)", 0, null, 8, null);
                this.f107442l = 7;
                if (queryResultM42652a6.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a7 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE TABLE `reading_time` (`book` TEXT NOT NULL, `translation` TEXT NOT NULL, `seconds` INTEGER NOT NULL, `clicks` INTEGER NOT NULL, `sent` INTEGER NOT NULL, `_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `date` TEXT NOT NULL)", 0, null, 8, null);
                this.f107442l = 8;
                if (queryResultM42652a7.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a8 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE TABLE `reading_time_v2` (`book` TEXT NOT NULL, `translation` TEXT NOT NULL, `seconds` INTEGER NOT NULL, `clicks` INTEGER NOT NULL, `sent` INTEGER NOT NULL, `_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `day` TEXT NOT NULL)", 0, null, 8, null);
                this.f107442l = 9;
                if (queryResultM42652a8.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a9 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE TABLE `recommendation` (`word` TEXT NOT NULL, `language` TEXT NOT NULL, `count` INTEGER NOT NULL DEFAULT 1, `_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL)", 0, null, 8, null);
                this.f107442l = 10;
                if (queryResultM42652a9.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a10 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE TABLE `reword_reference` (`word` TEXT NOT NULL, `part_of_speech` INTEGER NOT NULL, `_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL)", 0, null, 8, null);
                this.f107442l = 11;
                if (queryResultM42652a10.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a11 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE TABLE `text_translation` (`hash` TEXT NOT NULL, `translator` TEXT NOT NULL, `direction` TEXT NOT NULL, `translation` TEXT NOT NULL, `temporary` INTEGER NOT NULL, `_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL)", 0, null, 8, null);
                this.f107442l = 12;
                if (queryResultM42652a11.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a12 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE INDEX `index_book_statistics_file_name` ON `book_statistics` (`file_name`)", 0, null, 8, null);
                this.f107442l = 13;
                if (queryResultM42652a12.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a13 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE UNIQUE INDEX `dividing_index` ON `dividing` (`book_id`, `type`, `chapter`)", 0, null, 8, null);
                this.f107442l = 14;
                if (queryResultM42652a13.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a14 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE INDEX `index_emphasis_hash` ON `emphasis` (`hash`)", 0, null, 8, null);
                this.f107442l = 15;
                if (queryResultM42652a14.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a15 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE INDEX `index_emphasis_response` ON `emphasis` (`response`)", 0, null, 8, null);
                this.f107442l = 16;
                if (queryResultM42652a15.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a16 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE UNIQUE INDEX `known_word_index` ON `known_word` (`word`, `language`)", 0, null, 8, null);
                this.f107442l = 17;
                if (queryResultM42652a16.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a17 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE UNIQUE INDEX `not_translatable_index` ON `not_translatable` (`text`, `direction`, `translator`)", 0, null, 8, null);
                this.f107442l = 18;
                if (queryResultM42652a17.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a18 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE UNIQUE INDEX `offline_translation_index` ON `offline_translation` (`word`, `direction`, `translator`)", 0, null, 8, null);
                this.f107442l = 19;
                if (queryResultM42652a18.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a19 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE INDEX `reading_time_book_index` ON `reading_time` (`book`)", 0, null, 8, null);
                this.f107442l = 20;
                if (queryResultM42652a19.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a20 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE INDEX `reading_time_date_index` ON `reading_time` (`date`)", 0, null, 8, null);
                this.f107442l = 21;
                if (queryResultM42652a20.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a21 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE INDEX `reading_time_date_sent_index` ON `reading_time` (`date`, `sent`)", 0, null, 8, null);
                this.f107442l = 22;
                if (queryResultM42652a21.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a22 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE UNIQUE INDEX `reading_time_unique_index` ON `reading_time` (`book`, `date`, `translation`)", 0, null, 8, null);
                this.f107442l = 23;
                if (queryResultM42652a22.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a23 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE UNIQUE INDEX `recommendation_index` ON `recommendation` (`word`, `language`)", 0, null, 8, null);
                this.f107442l = 24;
                if (queryResultM42652a23.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a24 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE UNIQUE INDEX `reword_reference_index` ON `reword_reference` (`word`, `part_of_speech`)", 0, null, 8, null);
                this.f107442l = 25;
                if (queryResultM42652a24.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a25 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE UNIQUE INDEX `text_translation_index` ON `text_translation` (`hash`, `direction`, `translator`)", 0, null, 8, null);
                this.f107442l = 26;
                if (queryResultM42652a25.mo42628d(this) == objF) {
                    return objF;
                }
                return Unit.f175455a;
            case 2:
                ResultKt.m150695b(obj);
                queryResultM42652a2 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE TABLE `emphasis` (`hash` TEXT NOT NULL, `response` TEXT NOT NULL, `_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL)", 0, null, 8, null);
                this.f107442l = 3;
                if (queryResultM42652a2.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a3 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE TABLE `known_word` (`word` TEXT NOT NULL, `language` TEXT NOT NULL, `_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL)", 0, null, 8, null);
                this.f107442l = 4;
                if (queryResultM42652a3.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a4 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE TABLE `not_translatable` (`text` TEXT NOT NULL, `translator` TEXT NOT NULL, `direction` TEXT NOT NULL, `_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL)", 0, null, 8, null);
                this.f107442l = 5;
                if (queryResultM42652a4.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a5 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE TABLE `notification` (`title` TEXT, `description` TEXT NOT NULL, `image` TEXT,`link` TEXT, `_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `receive_date` TEXT NOT NULL DEFAULT '2023-12-24')", 0, null, 8, null);
                this.f107442l = 6;
                if (queryResultM42652a5.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a6 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE TABLE `offline_translation` (`word` TEXT NOT NULL, `translator` TEXT NOT NULL, `direction` TEXT NOT NULL, `response` TEXT NOT NULL, `count` INTEGER NOT NULL DEFAULT 1, `_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL)", 0, null, 8, null);
                this.f107442l = 7;
                if (queryResultM42652a6.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a7 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE TABLE `reading_time` (`book` TEXT NOT NULL, `translation` TEXT NOT NULL, `seconds` INTEGER NOT NULL, `clicks` INTEGER NOT NULL, `sent` INTEGER NOT NULL, `_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `date` TEXT NOT NULL)", 0, null, 8, null);
                this.f107442l = 8;
                if (queryResultM42652a7.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a8 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE TABLE `reading_time_v2` (`book` TEXT NOT NULL, `translation` TEXT NOT NULL, `seconds` INTEGER NOT NULL, `clicks` INTEGER NOT NULL, `sent` INTEGER NOT NULL, `_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `day` TEXT NOT NULL)", 0, null, 8, null);
                this.f107442l = 9;
                if (queryResultM42652a8.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a9 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE TABLE `recommendation` (`word` TEXT NOT NULL, `language` TEXT NOT NULL, `count` INTEGER NOT NULL DEFAULT 1, `_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL)", 0, null, 8, null);
                this.f107442l = 10;
                if (queryResultM42652a9.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a10 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE TABLE `reword_reference` (`word` TEXT NOT NULL, `part_of_speech` INTEGER NOT NULL, `_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL)", 0, null, 8, null);
                this.f107442l = 11;
                if (queryResultM42652a10.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a11 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE TABLE `text_translation` (`hash` TEXT NOT NULL, `translator` TEXT NOT NULL, `direction` TEXT NOT NULL, `translation` TEXT NOT NULL, `temporary` INTEGER NOT NULL, `_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL)", 0, null, 8, null);
                this.f107442l = 12;
                if (queryResultM42652a11.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a12 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE INDEX `index_book_statistics_file_name` ON `book_statistics` (`file_name`)", 0, null, 8, null);
                this.f107442l = 13;
                if (queryResultM42652a12.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a13 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE UNIQUE INDEX `dividing_index` ON `dividing` (`book_id`, `type`, `chapter`)", 0, null, 8, null);
                this.f107442l = 14;
                if (queryResultM42652a13.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a14 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE INDEX `index_emphasis_hash` ON `emphasis` (`hash`)", 0, null, 8, null);
                this.f107442l = 15;
                if (queryResultM42652a14.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a15 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE INDEX `index_emphasis_response` ON `emphasis` (`response`)", 0, null, 8, null);
                this.f107442l = 16;
                if (queryResultM42652a15.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a16 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE UNIQUE INDEX `known_word_index` ON `known_word` (`word`, `language`)", 0, null, 8, null);
                this.f107442l = 17;
                if (queryResultM42652a16.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a17 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE UNIQUE INDEX `not_translatable_index` ON `not_translatable` (`text`, `direction`, `translator`)", 0, null, 8, null);
                this.f107442l = 18;
                if (queryResultM42652a17.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a18 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE UNIQUE INDEX `offline_translation_index` ON `offline_translation` (`word`, `direction`, `translator`)", 0, null, 8, null);
                this.f107442l = 19;
                if (queryResultM42652a18.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a19 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE INDEX `reading_time_book_index` ON `reading_time` (`book`)", 0, null, 8, null);
                this.f107442l = 20;
                if (queryResultM42652a19.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a20 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE INDEX `reading_time_date_index` ON `reading_time` (`date`)", 0, null, 8, null);
                this.f107442l = 21;
                if (queryResultM42652a20.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a21 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE INDEX `reading_time_date_sent_index` ON `reading_time` (`date`, `sent`)", 0, null, 8, null);
                this.f107442l = 22;
                if (queryResultM42652a21.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a22 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE UNIQUE INDEX `reading_time_unique_index` ON `reading_time` (`book`, `date`, `translation`)", 0, null, 8, null);
                this.f107442l = 23;
                if (queryResultM42652a22.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a23 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE UNIQUE INDEX `recommendation_index` ON `recommendation` (`word`, `language`)", 0, null, 8, null);
                this.f107442l = 24;
                if (queryResultM42652a23.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a24 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE UNIQUE INDEX `reword_reference_index` ON `reword_reference` (`word`, `part_of_speech`)", 0, null, 8, null);
                this.f107442l = 25;
                if (queryResultM42652a24.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a25 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE UNIQUE INDEX `text_translation_index` ON `text_translation` (`hash`, `direction`, `translator`)", 0, null, 8, null);
                this.f107442l = 26;
                if (queryResultM42652a25.mo42628d(this) == objF) {
                    return objF;
                }
                return Unit.f175455a;
            case 3:
                ResultKt.m150695b(obj);
                queryResultM42652a3 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE TABLE `known_word` (`word` TEXT NOT NULL, `language` TEXT NOT NULL, `_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL)", 0, null, 8, null);
                this.f107442l = 4;
                if (queryResultM42652a3.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a4 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE TABLE `not_translatable` (`text` TEXT NOT NULL, `translator` TEXT NOT NULL, `direction` TEXT NOT NULL, `_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL)", 0, null, 8, null);
                this.f107442l = 5;
                if (queryResultM42652a4.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a5 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE TABLE `notification` (`title` TEXT, `description` TEXT NOT NULL, `image` TEXT,`link` TEXT, `_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `receive_date` TEXT NOT NULL DEFAULT '2023-12-24')", 0, null, 8, null);
                this.f107442l = 6;
                if (queryResultM42652a5.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a6 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE TABLE `offline_translation` (`word` TEXT NOT NULL, `translator` TEXT NOT NULL, `direction` TEXT NOT NULL, `response` TEXT NOT NULL, `count` INTEGER NOT NULL DEFAULT 1, `_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL)", 0, null, 8, null);
                this.f107442l = 7;
                if (queryResultM42652a6.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a7 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE TABLE `reading_time` (`book` TEXT NOT NULL, `translation` TEXT NOT NULL, `seconds` INTEGER NOT NULL, `clicks` INTEGER NOT NULL, `sent` INTEGER NOT NULL, `_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `date` TEXT NOT NULL)", 0, null, 8, null);
                this.f107442l = 8;
                if (queryResultM42652a7.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a8 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE TABLE `reading_time_v2` (`book` TEXT NOT NULL, `translation` TEXT NOT NULL, `seconds` INTEGER NOT NULL, `clicks` INTEGER NOT NULL, `sent` INTEGER NOT NULL, `_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `day` TEXT NOT NULL)", 0, null, 8, null);
                this.f107442l = 9;
                if (queryResultM42652a8.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a9 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE TABLE `recommendation` (`word` TEXT NOT NULL, `language` TEXT NOT NULL, `count` INTEGER NOT NULL DEFAULT 1, `_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL)", 0, null, 8, null);
                this.f107442l = 10;
                if (queryResultM42652a9.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a10 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE TABLE `reword_reference` (`word` TEXT NOT NULL, `part_of_speech` INTEGER NOT NULL, `_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL)", 0, null, 8, null);
                this.f107442l = 11;
                if (queryResultM42652a10.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a11 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE TABLE `text_translation` (`hash` TEXT NOT NULL, `translator` TEXT NOT NULL, `direction` TEXT NOT NULL, `translation` TEXT NOT NULL, `temporary` INTEGER NOT NULL, `_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL)", 0, null, 8, null);
                this.f107442l = 12;
                if (queryResultM42652a11.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a12 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE INDEX `index_book_statistics_file_name` ON `book_statistics` (`file_name`)", 0, null, 8, null);
                this.f107442l = 13;
                if (queryResultM42652a12.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a13 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE UNIQUE INDEX `dividing_index` ON `dividing` (`book_id`, `type`, `chapter`)", 0, null, 8, null);
                this.f107442l = 14;
                if (queryResultM42652a13.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a14 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE INDEX `index_emphasis_hash` ON `emphasis` (`hash`)", 0, null, 8, null);
                this.f107442l = 15;
                if (queryResultM42652a14.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a15 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE INDEX `index_emphasis_response` ON `emphasis` (`response`)", 0, null, 8, null);
                this.f107442l = 16;
                if (queryResultM42652a15.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a16 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE UNIQUE INDEX `known_word_index` ON `known_word` (`word`, `language`)", 0, null, 8, null);
                this.f107442l = 17;
                if (queryResultM42652a16.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a17 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE UNIQUE INDEX `not_translatable_index` ON `not_translatable` (`text`, `direction`, `translator`)", 0, null, 8, null);
                this.f107442l = 18;
                if (queryResultM42652a17.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a18 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE UNIQUE INDEX `offline_translation_index` ON `offline_translation` (`word`, `direction`, `translator`)", 0, null, 8, null);
                this.f107442l = 19;
                if (queryResultM42652a18.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a19 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE INDEX `reading_time_book_index` ON `reading_time` (`book`)", 0, null, 8, null);
                this.f107442l = 20;
                if (queryResultM42652a19.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a20 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE INDEX `reading_time_date_index` ON `reading_time` (`date`)", 0, null, 8, null);
                this.f107442l = 21;
                if (queryResultM42652a20.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a21 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE INDEX `reading_time_date_sent_index` ON `reading_time` (`date`, `sent`)", 0, null, 8, null);
                this.f107442l = 22;
                if (queryResultM42652a21.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a22 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE UNIQUE INDEX `reading_time_unique_index` ON `reading_time` (`book`, `date`, `translation`)", 0, null, 8, null);
                this.f107442l = 23;
                if (queryResultM42652a22.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a23 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE UNIQUE INDEX `recommendation_index` ON `recommendation` (`word`, `language`)", 0, null, 8, null);
                this.f107442l = 24;
                if (queryResultM42652a23.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a24 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE UNIQUE INDEX `reword_reference_index` ON `reword_reference` (`word`, `part_of_speech`)", 0, null, 8, null);
                this.f107442l = 25;
                if (queryResultM42652a24.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a25 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE UNIQUE INDEX `text_translation_index` ON `text_translation` (`hash`, `direction`, `translator`)", 0, null, 8, null);
                this.f107442l = 26;
                if (queryResultM42652a25.mo42628d(this) == objF) {
                    return objF;
                }
                return Unit.f175455a;
            case 4:
                ResultKt.m150695b(obj);
                queryResultM42652a4 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE TABLE `not_translatable` (`text` TEXT NOT NULL, `translator` TEXT NOT NULL, `direction` TEXT NOT NULL, `_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL)", 0, null, 8, null);
                this.f107442l = 5;
                if (queryResultM42652a4.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a5 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE TABLE `notification` (`title` TEXT, `description` TEXT NOT NULL, `image` TEXT,`link` TEXT, `_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `receive_date` TEXT NOT NULL DEFAULT '2023-12-24')", 0, null, 8, null);
                this.f107442l = 6;
                if (queryResultM42652a5.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a6 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE TABLE `offline_translation` (`word` TEXT NOT NULL, `translator` TEXT NOT NULL, `direction` TEXT NOT NULL, `response` TEXT NOT NULL, `count` INTEGER NOT NULL DEFAULT 1, `_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL)", 0, null, 8, null);
                this.f107442l = 7;
                if (queryResultM42652a6.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a7 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE TABLE `reading_time` (`book` TEXT NOT NULL, `translation` TEXT NOT NULL, `seconds` INTEGER NOT NULL, `clicks` INTEGER NOT NULL, `sent` INTEGER NOT NULL, `_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `date` TEXT NOT NULL)", 0, null, 8, null);
                this.f107442l = 8;
                if (queryResultM42652a7.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a8 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE TABLE `reading_time_v2` (`book` TEXT NOT NULL, `translation` TEXT NOT NULL, `seconds` INTEGER NOT NULL, `clicks` INTEGER NOT NULL, `sent` INTEGER NOT NULL, `_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `day` TEXT NOT NULL)", 0, null, 8, null);
                this.f107442l = 9;
                if (queryResultM42652a8.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a9 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE TABLE `recommendation` (`word` TEXT NOT NULL, `language` TEXT NOT NULL, `count` INTEGER NOT NULL DEFAULT 1, `_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL)", 0, null, 8, null);
                this.f107442l = 10;
                if (queryResultM42652a9.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a10 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE TABLE `reword_reference` (`word` TEXT NOT NULL, `part_of_speech` INTEGER NOT NULL, `_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL)", 0, null, 8, null);
                this.f107442l = 11;
                if (queryResultM42652a10.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a11 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE TABLE `text_translation` (`hash` TEXT NOT NULL, `translator` TEXT NOT NULL, `direction` TEXT NOT NULL, `translation` TEXT NOT NULL, `temporary` INTEGER NOT NULL, `_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL)", 0, null, 8, null);
                this.f107442l = 12;
                if (queryResultM42652a11.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a12 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE INDEX `index_book_statistics_file_name` ON `book_statistics` (`file_name`)", 0, null, 8, null);
                this.f107442l = 13;
                if (queryResultM42652a12.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a13 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE UNIQUE INDEX `dividing_index` ON `dividing` (`book_id`, `type`, `chapter`)", 0, null, 8, null);
                this.f107442l = 14;
                if (queryResultM42652a13.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a14 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE INDEX `index_emphasis_hash` ON `emphasis` (`hash`)", 0, null, 8, null);
                this.f107442l = 15;
                if (queryResultM42652a14.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a15 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE INDEX `index_emphasis_response` ON `emphasis` (`response`)", 0, null, 8, null);
                this.f107442l = 16;
                if (queryResultM42652a15.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a16 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE UNIQUE INDEX `known_word_index` ON `known_word` (`word`, `language`)", 0, null, 8, null);
                this.f107442l = 17;
                if (queryResultM42652a16.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a17 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE UNIQUE INDEX `not_translatable_index` ON `not_translatable` (`text`, `direction`, `translator`)", 0, null, 8, null);
                this.f107442l = 18;
                if (queryResultM42652a17.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a18 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE UNIQUE INDEX `offline_translation_index` ON `offline_translation` (`word`, `direction`, `translator`)", 0, null, 8, null);
                this.f107442l = 19;
                if (queryResultM42652a18.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a19 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE INDEX `reading_time_book_index` ON `reading_time` (`book`)", 0, null, 8, null);
                this.f107442l = 20;
                if (queryResultM42652a19.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a20 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE INDEX `reading_time_date_index` ON `reading_time` (`date`)", 0, null, 8, null);
                this.f107442l = 21;
                if (queryResultM42652a20.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a21 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE INDEX `reading_time_date_sent_index` ON `reading_time` (`date`, `sent`)", 0, null, 8, null);
                this.f107442l = 22;
                if (queryResultM42652a21.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a22 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE UNIQUE INDEX `reading_time_unique_index` ON `reading_time` (`book`, `date`, `translation`)", 0, null, 8, null);
                this.f107442l = 23;
                if (queryResultM42652a22.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a23 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE UNIQUE INDEX `recommendation_index` ON `recommendation` (`word`, `language`)", 0, null, 8, null);
                this.f107442l = 24;
                if (queryResultM42652a23.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a24 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE UNIQUE INDEX `reword_reference_index` ON `reword_reference` (`word`, `part_of_speech`)", 0, null, 8, null);
                this.f107442l = 25;
                if (queryResultM42652a24.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a25 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE UNIQUE INDEX `text_translation_index` ON `text_translation` (`hash`, `direction`, `translator`)", 0, null, 8, null);
                this.f107442l = 26;
                if (queryResultM42652a25.mo42628d(this) == objF) {
                    return objF;
                }
                return Unit.f175455a;
            case 5:
                ResultKt.m150695b(obj);
                queryResultM42652a5 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE TABLE `notification` (`title` TEXT, `description` TEXT NOT NULL, `image` TEXT,`link` TEXT, `_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `receive_date` TEXT NOT NULL DEFAULT '2023-12-24')", 0, null, 8, null);
                this.f107442l = 6;
                if (queryResultM42652a5.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a6 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE TABLE `offline_translation` (`word` TEXT NOT NULL, `translator` TEXT NOT NULL, `direction` TEXT NOT NULL, `response` TEXT NOT NULL, `count` INTEGER NOT NULL DEFAULT 1, `_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL)", 0, null, 8, null);
                this.f107442l = 7;
                if (queryResultM42652a6.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a7 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE TABLE `reading_time` (`book` TEXT NOT NULL, `translation` TEXT NOT NULL, `seconds` INTEGER NOT NULL, `clicks` INTEGER NOT NULL, `sent` INTEGER NOT NULL, `_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `date` TEXT NOT NULL)", 0, null, 8, null);
                this.f107442l = 8;
                if (queryResultM42652a7.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a8 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE TABLE `reading_time_v2` (`book` TEXT NOT NULL, `translation` TEXT NOT NULL, `seconds` INTEGER NOT NULL, `clicks` INTEGER NOT NULL, `sent` INTEGER NOT NULL, `_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `day` TEXT NOT NULL)", 0, null, 8, null);
                this.f107442l = 9;
                if (queryResultM42652a8.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a9 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE TABLE `recommendation` (`word` TEXT NOT NULL, `language` TEXT NOT NULL, `count` INTEGER NOT NULL DEFAULT 1, `_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL)", 0, null, 8, null);
                this.f107442l = 10;
                if (queryResultM42652a9.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a10 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE TABLE `reword_reference` (`word` TEXT NOT NULL, `part_of_speech` INTEGER NOT NULL, `_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL)", 0, null, 8, null);
                this.f107442l = 11;
                if (queryResultM42652a10.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a11 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE TABLE `text_translation` (`hash` TEXT NOT NULL, `translator` TEXT NOT NULL, `direction` TEXT NOT NULL, `translation` TEXT NOT NULL, `temporary` INTEGER NOT NULL, `_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL)", 0, null, 8, null);
                this.f107442l = 12;
                if (queryResultM42652a11.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a12 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE INDEX `index_book_statistics_file_name` ON `book_statistics` (`file_name`)", 0, null, 8, null);
                this.f107442l = 13;
                if (queryResultM42652a12.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a13 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE UNIQUE INDEX `dividing_index` ON `dividing` (`book_id`, `type`, `chapter`)", 0, null, 8, null);
                this.f107442l = 14;
                if (queryResultM42652a13.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a14 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE INDEX `index_emphasis_hash` ON `emphasis` (`hash`)", 0, null, 8, null);
                this.f107442l = 15;
                if (queryResultM42652a14.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a15 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE INDEX `index_emphasis_response` ON `emphasis` (`response`)", 0, null, 8, null);
                this.f107442l = 16;
                if (queryResultM42652a15.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a16 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE UNIQUE INDEX `known_word_index` ON `known_word` (`word`, `language`)", 0, null, 8, null);
                this.f107442l = 17;
                if (queryResultM42652a16.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a17 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE UNIQUE INDEX `not_translatable_index` ON `not_translatable` (`text`, `direction`, `translator`)", 0, null, 8, null);
                this.f107442l = 18;
                if (queryResultM42652a17.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a18 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE UNIQUE INDEX `offline_translation_index` ON `offline_translation` (`word`, `direction`, `translator`)", 0, null, 8, null);
                this.f107442l = 19;
                if (queryResultM42652a18.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a19 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE INDEX `reading_time_book_index` ON `reading_time` (`book`)", 0, null, 8, null);
                this.f107442l = 20;
                if (queryResultM42652a19.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a20 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE INDEX `reading_time_date_index` ON `reading_time` (`date`)", 0, null, 8, null);
                this.f107442l = 21;
                if (queryResultM42652a20.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a21 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE INDEX `reading_time_date_sent_index` ON `reading_time` (`date`, `sent`)", 0, null, 8, null);
                this.f107442l = 22;
                if (queryResultM42652a21.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a22 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE UNIQUE INDEX `reading_time_unique_index` ON `reading_time` (`book`, `date`, `translation`)", 0, null, 8, null);
                this.f107442l = 23;
                if (queryResultM42652a22.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a23 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE UNIQUE INDEX `recommendation_index` ON `recommendation` (`word`, `language`)", 0, null, 8, null);
                this.f107442l = 24;
                if (queryResultM42652a23.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a24 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE UNIQUE INDEX `reword_reference_index` ON `reword_reference` (`word`, `part_of_speech`)", 0, null, 8, null);
                this.f107442l = 25;
                if (queryResultM42652a24.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a25 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE UNIQUE INDEX `text_translation_index` ON `text_translation` (`hash`, `direction`, `translator`)", 0, null, 8, null);
                this.f107442l = 26;
                if (queryResultM42652a25.mo42628d(this) == objF) {
                    return objF;
                }
                return Unit.f175455a;
            case 6:
                ResultKt.m150695b(obj);
                queryResultM42652a6 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE TABLE `offline_translation` (`word` TEXT NOT NULL, `translator` TEXT NOT NULL, `direction` TEXT NOT NULL, `response` TEXT NOT NULL, `count` INTEGER NOT NULL DEFAULT 1, `_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL)", 0, null, 8, null);
                this.f107442l = 7;
                if (queryResultM42652a6.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a7 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE TABLE `reading_time` (`book` TEXT NOT NULL, `translation` TEXT NOT NULL, `seconds` INTEGER NOT NULL, `clicks` INTEGER NOT NULL, `sent` INTEGER NOT NULL, `_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `date` TEXT NOT NULL)", 0, null, 8, null);
                this.f107442l = 8;
                if (queryResultM42652a7.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a8 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE TABLE `reading_time_v2` (`book` TEXT NOT NULL, `translation` TEXT NOT NULL, `seconds` INTEGER NOT NULL, `clicks` INTEGER NOT NULL, `sent` INTEGER NOT NULL, `_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `day` TEXT NOT NULL)", 0, null, 8, null);
                this.f107442l = 9;
                if (queryResultM42652a8.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a9 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE TABLE `recommendation` (`word` TEXT NOT NULL, `language` TEXT NOT NULL, `count` INTEGER NOT NULL DEFAULT 1, `_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL)", 0, null, 8, null);
                this.f107442l = 10;
                if (queryResultM42652a9.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a10 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE TABLE `reword_reference` (`word` TEXT NOT NULL, `part_of_speech` INTEGER NOT NULL, `_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL)", 0, null, 8, null);
                this.f107442l = 11;
                if (queryResultM42652a10.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a11 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE TABLE `text_translation` (`hash` TEXT NOT NULL, `translator` TEXT NOT NULL, `direction` TEXT NOT NULL, `translation` TEXT NOT NULL, `temporary` INTEGER NOT NULL, `_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL)", 0, null, 8, null);
                this.f107442l = 12;
                if (queryResultM42652a11.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a12 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE INDEX `index_book_statistics_file_name` ON `book_statistics` (`file_name`)", 0, null, 8, null);
                this.f107442l = 13;
                if (queryResultM42652a12.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a13 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE UNIQUE INDEX `dividing_index` ON `dividing` (`book_id`, `type`, `chapter`)", 0, null, 8, null);
                this.f107442l = 14;
                if (queryResultM42652a13.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a14 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE INDEX `index_emphasis_hash` ON `emphasis` (`hash`)", 0, null, 8, null);
                this.f107442l = 15;
                if (queryResultM42652a14.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a15 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE INDEX `index_emphasis_response` ON `emphasis` (`response`)", 0, null, 8, null);
                this.f107442l = 16;
                if (queryResultM42652a15.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a16 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE UNIQUE INDEX `known_word_index` ON `known_word` (`word`, `language`)", 0, null, 8, null);
                this.f107442l = 17;
                if (queryResultM42652a16.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a17 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE UNIQUE INDEX `not_translatable_index` ON `not_translatable` (`text`, `direction`, `translator`)", 0, null, 8, null);
                this.f107442l = 18;
                if (queryResultM42652a17.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a18 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE UNIQUE INDEX `offline_translation_index` ON `offline_translation` (`word`, `direction`, `translator`)", 0, null, 8, null);
                this.f107442l = 19;
                if (queryResultM42652a18.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a19 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE INDEX `reading_time_book_index` ON `reading_time` (`book`)", 0, null, 8, null);
                this.f107442l = 20;
                if (queryResultM42652a19.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a20 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE INDEX `reading_time_date_index` ON `reading_time` (`date`)", 0, null, 8, null);
                this.f107442l = 21;
                if (queryResultM42652a20.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a21 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE INDEX `reading_time_date_sent_index` ON `reading_time` (`date`, `sent`)", 0, null, 8, null);
                this.f107442l = 22;
                if (queryResultM42652a21.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a22 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE UNIQUE INDEX `reading_time_unique_index` ON `reading_time` (`book`, `date`, `translation`)", 0, null, 8, null);
                this.f107442l = 23;
                if (queryResultM42652a22.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a23 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE UNIQUE INDEX `recommendation_index` ON `recommendation` (`word`, `language`)", 0, null, 8, null);
                this.f107442l = 24;
                if (queryResultM42652a23.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a24 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE UNIQUE INDEX `reword_reference_index` ON `reword_reference` (`word`, `part_of_speech`)", 0, null, 8, null);
                this.f107442l = 25;
                if (queryResultM42652a24.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a25 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE UNIQUE INDEX `text_translation_index` ON `text_translation` (`hash`, `direction`, `translator`)", 0, null, 8, null);
                this.f107442l = 26;
                if (queryResultM42652a25.mo42628d(this) == objF) {
                    return objF;
                }
                return Unit.f175455a;
            case 7:
                ResultKt.m150695b(obj);
                queryResultM42652a7 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE TABLE `reading_time` (`book` TEXT NOT NULL, `translation` TEXT NOT NULL, `seconds` INTEGER NOT NULL, `clicks` INTEGER NOT NULL, `sent` INTEGER NOT NULL, `_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `date` TEXT NOT NULL)", 0, null, 8, null);
                this.f107442l = 8;
                if (queryResultM42652a7.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a8 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE TABLE `reading_time_v2` (`book` TEXT NOT NULL, `translation` TEXT NOT NULL, `seconds` INTEGER NOT NULL, `clicks` INTEGER NOT NULL, `sent` INTEGER NOT NULL, `_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `day` TEXT NOT NULL)", 0, null, 8, null);
                this.f107442l = 9;
                if (queryResultM42652a8.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a9 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE TABLE `recommendation` (`word` TEXT NOT NULL, `language` TEXT NOT NULL, `count` INTEGER NOT NULL DEFAULT 1, `_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL)", 0, null, 8, null);
                this.f107442l = 10;
                if (queryResultM42652a9.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a10 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE TABLE `reword_reference` (`word` TEXT NOT NULL, `part_of_speech` INTEGER NOT NULL, `_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL)", 0, null, 8, null);
                this.f107442l = 11;
                if (queryResultM42652a10.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a11 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE TABLE `text_translation` (`hash` TEXT NOT NULL, `translator` TEXT NOT NULL, `direction` TEXT NOT NULL, `translation` TEXT NOT NULL, `temporary` INTEGER NOT NULL, `_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL)", 0, null, 8, null);
                this.f107442l = 12;
                if (queryResultM42652a11.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a12 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE INDEX `index_book_statistics_file_name` ON `book_statistics` (`file_name`)", 0, null, 8, null);
                this.f107442l = 13;
                if (queryResultM42652a12.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a13 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE UNIQUE INDEX `dividing_index` ON `dividing` (`book_id`, `type`, `chapter`)", 0, null, 8, null);
                this.f107442l = 14;
                if (queryResultM42652a13.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a14 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE INDEX `index_emphasis_hash` ON `emphasis` (`hash`)", 0, null, 8, null);
                this.f107442l = 15;
                if (queryResultM42652a14.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a15 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE INDEX `index_emphasis_response` ON `emphasis` (`response`)", 0, null, 8, null);
                this.f107442l = 16;
                if (queryResultM42652a15.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a16 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE UNIQUE INDEX `known_word_index` ON `known_word` (`word`, `language`)", 0, null, 8, null);
                this.f107442l = 17;
                if (queryResultM42652a16.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a17 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE UNIQUE INDEX `not_translatable_index` ON `not_translatable` (`text`, `direction`, `translator`)", 0, null, 8, null);
                this.f107442l = 18;
                if (queryResultM42652a17.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a18 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE UNIQUE INDEX `offline_translation_index` ON `offline_translation` (`word`, `direction`, `translator`)", 0, null, 8, null);
                this.f107442l = 19;
                if (queryResultM42652a18.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a19 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE INDEX `reading_time_book_index` ON `reading_time` (`book`)", 0, null, 8, null);
                this.f107442l = 20;
                if (queryResultM42652a19.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a20 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE INDEX `reading_time_date_index` ON `reading_time` (`date`)", 0, null, 8, null);
                this.f107442l = 21;
                if (queryResultM42652a20.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a21 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE INDEX `reading_time_date_sent_index` ON `reading_time` (`date`, `sent`)", 0, null, 8, null);
                this.f107442l = 22;
                if (queryResultM42652a21.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a22 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE UNIQUE INDEX `reading_time_unique_index` ON `reading_time` (`book`, `date`, `translation`)", 0, null, 8, null);
                this.f107442l = 23;
                if (queryResultM42652a22.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a23 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE UNIQUE INDEX `recommendation_index` ON `recommendation` (`word`, `language`)", 0, null, 8, null);
                this.f107442l = 24;
                if (queryResultM42652a23.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a24 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE UNIQUE INDEX `reword_reference_index` ON `reword_reference` (`word`, `part_of_speech`)", 0, null, 8, null);
                this.f107442l = 25;
                if (queryResultM42652a24.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a25 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE UNIQUE INDEX `text_translation_index` ON `text_translation` (`hash`, `direction`, `translator`)", 0, null, 8, null);
                this.f107442l = 26;
                if (queryResultM42652a25.mo42628d(this) == objF) {
                    return objF;
                }
                return Unit.f175455a;
            case 8:
                ResultKt.m150695b(obj);
                queryResultM42652a8 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE TABLE `reading_time_v2` (`book` TEXT NOT NULL, `translation` TEXT NOT NULL, `seconds` INTEGER NOT NULL, `clicks` INTEGER NOT NULL, `sent` INTEGER NOT NULL, `_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `day` TEXT NOT NULL)", 0, null, 8, null);
                this.f107442l = 9;
                if (queryResultM42652a8.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a9 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE TABLE `recommendation` (`word` TEXT NOT NULL, `language` TEXT NOT NULL, `count` INTEGER NOT NULL DEFAULT 1, `_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL)", 0, null, 8, null);
                this.f107442l = 10;
                if (queryResultM42652a9.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a10 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE TABLE `reword_reference` (`word` TEXT NOT NULL, `part_of_speech` INTEGER NOT NULL, `_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL)", 0, null, 8, null);
                this.f107442l = 11;
                if (queryResultM42652a10.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a11 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE TABLE `text_translation` (`hash` TEXT NOT NULL, `translator` TEXT NOT NULL, `direction` TEXT NOT NULL, `translation` TEXT NOT NULL, `temporary` INTEGER NOT NULL, `_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL)", 0, null, 8, null);
                this.f107442l = 12;
                if (queryResultM42652a11.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a12 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE INDEX `index_book_statistics_file_name` ON `book_statistics` (`file_name`)", 0, null, 8, null);
                this.f107442l = 13;
                if (queryResultM42652a12.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a13 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE UNIQUE INDEX `dividing_index` ON `dividing` (`book_id`, `type`, `chapter`)", 0, null, 8, null);
                this.f107442l = 14;
                if (queryResultM42652a13.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a14 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE INDEX `index_emphasis_hash` ON `emphasis` (`hash`)", 0, null, 8, null);
                this.f107442l = 15;
                if (queryResultM42652a14.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a15 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE INDEX `index_emphasis_response` ON `emphasis` (`response`)", 0, null, 8, null);
                this.f107442l = 16;
                if (queryResultM42652a15.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a16 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE UNIQUE INDEX `known_word_index` ON `known_word` (`word`, `language`)", 0, null, 8, null);
                this.f107442l = 17;
                if (queryResultM42652a16.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a17 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE UNIQUE INDEX `not_translatable_index` ON `not_translatable` (`text`, `direction`, `translator`)", 0, null, 8, null);
                this.f107442l = 18;
                if (queryResultM42652a17.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a18 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE UNIQUE INDEX `offline_translation_index` ON `offline_translation` (`word`, `direction`, `translator`)", 0, null, 8, null);
                this.f107442l = 19;
                if (queryResultM42652a18.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a19 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE INDEX `reading_time_book_index` ON `reading_time` (`book`)", 0, null, 8, null);
                this.f107442l = 20;
                if (queryResultM42652a19.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a20 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE INDEX `reading_time_date_index` ON `reading_time` (`date`)", 0, null, 8, null);
                this.f107442l = 21;
                if (queryResultM42652a20.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a21 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE INDEX `reading_time_date_sent_index` ON `reading_time` (`date`, `sent`)", 0, null, 8, null);
                this.f107442l = 22;
                if (queryResultM42652a21.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a22 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE UNIQUE INDEX `reading_time_unique_index` ON `reading_time` (`book`, `date`, `translation`)", 0, null, 8, null);
                this.f107442l = 23;
                if (queryResultM42652a22.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a23 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE UNIQUE INDEX `recommendation_index` ON `recommendation` (`word`, `language`)", 0, null, 8, null);
                this.f107442l = 24;
                if (queryResultM42652a23.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a24 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE UNIQUE INDEX `reword_reference_index` ON `reword_reference` (`word`, `part_of_speech`)", 0, null, 8, null);
                this.f107442l = 25;
                if (queryResultM42652a24.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a25 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE UNIQUE INDEX `text_translation_index` ON `text_translation` (`hash`, `direction`, `translator`)", 0, null, 8, null);
                this.f107442l = 26;
                if (queryResultM42652a25.mo42628d(this) == objF) {
                    return objF;
                }
                return Unit.f175455a;
            case 9:
                ResultKt.m150695b(obj);
                queryResultM42652a9 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE TABLE `recommendation` (`word` TEXT NOT NULL, `language` TEXT NOT NULL, `count` INTEGER NOT NULL DEFAULT 1, `_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL)", 0, null, 8, null);
                this.f107442l = 10;
                if (queryResultM42652a9.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a10 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE TABLE `reword_reference` (`word` TEXT NOT NULL, `part_of_speech` INTEGER NOT NULL, `_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL)", 0, null, 8, null);
                this.f107442l = 11;
                if (queryResultM42652a10.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a11 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE TABLE `text_translation` (`hash` TEXT NOT NULL, `translator` TEXT NOT NULL, `direction` TEXT NOT NULL, `translation` TEXT NOT NULL, `temporary` INTEGER NOT NULL, `_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL)", 0, null, 8, null);
                this.f107442l = 12;
                if (queryResultM42652a11.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a12 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE INDEX `index_book_statistics_file_name` ON `book_statistics` (`file_name`)", 0, null, 8, null);
                this.f107442l = 13;
                if (queryResultM42652a12.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a13 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE UNIQUE INDEX `dividing_index` ON `dividing` (`book_id`, `type`, `chapter`)", 0, null, 8, null);
                this.f107442l = 14;
                if (queryResultM42652a13.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a14 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE INDEX `index_emphasis_hash` ON `emphasis` (`hash`)", 0, null, 8, null);
                this.f107442l = 15;
                if (queryResultM42652a14.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a15 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE INDEX `index_emphasis_response` ON `emphasis` (`response`)", 0, null, 8, null);
                this.f107442l = 16;
                if (queryResultM42652a15.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a16 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE UNIQUE INDEX `known_word_index` ON `known_word` (`word`, `language`)", 0, null, 8, null);
                this.f107442l = 17;
                if (queryResultM42652a16.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a17 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE UNIQUE INDEX `not_translatable_index` ON `not_translatable` (`text`, `direction`, `translator`)", 0, null, 8, null);
                this.f107442l = 18;
                if (queryResultM42652a17.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a18 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE UNIQUE INDEX `offline_translation_index` ON `offline_translation` (`word`, `direction`, `translator`)", 0, null, 8, null);
                this.f107442l = 19;
                if (queryResultM42652a18.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a19 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE INDEX `reading_time_book_index` ON `reading_time` (`book`)", 0, null, 8, null);
                this.f107442l = 20;
                if (queryResultM42652a19.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a20 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE INDEX `reading_time_date_index` ON `reading_time` (`date`)", 0, null, 8, null);
                this.f107442l = 21;
                if (queryResultM42652a20.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a21 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE INDEX `reading_time_date_sent_index` ON `reading_time` (`date`, `sent`)", 0, null, 8, null);
                this.f107442l = 22;
                if (queryResultM42652a21.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a22 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE UNIQUE INDEX `reading_time_unique_index` ON `reading_time` (`book`, `date`, `translation`)", 0, null, 8, null);
                this.f107442l = 23;
                if (queryResultM42652a22.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a23 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE UNIQUE INDEX `recommendation_index` ON `recommendation` (`word`, `language`)", 0, null, 8, null);
                this.f107442l = 24;
                if (queryResultM42652a23.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a24 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE UNIQUE INDEX `reword_reference_index` ON `reword_reference` (`word`, `part_of_speech`)", 0, null, 8, null);
                this.f107442l = 25;
                if (queryResultM42652a24.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a25 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE UNIQUE INDEX `text_translation_index` ON `text_translation` (`hash`, `direction`, `translator`)", 0, null, 8, null);
                this.f107442l = 26;
                if (queryResultM42652a25.mo42628d(this) == objF) {
                    return objF;
                }
                return Unit.f175455a;
            case 10:
                ResultKt.m150695b(obj);
                queryResultM42652a10 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE TABLE `reword_reference` (`word` TEXT NOT NULL, `part_of_speech` INTEGER NOT NULL, `_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL)", 0, null, 8, null);
                this.f107442l = 11;
                if (queryResultM42652a10.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a11 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE TABLE `text_translation` (`hash` TEXT NOT NULL, `translator` TEXT NOT NULL, `direction` TEXT NOT NULL, `translation` TEXT NOT NULL, `temporary` INTEGER NOT NULL, `_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL)", 0, null, 8, null);
                this.f107442l = 12;
                if (queryResultM42652a11.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a12 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE INDEX `index_book_statistics_file_name` ON `book_statistics` (`file_name`)", 0, null, 8, null);
                this.f107442l = 13;
                if (queryResultM42652a12.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a13 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE UNIQUE INDEX `dividing_index` ON `dividing` (`book_id`, `type`, `chapter`)", 0, null, 8, null);
                this.f107442l = 14;
                if (queryResultM42652a13.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a14 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE INDEX `index_emphasis_hash` ON `emphasis` (`hash`)", 0, null, 8, null);
                this.f107442l = 15;
                if (queryResultM42652a14.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a15 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE INDEX `index_emphasis_response` ON `emphasis` (`response`)", 0, null, 8, null);
                this.f107442l = 16;
                if (queryResultM42652a15.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a16 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE UNIQUE INDEX `known_word_index` ON `known_word` (`word`, `language`)", 0, null, 8, null);
                this.f107442l = 17;
                if (queryResultM42652a16.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a17 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE UNIQUE INDEX `not_translatable_index` ON `not_translatable` (`text`, `direction`, `translator`)", 0, null, 8, null);
                this.f107442l = 18;
                if (queryResultM42652a17.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a18 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE UNIQUE INDEX `offline_translation_index` ON `offline_translation` (`word`, `direction`, `translator`)", 0, null, 8, null);
                this.f107442l = 19;
                if (queryResultM42652a18.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a19 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE INDEX `reading_time_book_index` ON `reading_time` (`book`)", 0, null, 8, null);
                this.f107442l = 20;
                if (queryResultM42652a19.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a20 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE INDEX `reading_time_date_index` ON `reading_time` (`date`)", 0, null, 8, null);
                this.f107442l = 21;
                if (queryResultM42652a20.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a21 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE INDEX `reading_time_date_sent_index` ON `reading_time` (`date`, `sent`)", 0, null, 8, null);
                this.f107442l = 22;
                if (queryResultM42652a21.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a22 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE UNIQUE INDEX `reading_time_unique_index` ON `reading_time` (`book`, `date`, `translation`)", 0, null, 8, null);
                this.f107442l = 23;
                if (queryResultM42652a22.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a23 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE UNIQUE INDEX `recommendation_index` ON `recommendation` (`word`, `language`)", 0, null, 8, null);
                this.f107442l = 24;
                if (queryResultM42652a23.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a24 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE UNIQUE INDEX `reword_reference_index` ON `reword_reference` (`word`, `part_of_speech`)", 0, null, 8, null);
                this.f107442l = 25;
                if (queryResultM42652a24.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a25 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE UNIQUE INDEX `text_translation_index` ON `text_translation` (`hash`, `direction`, `translator`)", 0, null, 8, null);
                this.f107442l = 26;
                if (queryResultM42652a25.mo42628d(this) == objF) {
                    return objF;
                }
                return Unit.f175455a;
            case 11:
                ResultKt.m150695b(obj);
                queryResultM42652a11 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE TABLE `text_translation` (`hash` TEXT NOT NULL, `translator` TEXT NOT NULL, `direction` TEXT NOT NULL, `translation` TEXT NOT NULL, `temporary` INTEGER NOT NULL, `_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL)", 0, null, 8, null);
                this.f107442l = 12;
                if (queryResultM42652a11.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a12 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE INDEX `index_book_statistics_file_name` ON `book_statistics` (`file_name`)", 0, null, 8, null);
                this.f107442l = 13;
                if (queryResultM42652a12.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a13 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE UNIQUE INDEX `dividing_index` ON `dividing` (`book_id`, `type`, `chapter`)", 0, null, 8, null);
                this.f107442l = 14;
                if (queryResultM42652a13.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a14 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE INDEX `index_emphasis_hash` ON `emphasis` (`hash`)", 0, null, 8, null);
                this.f107442l = 15;
                if (queryResultM42652a14.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a15 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE INDEX `index_emphasis_response` ON `emphasis` (`response`)", 0, null, 8, null);
                this.f107442l = 16;
                if (queryResultM42652a15.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a16 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE UNIQUE INDEX `known_word_index` ON `known_word` (`word`, `language`)", 0, null, 8, null);
                this.f107442l = 17;
                if (queryResultM42652a16.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a17 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE UNIQUE INDEX `not_translatable_index` ON `not_translatable` (`text`, `direction`, `translator`)", 0, null, 8, null);
                this.f107442l = 18;
                if (queryResultM42652a17.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a18 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE UNIQUE INDEX `offline_translation_index` ON `offline_translation` (`word`, `direction`, `translator`)", 0, null, 8, null);
                this.f107442l = 19;
                if (queryResultM42652a18.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a19 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE INDEX `reading_time_book_index` ON `reading_time` (`book`)", 0, null, 8, null);
                this.f107442l = 20;
                if (queryResultM42652a19.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a20 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE INDEX `reading_time_date_index` ON `reading_time` (`date`)", 0, null, 8, null);
                this.f107442l = 21;
                if (queryResultM42652a20.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a21 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE INDEX `reading_time_date_sent_index` ON `reading_time` (`date`, `sent`)", 0, null, 8, null);
                this.f107442l = 22;
                if (queryResultM42652a21.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a22 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE UNIQUE INDEX `reading_time_unique_index` ON `reading_time` (`book`, `date`, `translation`)", 0, null, 8, null);
                this.f107442l = 23;
                if (queryResultM42652a22.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a23 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE UNIQUE INDEX `recommendation_index` ON `recommendation` (`word`, `language`)", 0, null, 8, null);
                this.f107442l = 24;
                if (queryResultM42652a23.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a24 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE UNIQUE INDEX `reword_reference_index` ON `reword_reference` (`word`, `part_of_speech`)", 0, null, 8, null);
                this.f107442l = 25;
                if (queryResultM42652a24.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a25 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE UNIQUE INDEX `text_translation_index` ON `text_translation` (`hash`, `direction`, `translator`)", 0, null, 8, null);
                this.f107442l = 26;
                if (queryResultM42652a25.mo42628d(this) == objF) {
                    return objF;
                }
                return Unit.f175455a;
            case 12:
                ResultKt.m150695b(obj);
                queryResultM42652a12 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE INDEX `index_book_statistics_file_name` ON `book_statistics` (`file_name`)", 0, null, 8, null);
                this.f107442l = 13;
                if (queryResultM42652a12.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a13 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE UNIQUE INDEX `dividing_index` ON `dividing` (`book_id`, `type`, `chapter`)", 0, null, 8, null);
                this.f107442l = 14;
                if (queryResultM42652a13.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a14 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE INDEX `index_emphasis_hash` ON `emphasis` (`hash`)", 0, null, 8, null);
                this.f107442l = 15;
                if (queryResultM42652a14.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a15 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE INDEX `index_emphasis_response` ON `emphasis` (`response`)", 0, null, 8, null);
                this.f107442l = 16;
                if (queryResultM42652a15.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a16 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE UNIQUE INDEX `known_word_index` ON `known_word` (`word`, `language`)", 0, null, 8, null);
                this.f107442l = 17;
                if (queryResultM42652a16.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a17 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE UNIQUE INDEX `not_translatable_index` ON `not_translatable` (`text`, `direction`, `translator`)", 0, null, 8, null);
                this.f107442l = 18;
                if (queryResultM42652a17.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a18 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE UNIQUE INDEX `offline_translation_index` ON `offline_translation` (`word`, `direction`, `translator`)", 0, null, 8, null);
                this.f107442l = 19;
                if (queryResultM42652a18.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a19 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE INDEX `reading_time_book_index` ON `reading_time` (`book`)", 0, null, 8, null);
                this.f107442l = 20;
                if (queryResultM42652a19.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a20 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE INDEX `reading_time_date_index` ON `reading_time` (`date`)", 0, null, 8, null);
                this.f107442l = 21;
                if (queryResultM42652a20.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a21 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE INDEX `reading_time_date_sent_index` ON `reading_time` (`date`, `sent`)", 0, null, 8, null);
                this.f107442l = 22;
                if (queryResultM42652a21.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a22 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE UNIQUE INDEX `reading_time_unique_index` ON `reading_time` (`book`, `date`, `translation`)", 0, null, 8, null);
                this.f107442l = 23;
                if (queryResultM42652a22.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a23 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE UNIQUE INDEX `recommendation_index` ON `recommendation` (`word`, `language`)", 0, null, 8, null);
                this.f107442l = 24;
                if (queryResultM42652a23.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a24 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE UNIQUE INDEX `reword_reference_index` ON `reword_reference` (`word`, `part_of_speech`)", 0, null, 8, null);
                this.f107442l = 25;
                if (queryResultM42652a24.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a25 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE UNIQUE INDEX `text_translation_index` ON `text_translation` (`hash`, `direction`, `translator`)", 0, null, 8, null);
                this.f107442l = 26;
                if (queryResultM42652a25.mo42628d(this) == objF) {
                    return objF;
                }
                return Unit.f175455a;
            case 13:
                ResultKt.m150695b(obj);
                queryResultM42652a13 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE UNIQUE INDEX `dividing_index` ON `dividing` (`book_id`, `type`, `chapter`)", 0, null, 8, null);
                this.f107442l = 14;
                if (queryResultM42652a13.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a14 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE INDEX `index_emphasis_hash` ON `emphasis` (`hash`)", 0, null, 8, null);
                this.f107442l = 15;
                if (queryResultM42652a14.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a15 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE INDEX `index_emphasis_response` ON `emphasis` (`response`)", 0, null, 8, null);
                this.f107442l = 16;
                if (queryResultM42652a15.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a16 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE UNIQUE INDEX `known_word_index` ON `known_word` (`word`, `language`)", 0, null, 8, null);
                this.f107442l = 17;
                if (queryResultM42652a16.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a17 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE UNIQUE INDEX `not_translatable_index` ON `not_translatable` (`text`, `direction`, `translator`)", 0, null, 8, null);
                this.f107442l = 18;
                if (queryResultM42652a17.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a18 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE UNIQUE INDEX `offline_translation_index` ON `offline_translation` (`word`, `direction`, `translator`)", 0, null, 8, null);
                this.f107442l = 19;
                if (queryResultM42652a18.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a19 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE INDEX `reading_time_book_index` ON `reading_time` (`book`)", 0, null, 8, null);
                this.f107442l = 20;
                if (queryResultM42652a19.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a20 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE INDEX `reading_time_date_index` ON `reading_time` (`date`)", 0, null, 8, null);
                this.f107442l = 21;
                if (queryResultM42652a20.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a21 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE INDEX `reading_time_date_sent_index` ON `reading_time` (`date`, `sent`)", 0, null, 8, null);
                this.f107442l = 22;
                if (queryResultM42652a21.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a22 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE UNIQUE INDEX `reading_time_unique_index` ON `reading_time` (`book`, `date`, `translation`)", 0, null, 8, null);
                this.f107442l = 23;
                if (queryResultM42652a22.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a23 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE UNIQUE INDEX `recommendation_index` ON `recommendation` (`word`, `language`)", 0, null, 8, null);
                this.f107442l = 24;
                if (queryResultM42652a23.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a24 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE UNIQUE INDEX `reword_reference_index` ON `reword_reference` (`word`, `part_of_speech`)", 0, null, 8, null);
                this.f107442l = 25;
                if (queryResultM42652a24.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a25 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE UNIQUE INDEX `text_translation_index` ON `text_translation` (`hash`, `direction`, `translator`)", 0, null, 8, null);
                this.f107442l = 26;
                if (queryResultM42652a25.mo42628d(this) == objF) {
                    return objF;
                }
                return Unit.f175455a;
            case 14:
                ResultKt.m150695b(obj);
                queryResultM42652a14 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE INDEX `index_emphasis_hash` ON `emphasis` (`hash`)", 0, null, 8, null);
                this.f107442l = 15;
                if (queryResultM42652a14.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a15 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE INDEX `index_emphasis_response` ON `emphasis` (`response`)", 0, null, 8, null);
                this.f107442l = 16;
                if (queryResultM42652a15.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a16 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE UNIQUE INDEX `known_word_index` ON `known_word` (`word`, `language`)", 0, null, 8, null);
                this.f107442l = 17;
                if (queryResultM42652a16.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a17 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE UNIQUE INDEX `not_translatable_index` ON `not_translatable` (`text`, `direction`, `translator`)", 0, null, 8, null);
                this.f107442l = 18;
                if (queryResultM42652a17.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a18 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE UNIQUE INDEX `offline_translation_index` ON `offline_translation` (`word`, `direction`, `translator`)", 0, null, 8, null);
                this.f107442l = 19;
                if (queryResultM42652a18.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a19 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE INDEX `reading_time_book_index` ON `reading_time` (`book`)", 0, null, 8, null);
                this.f107442l = 20;
                if (queryResultM42652a19.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a20 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE INDEX `reading_time_date_index` ON `reading_time` (`date`)", 0, null, 8, null);
                this.f107442l = 21;
                if (queryResultM42652a20.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a21 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE INDEX `reading_time_date_sent_index` ON `reading_time` (`date`, `sent`)", 0, null, 8, null);
                this.f107442l = 22;
                if (queryResultM42652a21.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a22 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE UNIQUE INDEX `reading_time_unique_index` ON `reading_time` (`book`, `date`, `translation`)", 0, null, 8, null);
                this.f107442l = 23;
                if (queryResultM42652a22.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a23 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE UNIQUE INDEX `recommendation_index` ON `recommendation` (`word`, `language`)", 0, null, 8, null);
                this.f107442l = 24;
                if (queryResultM42652a23.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a24 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE UNIQUE INDEX `reword_reference_index` ON `reword_reference` (`word`, `part_of_speech`)", 0, null, 8, null);
                this.f107442l = 25;
                if (queryResultM42652a24.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a25 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE UNIQUE INDEX `text_translation_index` ON `text_translation` (`hash`, `direction`, `translator`)", 0, null, 8, null);
                this.f107442l = 26;
                if (queryResultM42652a25.mo42628d(this) == objF) {
                    return objF;
                }
                return Unit.f175455a;
            case 15:
                ResultKt.m150695b(obj);
                queryResultM42652a15 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE INDEX `index_emphasis_response` ON `emphasis` (`response`)", 0, null, 8, null);
                this.f107442l = 16;
                if (queryResultM42652a15.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a16 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE UNIQUE INDEX `known_word_index` ON `known_word` (`word`, `language`)", 0, null, 8, null);
                this.f107442l = 17;
                if (queryResultM42652a16.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a17 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE UNIQUE INDEX `not_translatable_index` ON `not_translatable` (`text`, `direction`, `translator`)", 0, null, 8, null);
                this.f107442l = 18;
                if (queryResultM42652a17.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a18 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE UNIQUE INDEX `offline_translation_index` ON `offline_translation` (`word`, `direction`, `translator`)", 0, null, 8, null);
                this.f107442l = 19;
                if (queryResultM42652a18.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a19 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE INDEX `reading_time_book_index` ON `reading_time` (`book`)", 0, null, 8, null);
                this.f107442l = 20;
                if (queryResultM42652a19.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a20 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE INDEX `reading_time_date_index` ON `reading_time` (`date`)", 0, null, 8, null);
                this.f107442l = 21;
                if (queryResultM42652a20.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a21 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE INDEX `reading_time_date_sent_index` ON `reading_time` (`date`, `sent`)", 0, null, 8, null);
                this.f107442l = 22;
                if (queryResultM42652a21.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a22 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE UNIQUE INDEX `reading_time_unique_index` ON `reading_time` (`book`, `date`, `translation`)", 0, null, 8, null);
                this.f107442l = 23;
                if (queryResultM42652a22.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a23 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE UNIQUE INDEX `recommendation_index` ON `recommendation` (`word`, `language`)", 0, null, 8, null);
                this.f107442l = 24;
                if (queryResultM42652a23.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a24 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE UNIQUE INDEX `reword_reference_index` ON `reword_reference` (`word`, `part_of_speech`)", 0, null, 8, null);
                this.f107442l = 25;
                if (queryResultM42652a24.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a25 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE UNIQUE INDEX `text_translation_index` ON `text_translation` (`hash`, `direction`, `translator`)", 0, null, 8, null);
                this.f107442l = 26;
                if (queryResultM42652a25.mo42628d(this) == objF) {
                    return objF;
                }
                return Unit.f175455a;
            case 16:
                ResultKt.m150695b(obj);
                queryResultM42652a16 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE UNIQUE INDEX `known_word_index` ON `known_word` (`word`, `language`)", 0, null, 8, null);
                this.f107442l = 17;
                if (queryResultM42652a16.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a17 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE UNIQUE INDEX `not_translatable_index` ON `not_translatable` (`text`, `direction`, `translator`)", 0, null, 8, null);
                this.f107442l = 18;
                if (queryResultM42652a17.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a18 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE UNIQUE INDEX `offline_translation_index` ON `offline_translation` (`word`, `direction`, `translator`)", 0, null, 8, null);
                this.f107442l = 19;
                if (queryResultM42652a18.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a19 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE INDEX `reading_time_book_index` ON `reading_time` (`book`)", 0, null, 8, null);
                this.f107442l = 20;
                if (queryResultM42652a19.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a20 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE INDEX `reading_time_date_index` ON `reading_time` (`date`)", 0, null, 8, null);
                this.f107442l = 21;
                if (queryResultM42652a20.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a21 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE INDEX `reading_time_date_sent_index` ON `reading_time` (`date`, `sent`)", 0, null, 8, null);
                this.f107442l = 22;
                if (queryResultM42652a21.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a22 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE UNIQUE INDEX `reading_time_unique_index` ON `reading_time` (`book`, `date`, `translation`)", 0, null, 8, null);
                this.f107442l = 23;
                if (queryResultM42652a22.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a23 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE UNIQUE INDEX `recommendation_index` ON `recommendation` (`word`, `language`)", 0, null, 8, null);
                this.f107442l = 24;
                if (queryResultM42652a23.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a24 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE UNIQUE INDEX `reword_reference_index` ON `reword_reference` (`word`, `part_of_speech`)", 0, null, 8, null);
                this.f107442l = 25;
                if (queryResultM42652a24.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a25 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE UNIQUE INDEX `text_translation_index` ON `text_translation` (`hash`, `direction`, `translator`)", 0, null, 8, null);
                this.f107442l = 26;
                if (queryResultM42652a25.mo42628d(this) == objF) {
                    return objF;
                }
                return Unit.f175455a;
            case 17:
                ResultKt.m150695b(obj);
                queryResultM42652a17 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE UNIQUE INDEX `not_translatable_index` ON `not_translatable` (`text`, `direction`, `translator`)", 0, null, 8, null);
                this.f107442l = 18;
                if (queryResultM42652a17.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a18 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE UNIQUE INDEX `offline_translation_index` ON `offline_translation` (`word`, `direction`, `translator`)", 0, null, 8, null);
                this.f107442l = 19;
                if (queryResultM42652a18.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a19 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE INDEX `reading_time_book_index` ON `reading_time` (`book`)", 0, null, 8, null);
                this.f107442l = 20;
                if (queryResultM42652a19.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a20 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE INDEX `reading_time_date_index` ON `reading_time` (`date`)", 0, null, 8, null);
                this.f107442l = 21;
                if (queryResultM42652a20.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a21 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE INDEX `reading_time_date_sent_index` ON `reading_time` (`date`, `sent`)", 0, null, 8, null);
                this.f107442l = 22;
                if (queryResultM42652a21.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a22 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE UNIQUE INDEX `reading_time_unique_index` ON `reading_time` (`book`, `date`, `translation`)", 0, null, 8, null);
                this.f107442l = 23;
                if (queryResultM42652a22.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a23 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE UNIQUE INDEX `recommendation_index` ON `recommendation` (`word`, `language`)", 0, null, 8, null);
                this.f107442l = 24;
                if (queryResultM42652a23.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a24 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE UNIQUE INDEX `reword_reference_index` ON `reword_reference` (`word`, `part_of_speech`)", 0, null, 8, null);
                this.f107442l = 25;
                if (queryResultM42652a24.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a25 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE UNIQUE INDEX `text_translation_index` ON `text_translation` (`hash`, `direction`, `translator`)", 0, null, 8, null);
                this.f107442l = 26;
                if (queryResultM42652a25.mo42628d(this) == objF) {
                    return objF;
                }
                return Unit.f175455a;
            case 18:
                ResultKt.m150695b(obj);
                queryResultM42652a18 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE UNIQUE INDEX `offline_translation_index` ON `offline_translation` (`word`, `direction`, `translator`)", 0, null, 8, null);
                this.f107442l = 19;
                if (queryResultM42652a18.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a19 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE INDEX `reading_time_book_index` ON `reading_time` (`book`)", 0, null, 8, null);
                this.f107442l = 20;
                if (queryResultM42652a19.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a20 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE INDEX `reading_time_date_index` ON `reading_time` (`date`)", 0, null, 8, null);
                this.f107442l = 21;
                if (queryResultM42652a20.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a21 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE INDEX `reading_time_date_sent_index` ON `reading_time` (`date`, `sent`)", 0, null, 8, null);
                this.f107442l = 22;
                if (queryResultM42652a21.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a22 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE UNIQUE INDEX `reading_time_unique_index` ON `reading_time` (`book`, `date`, `translation`)", 0, null, 8, null);
                this.f107442l = 23;
                if (queryResultM42652a22.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a23 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE UNIQUE INDEX `recommendation_index` ON `recommendation` (`word`, `language`)", 0, null, 8, null);
                this.f107442l = 24;
                if (queryResultM42652a23.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a24 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE UNIQUE INDEX `reword_reference_index` ON `reword_reference` (`word`, `part_of_speech`)", 0, null, 8, null);
                this.f107442l = 25;
                if (queryResultM42652a24.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a25 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE UNIQUE INDEX `text_translation_index` ON `text_translation` (`hash`, `direction`, `translator`)", 0, null, 8, null);
                this.f107442l = 26;
                if (queryResultM42652a25.mo42628d(this) == objF) {
                    return objF;
                }
                return Unit.f175455a;
            case 19:
                ResultKt.m150695b(obj);
                queryResultM42652a19 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE INDEX `reading_time_book_index` ON `reading_time` (`book`)", 0, null, 8, null);
                this.f107442l = 20;
                if (queryResultM42652a19.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a20 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE INDEX `reading_time_date_index` ON `reading_time` (`date`)", 0, null, 8, null);
                this.f107442l = 21;
                if (queryResultM42652a20.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a21 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE INDEX `reading_time_date_sent_index` ON `reading_time` (`date`, `sent`)", 0, null, 8, null);
                this.f107442l = 22;
                if (queryResultM42652a21.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a22 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE UNIQUE INDEX `reading_time_unique_index` ON `reading_time` (`book`, `date`, `translation`)", 0, null, 8, null);
                this.f107442l = 23;
                if (queryResultM42652a22.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a23 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE UNIQUE INDEX `recommendation_index` ON `recommendation` (`word`, `language`)", 0, null, 8, null);
                this.f107442l = 24;
                if (queryResultM42652a23.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a24 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE UNIQUE INDEX `reword_reference_index` ON `reword_reference` (`word`, `part_of_speech`)", 0, null, 8, null);
                this.f107442l = 25;
                if (queryResultM42652a24.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a25 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE UNIQUE INDEX `text_translation_index` ON `text_translation` (`hash`, `direction`, `translator`)", 0, null, 8, null);
                this.f107442l = 26;
                if (queryResultM42652a25.mo42628d(this) == objF) {
                    return objF;
                }
                return Unit.f175455a;
            case 20:
                ResultKt.m150695b(obj);
                queryResultM42652a20 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE INDEX `reading_time_date_index` ON `reading_time` (`date`)", 0, null, 8, null);
                this.f107442l = 21;
                if (queryResultM42652a20.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a21 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE INDEX `reading_time_date_sent_index` ON `reading_time` (`date`, `sent`)", 0, null, 8, null);
                this.f107442l = 22;
                if (queryResultM42652a21.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a22 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE UNIQUE INDEX `reading_time_unique_index` ON `reading_time` (`book`, `date`, `translation`)", 0, null, 8, null);
                this.f107442l = 23;
                if (queryResultM42652a22.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a23 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE UNIQUE INDEX `recommendation_index` ON `recommendation` (`word`, `language`)", 0, null, 8, null);
                this.f107442l = 24;
                if (queryResultM42652a23.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a24 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE UNIQUE INDEX `reword_reference_index` ON `reword_reference` (`word`, `part_of_speech`)", 0, null, 8, null);
                this.f107442l = 25;
                if (queryResultM42652a24.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a25 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE UNIQUE INDEX `text_translation_index` ON `text_translation` (`hash`, `direction`, `translator`)", 0, null, 8, null);
                this.f107442l = 26;
                if (queryResultM42652a25.mo42628d(this) == objF) {
                    return objF;
                }
                return Unit.f175455a;
            case 21:
                ResultKt.m150695b(obj);
                queryResultM42652a21 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE INDEX `reading_time_date_sent_index` ON `reading_time` (`date`, `sent`)", 0, null, 8, null);
                this.f107442l = 22;
                if (queryResultM42652a21.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a22 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE UNIQUE INDEX `reading_time_unique_index` ON `reading_time` (`book`, `date`, `translation`)", 0, null, 8, null);
                this.f107442l = 23;
                if (queryResultM42652a22.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a23 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE UNIQUE INDEX `recommendation_index` ON `recommendation` (`word`, `language`)", 0, null, 8, null);
                this.f107442l = 24;
                if (queryResultM42652a23.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a24 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE UNIQUE INDEX `reword_reference_index` ON `reword_reference` (`word`, `part_of_speech`)", 0, null, 8, null);
                this.f107442l = 25;
                if (queryResultM42652a24.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a25 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE UNIQUE INDEX `text_translation_index` ON `text_translation` (`hash`, `direction`, `translator`)", 0, null, 8, null);
                this.f107442l = 26;
                if (queryResultM42652a25.mo42628d(this) == objF) {
                    return objF;
                }
                return Unit.f175455a;
            case 22:
                ResultKt.m150695b(obj);
                queryResultM42652a22 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE UNIQUE INDEX `reading_time_unique_index` ON `reading_time` (`book`, `date`, `translation`)", 0, null, 8, null);
                this.f107442l = 23;
                if (queryResultM42652a22.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a23 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE UNIQUE INDEX `recommendation_index` ON `recommendation` (`word`, `language`)", 0, null, 8, null);
                this.f107442l = 24;
                if (queryResultM42652a23.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a24 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE UNIQUE INDEX `reword_reference_index` ON `reword_reference` (`word`, `part_of_speech`)", 0, null, 8, null);
                this.f107442l = 25;
                if (queryResultM42652a24.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a25 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE UNIQUE INDEX `text_translation_index` ON `text_translation` (`hash`, `direction`, `translator`)", 0, null, 8, null);
                this.f107442l = 26;
                if (queryResultM42652a25.mo42628d(this) == objF) {
                    return objF;
                }
                return Unit.f175455a;
            case 23:
                ResultKt.m150695b(obj);
                queryResultM42652a23 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE UNIQUE INDEX `recommendation_index` ON `recommendation` (`word`, `language`)", 0, null, 8, null);
                this.f107442l = 24;
                if (queryResultM42652a23.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a24 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE UNIQUE INDEX `reword_reference_index` ON `reword_reference` (`word`, `part_of_speech`)", 0, null, 8, null);
                this.f107442l = 25;
                if (queryResultM42652a24.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a25 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE UNIQUE INDEX `text_translation_index` ON `text_translation` (`hash`, `direction`, `translator`)", 0, null, 8, null);
                this.f107442l = 26;
                if (queryResultM42652a25.mo42628d(this) == objF) {
                    return objF;
                }
                return Unit.f175455a;
            case 24:
                ResultKt.m150695b(obj);
                queryResultM42652a24 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE UNIQUE INDEX `reword_reference_index` ON `reword_reference` (`word`, `part_of_speech`)", 0, null, 8, null);
                this.f107442l = 25;
                if (queryResultM42652a24.mo42628d(this) == objF) {
                    return objF;
                }
                queryResultM42652a25 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE UNIQUE INDEX `text_translation_index` ON `text_translation` (`hash`, `direction`, `translator`)", 0, null, 8, null);
                this.f107442l = 26;
                if (queryResultM42652a25.mo42628d(this) == objF) {
                    return objF;
                }
                return Unit.f175455a;
            case 25:
                ResultKt.m150695b(obj);
                queryResultM42652a25 = SqlDriver.DefaultImpls.m42652a(this.f107443m, null, "CREATE UNIQUE INDEX `text_translation_index` ON `text_translation` (`hash`, `direction`, `translator`)", 0, null, 8, null);
                this.f107442l = 26;
                if (queryResultM42652a25.mo42628d(this) == objF) {
                    return objF;
                }
                return Unit.f175455a;
            case 26:
                ResultKt.m150695b(obj);
                return Unit.f175455a;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
