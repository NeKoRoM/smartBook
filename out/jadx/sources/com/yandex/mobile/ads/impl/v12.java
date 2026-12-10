package com.yandex.mobile.ads.impl;

import android.support.v4.media.session.PlaybackStateCompat;
import com.json.C14170v8;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import kotlin.ExceptionsKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import okio.Buffer;
import okio.BufferedSink;
import okio.BufferedSource;
import okio.ByteString;
import okio.Options;
import okio.Source;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.auth.net.HttpHeaders;

/* JADX INFO: loaded from: classes13.dex */
@JvmName
@SourceDebugExtension
public final class v12 {

    /* JADX INFO: renamed from: a */
    @JvmField
    @NotNull
    public static final byte[] f159682a;

    /* JADX INFO: renamed from: b */
    @JvmField
    @NotNull
    public static final nb0 f159683b = nb0.C22121b.m139106a(new String[0]);

    /* JADX INFO: renamed from: c */
    @JvmField
    @NotNull
    public static final lk1 f159684c;

    /* JADX INFO: renamed from: d */
    @JvmField
    @NotNull
    public static final TimeZone f159685d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private static final Regex f159686e;

    /* JADX INFO: renamed from: f */
    @JvmField
    public static final boolean f159687f;

    /* JADX INFO: renamed from: g */
    @JvmField
    @NotNull
    public static final String f159688g;

    static {
        byte[] bArr = new byte[0];
        f159682a = bArr;
        f159684c = mk1.C22075a.m138905a(bArr);
        oj1.C22193a.m139487a(bArr);
        Options.Companion companion = Options.INSTANCE;
        ByteString.Companion companion2 = ByteString.INSTANCE;
        companion.m161948of(companion2.decodeHex("efbbbf"), companion2.decodeHex("feff"), companion2.decodeHex("fffe"), companion2.decodeHex("0000ffff"), companion2.decodeHex("ffff0000"));
        TimeZone timeZone = TimeZone.getTimeZone("GMT");
        Intrinsics.m151741g(timeZone);
        f159685d = timeZone;
        f159686e = new Regex("([0-9a-fA-F]*:[0-9a-fA-F:.]*)|([\\d.]+)");
        f159687f = false;
        String name = k81.class.getName();
        Intrinsics.m151743i(name, "getName(...)");
        f159688g = StringsKt.m157986F0(StringsKt.m157984D0(name, "com.monetization.ads.embedded.okhttp.src.main.kotlin.okhttplib."), "Client");
    }

    /* JADX INFO: renamed from: a */
    public static final int m141821a(byte b3) {
        return b3 & 255;
    }

    /* JADX INFO: renamed from: a */
    public static final int m141822a(char c3) {
        if ('0' <= c3 && c3 < ':') {
            return c3 - '0';
        }
        if ('a' <= c3 && c3 < 'g') {
            return c3 - 'W';
        }
        if ('A' > c3 || c3 >= 'G') {
            return -1;
        }
        return c3 - '7';
    }

    /* JADX INFO: renamed from: a */
    public static final int m141823a(int i3, int i4, @NotNull String str) {
        Intrinsics.m151744j(str, "<this>");
        while (i3 < i4) {
            char cCharAt = str.charAt(i3);
            if (cCharAt != '\t' && cCharAt != '\n' && cCharAt != '\f' && cCharAt != '\r' && cCharAt != ' ') {
                return i3;
            }
            i3++;
        }
        return i4;
    }

    /* JADX INFO: renamed from: a */
    public static final int m141824a(int i3, int i4, @NotNull String str, @NotNull String delimiters) {
        Intrinsics.m151744j(str, "<this>");
        Intrinsics.m151744j(delimiters, "delimiters");
        while (i3 < i4) {
            if (StringsKt.m158005V(delimiters, str.charAt(i3), false, 2, null)) {
                return i3;
            }
            i3++;
        }
        return i4;
    }

