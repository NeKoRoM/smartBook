package app.cash.sqldelight.p011db;

import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.JvmInline;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u0000 \b*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0003\t\n\u000bJ\u0010\u0010\u0003\u001a\u00028\u0000H¦@¢\u0006\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0007\u001a\u00028\u00008VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006\u0082\u0001\u0002\f\r¨\u0006\u000e"}, m150671d2 = {"Lapp/cash/sqldelight/db/QueryResult;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getValue", "()Ljava/lang/Object;", "value", "a", "AsyncValue", "Companion", "Value", "Lapp/cash/sqldelight/db/QueryResult$AsyncValue;", "Lapp/cash/sqldelight/db/QueryResult$Value;", "runtime"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
public interface QueryResult<T> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.f49585a;

    /* JADX INFO: loaded from: classes10.dex */
    @Metadata(m150670d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087@\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u00028\u00010\u0002B%\u0012\u001c\u0010\u0006\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00028\u0001H\u0096@¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R*\u0010\u0006\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016\u0088\u0001\u0006\u0092\u0001\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0003¨\u0006\u0017"}, m150671d2 = {"Lapp/cash/sqldelight/db/QueryResult$AsyncValue;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lapp/cash/sqldelight/db/QueryResult;", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "getter", "c", "(Lkotlin/jvm/functions/Function1;)Lkotlin/jvm/functions/Function1;", "a", "(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "g", "(Lkotlin/jvm/functions/Function1;)Ljava/lang/String;", "", "f", "(Lkotlin/jvm/functions/Function1;)I", "other", "", "e", "(Lkotlin/jvm/functions/Function1;Ljava/lang/Object;)Z", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lkotlin/jvm/functions/Function1;", "runtime"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
    @JvmInline
    public static final class AsyncValue<T> implements QueryResult<T> {

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final Function1 getter;

        private /* synthetic */ AsyncValue(Function1 function1) {
            this.getter = function1;
        }

        /* JADX INFO: renamed from: a */
        public static Object m42629a(Function1 function1, Continuation continuation) {
            return function1.invoke(continuation);
        }

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ AsyncValue m42630b(Function1 function1) {
            return new AsyncValue(function1);
        }

        /* JADX INFO: renamed from: c */
        public static Function1 m42631c(Function1 getter) {
            Intrinsics.m151744j(getter, "getter");
            return getter;
        }

        /* JADX INFO: renamed from: e */
        public static boolean m42632e(Function1 function1, Object obj) {
            return (obj instanceof AsyncValue) && Intrinsics.m151739e(function1, ((AsyncValue) obj).getGetter());
        }

        /* JADX INFO: renamed from: f */
        public static int m42633f(Function1 function1) {
            return function1.hashCode();
        }

        /* JADX INFO: renamed from: g */
        public static String m42634g(Function1 function1) {
            return "AsyncValue(getter=" + function1 + ')';
        }

        @Override // app.cash.sqldelight.p011db.QueryResult
        /* JADX INFO: renamed from: d */
        public Object mo42628d(Continuation continuation) {
            return m42629a(this.getter, continuation);
        }

        public boolean equals(Object obj) {
            return m42632e(this.getter, obj);
        }

        @Override // app.cash.sqldelight.p011db.QueryResult
        public Object getValue() {
            return DefaultImpls.m42637a(this);
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final /* synthetic */ Function1 getGetter() {
            return this.getter;
        }

        public int hashCode() {
            return m42633f(this.getter);
        }

        public String toString() {
            return m42634g(this.getter);
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R#\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u000b"}, m150671d2 = {"Lapp/cash/sqldelight/db/QueryResult$Companion;", "", "<init>", "()V", "Lapp/cash/sqldelight/db/QueryResult$Value;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/Object;", "a", "()Ljava/lang/Object;", "Unit", "runtime"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ Companion f49585a = new Companion();

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private static final Object Unit = Value.m42640c(Unit.f175455a);

        private Companion() {
        }

        /* JADX INFO: renamed from: a */
        public final Object m42636a() {
            return Unit;
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 9, 0}, m150675xi = 48)
    public static final class DefaultImpls {
        /* JADX INFO: renamed from: a */
        public static Object m42637a(QueryResult queryResult) {
            throw new IllegalStateException("The driver used with SQLDelight is asynchronous, so SQLDelight should be configured for\nasynchronous usage:\n\nsqldelight {\n  databases {\n    MyDatabase {\n      generateAsync = true\n    }\n  }\n}");
        }
    }

    @Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087@\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u00028\u00010\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00028\u0001¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00028\u0001H\u0096@¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0003\u001a\u00028\u00018\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\u0088\u0001\u0003\u0092\u0001\u00028\u0001¨\u0006\u0017"}, m150671d2 = {"Lapp/cash/sqldelight/db/QueryResult$Value;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lapp/cash/sqldelight/db/QueryResult;", "value", "c", "(Ljava/lang/Object;)Ljava/lang/Object;", "a", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "g", "(Ljava/lang/Object;)Ljava/lang/String;", "", "f", "(Ljava/lang/Object;)I", "", "other", "", "e", "(Ljava/lang/Object;Ljava/lang/Object;)Z", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/Object;", "getValue", "()Ljava/lang/Object;", "runtime"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
    @JvmInline
    public static final class Value<T> implements QueryResult<T> {

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final Object value;

        private /* synthetic */ Value(Object obj) {
            this.value = obj;
        }

        /* JADX INFO: renamed from: a */
        public static Object m42638a(Object obj, Continuation continuation) {
            return obj;
        }

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ Value m42639b(Object obj) {
            return new Value(obj);
        }

        /* JADX INFO: renamed from: c */
        public static Object m42640c(Object obj) {
            return obj;
        }

        /* JADX INFO: renamed from: e */
        public static boolean m42641e(Object obj, Object obj2) {
            return (obj2 instanceof Value) && Intrinsics.m151739e(obj, ((Value) obj2).m42644h());
        }

        /* JADX INFO: renamed from: f */
        public static int m42642f(Object obj) {
            if (obj == null) {
                return 0;
            }
            return obj.hashCode();
        }

        /* JADX INFO: renamed from: g */
        public static String m42643g(Object obj) {
            return "Value(value=" + obj + ')';
        }

        @Override // app.cash.sqldelight.p011db.QueryResult
        /* JADX INFO: renamed from: d */
        public Object mo42628d(Continuation continuation) {
            return m42638a(this.value, continuation);
        }

        public boolean equals(Object obj) {
            return m42641e(this.value, obj);
        }

        @Override // app.cash.sqldelight.p011db.QueryResult
        public Object getValue() {
            return this.value;
        }

        /* JADX INFO: renamed from: h */
        public final /* synthetic */ Object m42644h() {
            return this.value;
        }

        public int hashCode() {
            return m42642f(this.value);
        }

        public String toString() {
            return m42643g(this.value);
        }
    }

    /* JADX INFO: renamed from: d */
    Object mo42628d(Continuation continuation);

    Object getValue();
}
