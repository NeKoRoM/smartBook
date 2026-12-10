package com.kursx.smartbook.p225ui;

import androidx.compose.foundation.layout.Arrangement;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'c' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByField(EnumVisitor.java:399)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByWrappedInsn(EnumVisitor.java:364)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:349)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInvoke(EnumVisitor.java:315)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:288)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:160)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, m150671d2 = {"Lcom/kursx/smartbook/ui/MainAxisAlignment;", "", "Landroidx/compose/foundation/layout/Arrangement$Vertical;", "arrangement", "<init>", "(Ljava/lang/String;ILandroidx/compose/foundation/layout/Arrangement$Vertical;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/compose/foundation/layout/Arrangement$Vertical;", "()Landroidx/compose/foundation/layout/Arrangement$Vertical;", "c", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "f", "g", "h", "i", "ui_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class MainAxisAlignment {

    /* JADX INFO: renamed from: c */
    public static final MainAxisAlignment f121308c;

    /* JADX INFO: renamed from: d */
    public static final MainAxisAlignment f121309d;

    /* JADX INFO: renamed from: f */
    public static final MainAxisAlignment f121310f;

    /* JADX INFO: renamed from: g */
    public static final MainAxisAlignment f121311g;

    /* JADX INFO: renamed from: h */
    public static final MainAxisAlignment f121312h;

    /* JADX INFO: renamed from: i */
    public static final MainAxisAlignment f121313i;

    /* JADX INFO: renamed from: j */
    private static final /* synthetic */ MainAxisAlignment[] f121314j;

    /* JADX INFO: renamed from: k */
    private static final /* synthetic */ EnumEntries f121315k;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Arrangement.Vertical arrangement;

    static {
        Arrangement arrangement = Arrangement.f7231a;
        f121308c = new MainAxisAlignment("Center", 0, arrangement.m5021b());
        f121309d = new MainAxisAlignment("Start", 1, arrangement.m5027h());
        f121310f = new MainAxisAlignment("End", 2, arrangement.m5020a());
        f121311g = new MainAxisAlignment("SpaceEvenly", 3, arrangement.m5025f());
        f121312h = new MainAxisAlignment("SpaceBetween", 4, arrangement.m5024e());
        f121313i = new MainAxisAlignment("SpaceAround", 5, arrangement.m5023d());
        MainAxisAlignment[] mainAxisAlignmentArrM111096a = m111096a();
        f121314j = mainAxisAlignmentArrM111096a;
        f121315k = EnumEntriesKt.m151454a(mainAxisAlignmentArrM111096a);
    }

    private MainAxisAlignment(String str, int i3, Arrangement.Vertical vertical) {
        super(str, i3);
        this.arrangement = vertical;
    }

    /* JADX INFO: renamed from: a */
    private static final /* synthetic */ MainAxisAlignment[] m111096a() {
        return new MainAxisAlignment[]{f121308c, f121309d, f121310f, f121311g, f121312h, f121313i};
    }

    public static MainAxisAlignment valueOf(String str) {
        return (MainAxisAlignment) Enum.valueOf(MainAxisAlignment.class, str);
    }

    public static MainAxisAlignment[] values() {
        return (MainAxisAlignment[]) f121314j.clone();
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Arrangement.Vertical getArrangement() {
        return this.arrangement;
    }
}