    /* JADX INFO: renamed from: a */
    public static final int m141825a(int i3, @Nullable String str) {
        if (str == null) {
            return i3;
        }
        try {
            long j3 = Long.parseLong(str);
            if (j3 > 2147483647L) {
                return Integer.MAX_VALUE;
            }
            if (j3 < 0) {
                return 0;
            }
            return (int) j3;
        } catch (NumberFormatException unused) {
            return i3;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final int m141826a(long j3, @Nullable TimeUnit timeUnit) {
        Intrinsics.m151744j("timeout", "name");
        if (j3 < 0) {
            throw new IllegalStateException(("timeout < 0").toString());
        }
        if (timeUnit == null) {
            throw new IllegalStateException("unit == null");
        }
        long millis = timeUnit.toMillis(j3);
        if (millis > 2147483647L) {
            throw new IllegalArgumentException(("timeout too large.").toString());
        }
        if (millis != 0 || j3 <= 0) {
            return (int) millis;
        }
        throw new IllegalArgumentException(("timeout too small.").toString());
    }

    /* JADX INFO: renamed from: a */
    public static final int m141827a(@NotNull String str, char c3, int i3, int i4) {
        Intrinsics.m151744j(str, "<this>");
        while (i3 < i4) {
            if (str.charAt(i3) == c3) {
                return i3;
            }
            i3++;
        }
        return i4;
    }

    /* JADX INFO: renamed from: a */
    public static final int m141829a(@NotNull Buffer buffer) throws EOFException {
        Intrinsics.m151744j(buffer, "<this>");
        int i3 = 0;
        while (!buffer.exhausted() && buffer.getByte(0L) == 61) {
            i3++;
            buffer.readByte();
        }
        return i3;
    }

    /* JADX INFO: renamed from: a */
    public static final int m141830a(@NotNull BufferedSource bufferedSource) throws IOException {
        Intrinsics.m151744j(bufferedSource, "<this>");
        return (bufferedSource.readByte() & 255) | ((bufferedSource.readByte() & 255) << 16) | ((bufferedSource.readByte() & 255) << 8);
    }

    /* JADX INFO: renamed from: a */
    public static final int m141831a(short s2) {
        return s2 & 65535;
    }

    /* JADX INFO: renamed from: a */
    public static final long m141832a(int i3) {
        return ((long) i3) & 2147483647L;
    }

    /* JADX INFO: renamed from: a */
    public static final long m141833a(@NotNull ik1 ik1Var) {
        Intrinsics.m151744j(ik1Var, "<this>");
        String strM139096a = ik1Var.m137510g().m139096a("Content-Length");
        if (strM139096a == null) {
            return -1L;
        }
        Intrinsics.m151744j(strM139096a, "<this>");
        try {
            return Long.parseLong(strM139096a);
        } catch (NumberFormatException unused) {
            return -1L;
        }
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public static final i20.InterfaceC21766b m141834a(@NotNull final i20.C21765a c21765a) {
        Intrinsics.m151744j(c21765a, "<this>");
        return new i20.InterfaceC21766b() { // from class: com.yandex.mobile.ads.impl.bv2
            @Override // com.yandex.mobile.ads.impl.i20.InterfaceC21766b
            /* JADX INFO: renamed from: a */
            public final i20 mo134633a(InterfaceC21803il interfaceC21803il) {
                return v12.m141835a(c21765a, interfaceC21803il);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final i20 m141835a(i20 this_asFactory, InterfaceC21803il it) {
        Intrinsics.m151744j(this_asFactory, "$this_asFactory");
        Intrinsics.m151744j(it, "it");
        return this_asFactory;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public static final nb0 m141836a(@NotNull List<ib0> list) {
        Intrinsics.m151744j(list, "<this>");
        nb0.C22120a c22120a = new nb0.C22120a();
        for (ib0 ib0Var : list) {
            c22120a.m139103a(ib0Var.f153700a.utf8(), ib0Var.f153701b.utf8());
        }
        return c22120a.m139102a();
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public static final Exception m141837a(@NotNull IOException iOException, @NotNull List suppressed) {
        Intrinsics.m151744j(iOException, "<this>");
        Intrinsics.m151744j(suppressed, "suppressed");
        if (suppressed.size() > 1) {
            System.out.getClass();
        }
        Iterator it = suppressed.iterator();
        while (it.hasNext()) {
            ExceptionsKt.m150662a(iOException, (Exception) it.next());
        }
        return iOException;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public static final String m141838a(@NotNull be0 be0Var, boolean z2) {
        String strM134366g;
        Intrinsics.m151744j(be0Var, "<this>");
        if (StringsKt.m158007W(be0Var.m134366g(), StringUtils.PROCESS_POSTFIX_DELIMITER, false, 2, null)) {
            strM134366g = C14170v8.i.f104246d + be0Var.m134366g() + C14170v8.i.f104248e;
        } else {
            strM134366g = be0Var.m134366g();
        }
        if (!z2 && be0Var.m134368i() == be0.C21334b.m134393a(be0Var.m134370k())) {
            return strM134366g;
        }
        return strM134366g + StringUtils.PROCESS_POSTFIX_DELIMITER + be0Var.m134368i();
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public static final String m141839a(@NotNull String format, @NotNull Object... args) {
        Intrinsics.m151744j(format, "format");
        Intrinsics.m151744j(args, "args");
        StringCompanionObject stringCompanionObject = StringCompanionObject.f175975a;
        Locale locale = Locale.US;
        Object[] objArrCopyOf = Arrays.copyOf(args, args.length);
        String str = String.format(locale, format, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
        Intrinsics.m151743i(str, "format(...)");
        return str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final Thread m141840a(String name, boolean z2, Runnable runnable) {
        Intrinsics.m151744j(name, "$name");
        Thread thread = new Thread(runnable, name);
        thread.setDaemon(z2);
        return thread;
    }

    @SafeVarargs
    @NotNull
    /* JADX INFO: renamed from: a */
    public static final <T> List<T> m141841a(@NotNull T... elements) {
        Intrinsics.m151744j(elements, "elements");
        Object[] objArr = (Object[]) elements.clone();
        List<T> listUnmodifiableList = Collections.unmodifiableList(CollectionsKt.m151045q(Arrays.copyOf(objArr, objArr.length)));
        Intrinsics.m151743i(listUnmodifiableList, "unmodifiableList(...)");
        return listUnmodifiableList;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public static final ThreadFactory m141842a(@NotNull final String name, final boolean z2) {
        Intrinsics.m151744j(name, "name");
        return new ThreadFactory() { // from class: com.yandex.mobile.ads.impl.av2
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return v12.m141840a(name, z2, runnable);
            }
        };
    }

    /* JADX INFO: renamed from: a */
    public static final void m141843a(@NotNull Closeable closeable) {
        Intrinsics.m151744j(closeable, "<this>");
        try {
            closeable.close();
        } catch (RuntimeException e3) {
            throw e3;
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static final void m141844a(@NotNull Socket socket) {
        Intrinsics.m151744j(socket, "<this>");
        try {
            socket.close();
        } catch (AssertionError e3) {
            throw e3;
        } catch (RuntimeException e4) {
            if (!Intrinsics.m151739e(e4.getMessage(), "bio == null")) {
                throw e4;
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static final void m141845a(@NotNull ArrayList arrayList, Object obj) {
        Intrinsics.m151744j(arrayList, "<this>");
        if (arrayList.contains(obj)) {
            return;
        }
        arrayList.add(obj);
    }

    /* JADX INFO: renamed from: a */
    public static final void m141846a(@NotNull BufferedSink bufferedSink, int i3) throws IOException {
        Intrinsics.m151744j(bufferedSink, "<this>");
        bufferedSink.writeByte((i3 >>> 16) & 255);
        bufferedSink.writeByte((i3 >>> 8) & 255);
        bufferedSink.writeByte(i3 & 255);
    }

    /* JADX INFO: renamed from: a */
    public static final boolean m141847a(@NotNull String str) {
        Intrinsics.m151744j(str, "<this>");
        return f159686e.m157911i(str);
    }

    /* JADX INFO: renamed from: a */
    public static final boolean m141848a(@NotNull Socket socket, @NotNull BufferedSource source) {
        Intrinsics.m151744j(socket, "<this>");
        Intrinsics.m151744j(source, "source");
        try {
            int soTimeout = socket.getSoTimeout();
            try {
                socket.setSoTimeout(1);
                return !source.exhausted();
            } finally {
                socket.setSoTimeout(soTimeout);
            }
        } catch (SocketTimeoutException unused) {
            return true;
        } catch (IOException unused2) {
            return false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0072 A[PHI: r12
      0x0072: PHI (r12v6 boolean) = (r12v5 boolean), (r12v10 boolean) binds: [B:24:0x0070, B:16:0x0055] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Undo finally extract visitor
    java.lang.NullPointerException: Cannot invoke "Object.hashCode()" because "this.second" is null
    	at jadx.core.utils.Pair.hashCode(Pair.java:35)
    	at java.base/java.util.HashMap.hash(HashMap.java:338)
    	at java.base/java.util.HashMap.getNode(HashMap.java:577)
    	at java.base/java.util.HashMap.containsKey(HashMap.java:603)
    	at jadx.core.dex.visitors.finaly.traverser.state.TraverserGlobalCommonState.hasBlocksBeenCached(TraverserGlobalCommonState.java:35)
    	at jadx.core.dex.visitors.finaly.traverser.handlers.MergePathActivePathTraverserHandler.handle(MergePathActivePathTraverserHandler.java:174)
    	at jadx.core.dex.visitors.finaly.traverser.handlers.AbstractActivePathTraverserHandler.process(AbstractActivePathTraverserHandler.java:19)
    	at jadx.core.dex.visitors.finaly.traverser.TraverserController.processHandlerImplementations(TraverserController.java:43)
    	at jadx.core.dex.visitors.finaly.traverser.TraverserController.advance(TraverserController.java:156)
    	at jadx.core.dex.visitors.finaly.traverser.TraverserController.process(TraverserController.java:79)
    	at jadx.core.dex.visitors.finaly.MarkFinallyVisitor.findCommonInsns(MarkFinallyVisitor.java:404)
    	at jadx.core.dex.visitors.finaly.MarkFinallyVisitor.extractFinally(MarkFinallyVisitor.java:284)
    	at jadx.core.dex.visitors.finaly.MarkFinallyVisitor.processTryBlock(MarkFinallyVisitor.java:202)
    	at jadx.core.dex.visitors.finaly.MarkFinallyVisitor.visit(MarkFinallyVisitor.java:135)
     */
    /* JADX INFO: renamed from: a */
    public static final boolean m141849a(@NotNull Source source, int i3, @NotNull TimeUnit timeUnit) throws IOException {
        boolean z2;
        Intrinsics.m151744j(source, "<this>");
        Intrinsics.m151744j(timeUnit, "timeUnit");
        long jNanoTime = System.nanoTime();
        long jDeadlineNanoTime = source.timeout().getHasDeadline() ? source.timeout().deadlineNanoTime() - jNanoTime : Long.MAX_VALUE;
        source.timeout().deadlineNanoTime(Math.min(jDeadlineNanoTime, timeUnit.toNanos(i3)) + jNanoTime);
        try {
            Buffer buffer = new Buffer();
            while (source.read(buffer, PlaybackStateCompat.ACTION_PLAY_FROM_URI) != -1) {
                buffer.clear();
            }
            z2 = true;
            if (jDeadlineNanoTime == Long.MAX_VALUE) {
                source.timeout().clearDeadline();
            } else {
                source.timeout().deadlineNanoTime(jNanoTime + jDeadlineNanoTime);
            }
        } catch (InterruptedIOException unused) {
            z2 = false;
            if (jDeadlineNanoTime == Long.MAX_VALUE) {
                source.timeout().clearDeadline();
            }
        } catch (Throwable th) {
            if (jDeadlineNanoTime == Long.MAX_VALUE) {
                source.timeout().clearDeadline();
            } else {
                source.timeout().deadlineNanoTime(jNanoTime + jDeadlineNanoTime);
            }
            throw th;
        }
        return z2;
    }

    /* JADX INFO: renamed from: a */
    public static final boolean m141850a(@NotNull String[] strArr, @Nullable String[] strArr2, @NotNull Comparator<? super String> comparator) {
        Intrinsics.m151744j(strArr, "<this>");
        Intrinsics.m151744j(comparator, "comparator");
        if (strArr.length != 0 && strArr2 != null && strArr2.length != 0) {
            for (String str : strArr) {
                Iterator itM151696a = ArrayIteratorKt.m151696a(strArr2);
                while (itM151696a.hasNext()) {
                    if (comparator.compare(str, (String) itM151696a.next()) == 0) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public static final int m141851b(int i3, int i4, @NotNull String str) {
        Intrinsics.m151744j(str, "<this>");
        int i5 = i4 - 1;
        if (i3 <= i5) {
            while (true) {
                char cCharAt = str.charAt(i5);
                if (cCharAt != '\t' && cCharAt != '\n' && cCharAt != '\f' && cCharAt != '\r' && cCharAt != ' ') {
                    return i5 + 1;
                }
                if (i5 != i3) {
                    i5--;
                }
            }
        }
        return i3;
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public static final <T> List<T> m141854b(@NotNull List<? extends T> list) {
        Intrinsics.m151744j(list, "<this>");
        List<T> listUnmodifiableList = Collections.unmodifiableList(CollectionsKt.m151143r1(list));
        Intrinsics.m151743i(listUnmodifiableList, "unmodifiableList(...)");
        return listUnmodifiableList;
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public static final String[] m141855b(@NotNull String[] strArr, @NotNull String[] other, @NotNull Comparator<? super String> comparator) {
        Intrinsics.m151744j(strArr, "<this>");
        Intrinsics.m151744j(other, "other");
        Intrinsics.m151744j(comparator, "comparator");
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            for (String str2 : other) {
                if (comparator.compare(str, str2) == 0) {
                    arrayList.add(str);
                    break;
                }
            }
        }
        return (String[]) arrayList.toArray(new String[0]);
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m141857c(@NotNull String name) {
        Intrinsics.m151744j(name, "name");
        return StringsKt.m157954A(name, HttpHeaders.AUTHORIZATION, true) || StringsKt.m157954A(name, "Cookie", true) || StringsKt.m157954A(name, "Proxy-Authorization", true) || StringsKt.m157954A(name, "Set-Cookie", true);
    }
}
