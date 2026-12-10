package io.ktor.utils.p391io.core;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'f' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByField(EnumVisitor.java:399)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByWrappedInsn(EnumVisitor.java:364)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:349)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInvoke(EnumVisitor.java:315)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:288)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\f\b\u0086\u0001\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, m150671d2 = {"Lio/ktor/utils/io/core/ByteOrder;", "", "Ljava/nio/ByteOrder;", "nioOrder", "<init>", "(Ljava/lang/String;ILjava/nio/ByteOrder;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/nio/ByteOrder;", "getNioOrder", "()Ljava/nio/ByteOrder;", "c", "Companion", "f", "g", "ktor-io"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class ByteOrder {

    /* JADX INFO: renamed from: d */
    private static final ByteOrder f170107d;

    /* JADX INFO: renamed from: f */
    public static final ByteOrder f170108f;

    /* JADX INFO: renamed from: g */
    public static final ByteOrder f170109g;

    /* JADX INFO: renamed from: h */
    private static final /* synthetic */ ByteOrder[] f170110h;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final java.nio.ByteOrder nioOrder;

    static {
        java.nio.ByteOrder BIG_ENDIAN = java.nio.ByteOrder.BIG_ENDIAN;
        Intrinsics.m151743i(BIG_ENDIAN, "BIG_ENDIAN");
        f170108f = new ByteOrder("BIG_ENDIAN", 0, BIG_ENDIAN);
        java.nio.ByteOrder LITTLE_ENDIAN = java.nio.ByteOrder.LITTLE_ENDIAN;
        Intrinsics.m151743i(LITTLE_ENDIAN, "LITTLE_ENDIAN");
        f170109g = new ByteOrder("LITTLE_ENDIAN", 1, LITTLE_ENDIAN);
        f170110h = m148816a();
        INSTANCE = new Companion(null);
        java.nio.ByteOrder byteOrderNativeOrder = java.nio.ByteOrder.nativeOrder();
        Intrinsics.m151743i(byteOrderNativeOrder, "nativeOrder()");
        f170107d = ByteOrderJVMKt.m148818b(byteOrderNativeOrder);
    }

    private ByteOrder(String str, int i3, java.nio.ByteOrder byteOrder) {
        super(str, i3);
        this.nioOrder = byteOrder;
    }

    /* JADX INFO: renamed from: a */
    private static final /* synthetic */ ByteOrder[] m148816a() {
        return new ByteOrder[]{f170108f, f170109g};
    }

    public static ByteOrder valueOf(String str) {
        return (ByteOrder) Enum.valueOf(ByteOrder.class, str);
    }

    public static ByteOrder[] values() {
        return (ByteOrder[]) f170110h.clone();
    }
}
