package kotlin.text;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'd' uses external variables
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
/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0012\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002B\u001b\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007R\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\f\u0010\t\u001a\u0004\b\r\u0010\u000bj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014¨\u0006\u0015"}, m150671d2 = {"Lkotlin/text/RegexOption;", "", "Lkotlin/text/FlagEnum;", "", "value", "mask", "<init>", "(Ljava/lang/String;III)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "I", "getValue", "()I", "c", "a", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "f", "g", "h", "i", "j", CampaignEx.JSON_KEY_AD_K, "kotlin-stdlib"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
public final class RegexOption implements FlagEnum {

    /* JADX INFO: renamed from: d */
    public static final RegexOption f180551d;

    /* JADX INFO: renamed from: f */
    public static final RegexOption f180552f;

    /* JADX INFO: renamed from: g */
    public static final RegexOption f180553g;

    /* JADX INFO: renamed from: h */
    public static final RegexOption f180554h;

    /* JADX INFO: renamed from: i */
    public static final RegexOption f180555i;

    /* JADX INFO: renamed from: j */
    public static final RegexOption f180556j;

    /* JADX INFO: renamed from: k */
    public static final RegexOption f180557k;

    /* JADX INFO: renamed from: l */
    private static final /* synthetic */ RegexOption[] f180558l;

    /* JADX INFO: renamed from: m */
    private static final /* synthetic */ EnumEntries f180559m;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final int value;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final int mask;

    static {
        int i3 = 2;
        f180551d = new RegexOption("IGNORE_CASE", 0, i3, 0, 2, null);
        int i4 = 2;
        DefaultConstructorMarker defaultConstructorMarker = null;
        int i5 = 0;
        f180552f = new RegexOption("MULTILINE", 1, 8, i5, i4, defaultConstructorMarker);
        int i6 = 2;
        DefaultConstructorMarker defaultConstructorMarker2 = null;
        int i7 = 0;
        f180553g = new RegexOption("LITERAL", i3, 16, i7, i6, defaultConstructorMarker2);
        f180554h = new RegexOption("UNIX_LINES", 3, 1, i5, i4, defaultConstructorMarker);
        f180555i = new RegexOption("COMMENTS", 4, 4, i7, i6, defaultConstructorMarker2);
        f180556j = new RegexOption("DOT_MATCHES_ALL", 5, 32, i5, i4, defaultConstructorMarker);
        f180557k = new RegexOption("CANON_EQ", 6, 128, i7, i6, defaultConstructorMarker2);
        RegexOption[] regexOptionArrM157933b = m157933b();
        f180558l = regexOptionArrM157933b;
        f180559m = EnumEntriesKt.m151454a(regexOptionArrM157933b);
    }

    private RegexOption(String str, int i3, int i4, int i5) {
        super(str, i3);
        this.value = i4;
        this.mask = i5;
    }

    /* synthetic */ RegexOption(String str, int i3, int i4, int i5, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i3, i4, (i6 & 2) != 0 ? i4 : i5);
    }

    /* JADX INFO: renamed from: b */
    private static final /* synthetic */ RegexOption[] m157933b() {
        return new RegexOption[]{f180551d, f180552f, f180553g, f180554h, f180555i, f180556j, f180557k};
    }

    public static RegexOption valueOf(String str) {
        return (RegexOption) Enum.valueOf(RegexOption.class, str);
    }

    public static RegexOption[] values() {
        return (RegexOption[]) f180558l.clone();
    }

    @Override // kotlin.text.FlagEnum
    /* JADX INFO: renamed from: a, reason: from getter */
    public int getMask() {
        return this.mask;
    }

    @Override // kotlin.text.FlagEnum
    public int getValue() {
        return this.value;
    }
}
