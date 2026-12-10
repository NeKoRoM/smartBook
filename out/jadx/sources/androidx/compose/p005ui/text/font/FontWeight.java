package androidx.compose.p005ui.text.font;

import androidx.compose.runtime.Immutable;
import com.json.mediationsdk.logger.IronSourceError;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.unity3d.ads.gatewayclient.CommonGatewayClient;
import com.unity3d.services.UnityAdsConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Immutable
@Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\b\b\u0007\u0018\u0000 \u00152\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0016B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0000H\u0096\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\u0006\u001a\u0004\u0018\u00010\tH\u0096\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u000e¨\u0006\u0017"}, m150671d2 = {"Landroidx/compose/ui/text/font/FontWeight;", "", "", "weight", "<init>", "(I)V", "other", "i", "(Landroidx/compose/ui/text/font/FontWeight;)I", "", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "I", "j", "c", "Companion", "ui-text_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class FontWeight implements Comparable<FontWeight> {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: d */
    private static final FontWeight f30228d;

    /* JADX INFO: renamed from: f */
    private static final FontWeight f30229f;

    /* JADX INFO: renamed from: g */
    private static final FontWeight f30230g;

    /* JADX INFO: renamed from: h */
    private static final FontWeight f30231h;

    /* JADX INFO: renamed from: i */
    private static final FontWeight f30232i;

    /* JADX INFO: renamed from: j */
    private static final FontWeight f30233j;

    /* JADX INFO: renamed from: k */
    private static final FontWeight f30234k;

    /* JADX INFO: renamed from: l */
    private static final FontWeight f30235l;

    /* JADX INFO: renamed from: m */
    private static final FontWeight f30236m;

    /* JADX INFO: renamed from: n */
    private static final FontWeight f30237n;

    /* JADX INFO: renamed from: o */
    private static final FontWeight f30238o;

    /* JADX INFO: renamed from: p */
    private static final FontWeight f30239p;

    /* JADX INFO: renamed from: q */
    private static final FontWeight f30240q;

    /* JADX INFO: renamed from: r */
    private static final FontWeight f30241r;

    /* JADX INFO: renamed from: s */
    private static final FontWeight f30242s;

    /* JADX INFO: renamed from: t */
    private static final FontWeight f30243t;

    /* JADX INFO: renamed from: u */
    private static final FontWeight f30244u;

    /* JADX INFO: renamed from: v */
    private static final FontWeight f30245v;

    /* JADX INFO: renamed from: w */
    private static final List f30246w;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private final int weight;

    /* JADX INFO: loaded from: classes12.dex */
    @Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0018\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u0012\u0004\b\t\u0010\u0003\u001a\u0004\b\u0007\u0010\bR \u0010\n\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\n\u0010\u0006\u0012\u0004\b\f\u0010\u0003\u001a\u0004\b\u000b\u0010\bR \u0010\r\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\r\u0010\u0006\u0012\u0004\b\u000f\u0010\u0003\u001a\u0004\b\u000e\u0010\bR \u0010\u0010\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0010\u0010\u0006\u0012\u0004\b\u0012\u0010\u0003\u001a\u0004\b\u0011\u0010\bR \u0010\u0013\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0013\u0010\u0006\u0012\u0004\b\u0015\u0010\u0003\u001a\u0004\b\u0014\u0010\bR \u0010\u0016\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0016\u0010\u0006\u0012\u0004\b\u0018\u0010\u0003\u001a\u0004\b\u0017\u0010\bR \u0010\u0019\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0019\u0010\u0006\u0012\u0004\b\u001b\u0010\u0003\u001a\u0004\b\u001a\u0010\b¨\u0006\u001c"}, m150671d2 = {"Landroidx/compose/ui/text/font/FontWeight$Companion;", "", "<init>", "()V", "Landroidx/compose/ui/text/font/FontWeight;", "W400", "Landroidx/compose/ui/text/font/FontWeight;", "e", "()Landroidx/compose/ui/text/font/FontWeight;", "getW400$annotations", "W500", "f", "getW500$annotations", "W600", "g", "getW600$annotations", "Light", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "getLight$annotations", "Normal", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "getNormal$annotations", "Medium", "c", "getMedium$annotations", "Bold", "a", "getBold$annotations", "ui-text_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final FontWeight m22882a() {
            return FontWeight.f30243t;
        }

        /* JADX INFO: renamed from: b */
        public final FontWeight m22883b() {
            return FontWeight.f30239p;
        }

        /* JADX INFO: renamed from: c */
        public final FontWeight m22884c() {
            return FontWeight.f30241r;
        }

        /* JADX INFO: renamed from: d */
        public final FontWeight m22885d() {
            return FontWeight.f30240q;
        }

        /* JADX INFO: renamed from: e */
        public final FontWeight m22886e() {
            return FontWeight.f30231h;
        }

        /* JADX INFO: renamed from: f */
        public final FontWeight m22887f() {
            return FontWeight.f30232i;
        }

        /* JADX INFO: renamed from: g */
        public final FontWeight m22888g() {
            return FontWeight.f30233j;
        }
    }

    static {
        FontWeight fontWeight = new FontWeight(100);
        f30228d = fontWeight;
        FontWeight fontWeight2 = new FontWeight(200);
        f30229f = fontWeight2;
        FontWeight fontWeight3 = new FontWeight(300);
        f30230g = fontWeight3;
        FontWeight fontWeight4 = new FontWeight(CommonGatewayClient.CODE_400);
        f30231h = fontWeight4;
        FontWeight fontWeight5 = new FontWeight(UnityAdsConstants.RequestPolicy.RETRY_WAIT_BASE);
        f30232i = fontWeight5;
        FontWeight fontWeight6 = new FontWeight(600);
        f30233j = fontWeight6;
        FontWeight fontWeight7 = new FontWeight(IronSourceError.ERROR_NT_LOAD_AFTER_INIT_FAILED);
        f30234k = fontWeight7;
        FontWeight fontWeight8 = new FontWeight(800);
        f30235l = fontWeight8;
        FontWeight fontWeight9 = new FontWeight(900);
        f30236m = fontWeight9;
        f30237n = fontWeight;
        f30238o = fontWeight2;
        f30239p = fontWeight3;
        f30240q = fontWeight4;
        f30241r = fontWeight5;
        f30242s = fontWeight6;
        f30243t = fontWeight7;
        f30244u = fontWeight8;
        f30245v = fontWeight9;
        f30246w = CollectionsKt.m151045q(fontWeight, fontWeight2, fontWeight3, fontWeight4, fontWeight5, fontWeight6, fontWeight7, fontWeight8, fontWeight9);
    }

    public FontWeight(int i3) {
        this.weight = i3;
        if (1 > i3 || i3 >= 1001) {
            throw new IllegalArgumentException(("Font weight can be in range [1, 1000]. Current value: " + i3).toString());
        }
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof FontWeight) && this.weight == ((FontWeight) other).weight;
    }

    /* JADX INFO: renamed from: hashCode, reason: from getter */
    public int getWeight() {
        return this.weight;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public int compareTo(FontWeight other) {
        return Intrinsics.m151746l(this.weight, other.weight);
    }

    /* JADX INFO: renamed from: j */
    public final int m22881j() {
        return this.weight;
    }

    public String toString() {
        return "FontWeight(weight=" + this.weight + ')';
    }
}
