package tables;

import app.cash.sqldelight.Query;
import app.cash.sqldelight.SuspendingTransacterImpl;
import app.cash.sqldelight.p011db.QueryResult;
import app.cash.sqldelight.p011db.SqlCursor;
import app.cash.sqldelight.p011db.SqlDriver;
import app.cash.sqldelight.p011db.SqlPreparedStatement;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.kursx.smartbook.p211db.model.BaseEntity;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001:\u0002$%B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005JÃ\u0001\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u0014\"\b\b\u0000\u0010\u0007*\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\b2\u008b\u0001\u0010\u0013\u001a\u0086\u0001\u0012\u0013\u0012\u00110\b¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110\b¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000b\u0012\u0013\u0012\u00110\b¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\n\u0012\u0013\u0012\u00110\b¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0011\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0012\u0012\u0004\u0012\u00028\u00000\f¢\u0006\u0004\b\u0015\u0010\u0016J+\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00142\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\u0018\u0010\u0019J»\u0001\u0010\u001a\u001a\b\u0012\u0004\u0012\u00028\u00000\u0014\"\b\b\u0000\u0010\u0007*\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u008b\u0001\u0010\u0013\u001a\u0086\u0001\u0012\u0013\u0012\u00110\b¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110\b¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000b\u0012\u0013\u0012\u00110\b¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\n\u0012\u0013\u0012\u00110\b¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0011\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0012\u0012\u0004\u0012\u00028\u00000\f¢\u0006\u0004\b\u001a\u0010\u001bJ#\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00170\u00142\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001f\u001a\u00020\u001eH\u0086@¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\u001eH\u0086@¢\u0006\u0004\b!\u0010 J8\u0010\"\u001a\u00020\u001e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0010H\u0086@¢\u0006\u0004\b\"\u0010#¨\u0006&"}, m150671d2 = {"Ltables/TextTranslationQueries;", "Lapp/cash/sqldelight/SuspendingTransacterImpl;", "Lapp/cash/sqldelight/db/SqlDriver;", "driver", "<init>", "(Lapp/cash/sqldelight/db/SqlDriver;)V", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "", "hash", "direction", "translator", "Lkotlin/Function6;", "Lkotlin/ParameterName;", "name", "translation", "", "temporary", BaseEntity.f107935ID, "mapper", "Lapp/cash/sqldelight/Query;", "J", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function6;)Lapp/cash/sqldelight/Query;", "Ltables/Text_translation;", "I", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lapp/cash/sqldelight/Query;", "F", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function6;)Lapp/cash/sqldelight/Query;", "E", "(Ljava/lang/String;Ljava/lang/String;)Lapp/cash/sqldelight/Query;", "", "A", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "C", "M", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "FindForTranslatorQuery", "FindQuery", "database_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class TextTranslationQueries extends SuspendingTransacterImpl {

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(m150670d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\b\u0082\u0004\u0018\u0000*\n\b\u0000\u0010\u0002 \u0001*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B3\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00028\u00000\b¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0012\u0010\u0011J5\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00010\u0014\"\u0004\b\u0001\u0010\u00132\u0018\u0010\n\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00140\bH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u0018R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001a\u001a\u0004\b\u001d\u0010\u0018R\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001a\u001a\u0004\b\u001f\u0010\u0018¨\u0006 "}, m150671d2 = {"Ltables/TextTranslationQueries$FindForTranslatorQuery;", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lapp/cash/sqldelight/Query;", "", "hash", "direction", "translator", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "mapper", "<init>", "(Ltables/TextTranslationQueries;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "Lapp/cash/sqldelight/Query$Listener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "", "f", "(Lapp/cash/sqldelight/Query$Listener;)V", "g", "R", "Lapp/cash/sqldelight/db/QueryResult;", "a", "(Lkotlin/jvm/functions/Function1;)Lapp/cash/sqldelight/db/QueryResult;", "toString", "()Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "getHash", "c", "getDirection", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "getTranslator", "database_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    final class FindForTranslatorQuery<T> extends Query<T> {

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final String hash;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final String direction;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private final String translator;

        /* JADX INFO: renamed from: e */
        final /* synthetic */ TextTranslationQueries f195072e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FindForTranslatorQuery(TextTranslationQueries textTranslationQueries, String hash, String direction, String translator, Function1 mapper) {
            super(mapper);
            Intrinsics.m151744j(hash, "hash");
            Intrinsics.m151744j(direction, "direction");
            Intrinsics.m151744j(translator, "translator");
            Intrinsics.m151744j(mapper, "mapper");
            this.f195072e = textTranslationQueries;
            this.hash = hash;
            this.direction = direction;
            this.translator = translator;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: i */
        public static final Unit m168019i(FindForTranslatorQuery findForTranslatorQuery, SqlPreparedStatement executeQuery) {
            Intrinsics.m151744j(executeQuery, "$this$executeQuery");
            executeQuery.mo42654f(0, findForTranslatorQuery.hash);
            executeQuery.mo42654f(1, findForTranslatorQuery.direction);
            executeQuery.mo42654f(2, findForTranslatorQuery.translator);
            return Unit.f175455a;
        }

        @Override // app.cash.sqldelight.ExecutableQuery
        /* JADX INFO: renamed from: a */
        public QueryResult mo42580a(Function1 mapper) {
            Intrinsics.m151744j(mapper, "mapper");
            return this.f195072e.getDriver().mo42649q0(2102111469, "SELECT `text_translation`.`hash`, `text_translation`.`translator`, `text_translation`.`direction`, `text_translation`.`translation`, `text_translation`.`temporary`, `text_translation`.`_id` FROM text_translation WHERE hash = ? AND direction = ? AND translator = ?", mapper, 3, new Function1() { // from class: tables.y5
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return TextTranslationQueries.FindForTranslatorQuery.m168019i(this.f195257b, (SqlPreparedStatement) obj);
                }
            });
        }

        @Override // app.cash.sqldelight.Query
        /* JADX INFO: renamed from: f */
        public void mo42587f(Query.Listener listener) {
            Intrinsics.m151744j(listener, "listener");
            this.f195072e.getDriver().mo42646U1(new String[]{"text_translation"}, listener);
        }

        @Override // app.cash.sqldelight.Query
        /* JADX INFO: renamed from: g */
        public void mo42588g(Query.Listener listener) {
            Intrinsics.m151744j(listener, "listener");
            this.f195072e.getDriver().mo42651v1(new String[]{"text_translation"}, listener);
        }

        public String toString() {
            return "TextTranslation.sq:findForTranslator";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(m150670d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\b\u0082\u0004\u0018\u0000*\n\b\u0000\u0010\u0002 \u0001*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B+\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00028\u00000\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0011\u0010\u0010J5\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00010\u0013\"\u0004\b\u0001\u0010\u00122\u0018\u0010\t\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00130\u0007H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u0017R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0019\u001a\u0004\b\u001c\u0010\u0017¨\u0006\u001d"}, m150671d2 = {"Ltables/TextTranslationQueries$FindQuery;", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lapp/cash/sqldelight/Query;", "", "hash", "direction", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlCursor;", "mapper", "<init>", "(Ltables/TextTranslationQueries;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "Lapp/cash/sqldelight/Query$Listener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "", "f", "(Lapp/cash/sqldelight/Query$Listener;)V", "g", "R", "Lapp/cash/sqldelight/db/QueryResult;", "a", "(Lkotlin/jvm/functions/Function1;)Lapp/cash/sqldelight/db/QueryResult;", "toString", "()Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "getHash", "c", "getDirection", "database_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    final class FindQuery<T> extends Query<T> {

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final String hash;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final String direction;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ TextTranslationQueries f195075d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FindQuery(TextTranslationQueries textTranslationQueries, String hash, String direction, Function1 mapper) {
            super(mapper);
            Intrinsics.m151744j(hash, "hash");
            Intrinsics.m151744j(direction, "direction");
            Intrinsics.m151744j(mapper, "mapper");
            this.f195075d = textTranslationQueries;
            this.hash = hash;
            this.direction = direction;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: i */
        public static final Unit m168021i(FindQuery findQuery, SqlPreparedStatement executeQuery) {
            Intrinsics.m151744j(executeQuery, "$this$executeQuery");
            executeQuery.mo42654f(0, findQuery.hash);
            executeQuery.mo42654f(1, findQuery.direction);
            return Unit.f175455a;
        }

        @Override // app.cash.sqldelight.ExecutableQuery
        /* JADX INFO: renamed from: a */
        public QueryResult mo42580a(Function1 mapper) {
            Intrinsics.m151744j(mapper, "mapper");
            return this.f195075d.getDriver().mo42649q0(-1158992266, "SELECT `text_translation`.`hash`, `text_translation`.`translator`, `text_translation`.`direction`, `text_translation`.`translation`, `text_translation`.`temporary`, `text_translation`.`_id` FROM text_translation WHERE hash = ? AND direction = ?", mapper, 2, new Function1() { // from class: tables.z5
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return TextTranslationQueries.FindQuery.m168021i(this.f195262b, (SqlPreparedStatement) obj);
                }
            });
        }

        @Override // app.cash.sqldelight.Query
        /* JADX INFO: renamed from: f */
        public void mo42587f(Query.Listener listener) {
            Intrinsics.m151744j(listener, "listener");
            this.f195075d.getDriver().mo42646U1(new String[]{"text_translation"}, listener);
        }

        @Override // app.cash.sqldelight.Query
        /* JADX INFO: renamed from: g */
        public void mo42588g(Query.Listener listener) {
            Intrinsics.m151744j(listener, "listener");
            this.f195075d.getDriver().mo42651v1(new String[]{"text_translation"}, listener);
        }

        public String toString() {
            return "TextTranslation.sq:find";
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextTranslationQueries(SqlDriver driver) {
        super(driver);
        Intrinsics.m151744j(driver, "driver");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: B */
    public static final Unit m167994B(Function1 emit) {
        Intrinsics.m151744j(emit, "emit");
        emit.invoke("text_translation");
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: D */
    public static final Unit m167995D(Function1 emit) {
        Intrinsics.m151744j(emit, "emit");
        emit.invoke("text_translation");
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: G */
    public static final Object m167996G(Function6 function6, SqlCursor cursor) {
        Intrinsics.m151744j(cursor, "cursor");
        String string = cursor.getString(0);
        Intrinsics.m151741g(string);
        String string2 = cursor.getString(1);
        Intrinsics.m151741g(string2);
        String string3 = cursor.getString(2);
        Intrinsics.m151741g(string3);
        String string4 = cursor.getString(3);
        Intrinsics.m151741g(string4);
        Long l2 = cursor.getLong(4);
        Intrinsics.m151741g(l2);
        Long l3 = cursor.getLong(5);
        Intrinsics.m151741g(l3);
        return function6.invoke(string, string2, string3, string4, l2, l3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: H */
    public static final Text_translation m167997H(String hash_, String translator, String direction_, String translation, long j3, long j4) {
        Intrinsics.m151744j(hash_, "hash_");
        Intrinsics.m151744j(translator, "translator");
        Intrinsics.m151744j(direction_, "direction_");
        Intrinsics.m151744j(translation, "translation");
        return new Text_translation(hash_, translator, direction_, translation, j3, j4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: K */
    public static final Object m167998K(Function6 function6, SqlCursor cursor) {
        Intrinsics.m151744j(cursor, "cursor");
        String string = cursor.getString(0);
        Intrinsics.m151741g(string);
        String string2 = cursor.getString(1);
        Intrinsics.m151741g(string2);
        String string3 = cursor.getString(2);
        Intrinsics.m151741g(string3);
        String string4 = cursor.getString(3);
        Intrinsics.m151741g(string4);
        Long l2 = cursor.getLong(4);
        Intrinsics.m151741g(l2);
        Long l3 = cursor.getLong(5);
        Intrinsics.m151741g(l3);
        return function6.invoke(string, string2, string3, string4, l2, l3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: L */
    public static final Text_translation m167999L(String hash_, String translator_, String direction_, String translation, long j3, long j4) {
        Intrinsics.m151744j(hash_, "hash_");
        Intrinsics.m151744j(translator_, "translator_");
        Intrinsics.m151744j(direction_, "direction_");
        Intrinsics.m151744j(translation, "translation");
        return new Text_translation(hash_, translator_, direction_, translation, j3, j4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: N */
    public static final Unit m168000N(String str, String str2, String str3, String str4, long j3, SqlPreparedStatement execute) {
        Intrinsics.m151744j(execute, "$this$execute");
        execute.mo42654f(0, str);
        execute.mo42654f(1, str2);
        execute.mo42654f(2, str3);
        execute.mo42654f(3, str4);
        execute.mo42653c(4, Long.valueOf(j3));
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: O */
    public static final Unit m168001O(Function1 emit) {
        Intrinsics.m151744j(emit, "emit");
        emit.invoke("text_translation");
        return Unit.f175455a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: A */
    public final Object m168011A(Continuation continuation) {
        TextTranslationQueries$clear$1 textTranslationQueries$clear$1;
        TextTranslationQueries textTranslationQueries;
        if (continuation instanceof TextTranslationQueries$clear$1) {
            textTranslationQueries$clear$1 = (TextTranslationQueries$clear$1) continuation;
            int i3 = textTranslationQueries$clear$1.f195079o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                textTranslationQueries$clear$1.f195079o = i3 - Integer.MIN_VALUE;
            } else {
                textTranslationQueries$clear$1 = new TextTranslationQueries$clear$1(this, continuation);
            }
        } else {
            textTranslationQueries$clear$1 = new TextTranslationQueries$clear$1(this, continuation);
        }
        Object obj = textTranslationQueries$clear$1.f195077m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = textTranslationQueries$clear$1.f195079o;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            QueryResult queryResultM42652a = SqlDriver.DefaultImpls.m42652a(getDriver(), Boxing.m151437e(-1571711696), "DELETE FROM text_translation", 0, null, 8, null);
            textTranslationQueries$clear$1.f195076l = this;
            textTranslationQueries$clear$1.f195079o = 1;
            if (queryResultM42652a.mo42628d(textTranslationQueries$clear$1) == objF) {
                return objF;
            }
            textTranslationQueries = this;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            textTranslationQueries = (TextTranslationQueries) textTranslationQueries$clear$1.f195076l;
            ResultKt.m150695b(obj);
        }
        textTranslationQueries.m42578n(-1571711696, new Function1() { // from class: tables.r5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return TextTranslationQueries.m167994B((Function1) obj2);
            }
        });
        return Unit.f175455a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: C */
    public final Object m168012C(Continuation continuation) {
        TextTranslationQueries$deleteTemporary$1 textTranslationQueries$deleteTemporary$1;
        TextTranslationQueries textTranslationQueries;
        if (continuation instanceof TextTranslationQueries$deleteTemporary$1) {
            textTranslationQueries$deleteTemporary$1 = (TextTranslationQueries$deleteTemporary$1) continuation;
            int i3 = textTranslationQueries$deleteTemporary$1.f195083o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                textTranslationQueries$deleteTemporary$1.f195083o = i3 - Integer.MIN_VALUE;
            } else {
                textTranslationQueries$deleteTemporary$1 = new TextTranslationQueries$deleteTemporary$1(this, continuation);
            }
        } else {
            textTranslationQueries$deleteTemporary$1 = new TextTranslationQueries$deleteTemporary$1(this, continuation);
        }
        Object obj = textTranslationQueries$deleteTemporary$1.f195081m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = textTranslationQueries$deleteTemporary$1.f195083o;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            QueryResult queryResultM42652a = SqlDriver.DefaultImpls.m42652a(getDriver(), Boxing.m151437e(27863049), "DELETE FROM text_translation WHERE temporary = 1", 0, null, 8, null);
            textTranslationQueries$deleteTemporary$1.f195080l = this;
            textTranslationQueries$deleteTemporary$1.f195083o = 1;
            if (queryResultM42652a.mo42628d(textTranslationQueries$deleteTemporary$1) == objF) {
                return objF;
            }
            textTranslationQueries = this;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            textTranslationQueries = (TextTranslationQueries) textTranslationQueries$deleteTemporary$1.f195080l;
            ResultKt.m150695b(obj);
        }
        textTranslationQueries.m42578n(27863049, new Function1() { // from class: tables.s5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return TextTranslationQueries.m167995D((Function1) obj2);
            }
        });
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: E */
    public final Query m168013E(String hash, String direction) {
        Intrinsics.m151744j(hash, "hash");
        Intrinsics.m151744j(direction, "direction");
        return m168014F(hash, direction, new Function6() { // from class: tables.q5
            @Override // kotlin.jvm.functions.Function6
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
                return TextTranslationQueries.m167997H((String) obj, (String) obj2, (String) obj3, (String) obj4, ((Long) obj5).longValue(), ((Long) obj6).longValue());
            }
        });
    }

    /* JADX INFO: renamed from: F */
    public final Query m168014F(String hash, String direction, final Function6 mapper) {
        Intrinsics.m151744j(hash, "hash");
        Intrinsics.m151744j(direction, "direction");
        Intrinsics.m151744j(mapper, "mapper");
        return new FindQuery(this, hash, direction, new Function1() { // from class: tables.x5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TextTranslationQueries.m167996G(mapper, (SqlCursor) obj);
            }
        });
    }

    /* JADX INFO: renamed from: I */
    public final Query m168015I(String hash, String direction, String translator) {
        Intrinsics.m151744j(hash, "hash");
        Intrinsics.m151744j(direction, "direction");
        Intrinsics.m151744j(translator, "translator");
        return m168016J(hash, direction, translator, new Function6() { // from class: tables.v5
            @Override // kotlin.jvm.functions.Function6
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
                return TextTranslationQueries.m167999L((String) obj, (String) obj2, (String) obj3, (String) obj4, ((Long) obj5).longValue(), ((Long) obj6).longValue());
            }
        });
    }

    /* JADX INFO: renamed from: J */
    public final Query m168016J(String hash, String direction, String translator, final Function6 mapper) {
        Intrinsics.m151744j(hash, "hash");
        Intrinsics.m151744j(direction, "direction");
        Intrinsics.m151744j(translator, "translator");
        Intrinsics.m151744j(mapper, "mapper");
        return new FindForTranslatorQuery(this, hash, direction, translator, new Function1() { // from class: tables.w5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TextTranslationQueries.m167998K(mapper, (SqlCursor) obj);
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX INFO: renamed from: M */
    public final Object m168017M(final String str, final String str2, final String str3, final String str4, final long j3, Continuation continuation) {
        TextTranslationQueries$insert$1 textTranslationQueries$insert$1;
        TextTranslationQueries textTranslationQueries;
        if (continuation instanceof TextTranslationQueries$insert$1) {
            textTranslationQueries$insert$1 = (TextTranslationQueries$insert$1) continuation;
            int i3 = textTranslationQueries$insert$1.f195087o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                textTranslationQueries$insert$1.f195087o = i3 - Integer.MIN_VALUE;
            } else {
                textTranslationQueries$insert$1 = new TextTranslationQueries$insert$1(this, continuation);
            }
        } else {
            textTranslationQueries$insert$1 = new TextTranslationQueries$insert$1(this, continuation);
        }
        Object obj = textTranslationQueries$insert$1.f195085m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = textTranslationQueries$insert$1.f195087o;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            QueryResult queryResultMo42647V1 = getDriver().mo42647V1(Boxing.m151437e(-1304379338), "INSERT OR IGNORE INTO text_translation (hash, translator, direction, translation, temporary) VALUES (?, ?, ?, ?, ?)", 5, new Function1() { // from class: tables.t5
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return TextTranslationQueries.m168000N(str, str2, str3, str4, j3, (SqlPreparedStatement) obj2);
                }
            });
            textTranslationQueries$insert$1.f195084l = this;
            textTranslationQueries$insert$1.f195087o = 1;
            if (queryResultMo42647V1.mo42628d(textTranslationQueries$insert$1) == objF) {
                return objF;
            }
            textTranslationQueries = this;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            textTranslationQueries = (TextTranslationQueries) textTranslationQueries$insert$1.f195084l;
            ResultKt.m150695b(obj);
        }
        textTranslationQueries.m42578n(-1304379338, new Function1() { // from class: tables.u5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return TextTranslationQueries.m168001O((Function1) obj2);
            }
        });
        return Unit.f175455a;
    }
}
