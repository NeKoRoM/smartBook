package androidx.compose.p005ui.platform;

import android.os.Parcel;
import android.util.Base64;
import androidx.compose.p005ui.geometry.OffsetKt;
import androidx.compose.p005ui.graphics.Color;
import androidx.compose.p005ui.graphics.Shadow;
import androidx.compose.p005ui.text.SpanStyle;
import androidx.compose.p005ui.text.font.FontStyle;
import androidx.compose.p005ui.text.font.FontSynthesis;
import androidx.compose.p005ui.text.font.FontWeight;
import androidx.compose.p005ui.text.style.BaselineShift;
import androidx.compose.p005ui.text.style.TextDecoration;
import androidx.compose.p005ui.text.style.TextGeometricTransform;
import androidx.compose.p005ui.unit.TextUnit;
import androidx.compose.p005ui.unit.TextUnitKt;
import androidx.compose.p005ui.unit.TextUnitType;
import androidx.compose.runtime.internal.StabilityInferred;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.ULong;
import kotlin.collections.CollectionsKt;

/* JADX INFO: loaded from: classes4.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\u0007\u001a\u00020\u0006H\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0019\u001a\u00020\u0018H\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001c\u0010\bJ\u0011\u0010\u001d\u001a\u0004\u0018\u00010\u0002H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u001f\u0010\u0017J\r\u0010!\u001a\u00020 ¢\u0006\u0004\b!\u0010\"J\u0013\u0010$\u001a\u00020#ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b$\u0010\u001aJ\u0013\u0010&\u001a\u00020%ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b&\u0010\u001aJ\r\u0010(\u001a\u00020'¢\u0006\u0004\b(\u0010)J\u0013\u0010+\u001a\u00020*ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b+\u0010\u0017J\u0013\u0010-\u001a\u00020,ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b-\u0010\u0017R\u0014\u00100\u001a\u00020.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010/\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u00061"}, m150671d2 = {"Landroidx/compose/ui/platform/DecodeHelper;", "", "", "string", "<init>", "(Ljava/lang/String;)V", "Landroidx/compose/ui/text/style/BaselineShift;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()F", "Landroidx/compose/ui/text/style/TextGeometricTransform;", C13832nb.f102296q, "()Landroidx/compose/ui/text/style/TextGeometricTransform;", "Landroidx/compose/ui/text/style/TextDecoration;", "m", "()Landroidx/compose/ui/text/style/TextDecoration;", "Landroidx/compose/ui/graphics/Shadow;", "j", "()Landroidx/compose/ui/graphics/Shadow;", "", "c", "()B", "", "i", "()I", "Lkotlin/ULong;", TtmlNode.TAG_P, "()J", "", "e", "l", "()Ljava/lang/String;", "a", "Landroidx/compose/ui/text/SpanStyle;", CampaignEx.JSON_KEY_AD_K, "()Landroidx/compose/ui/text/SpanStyle;", "Landroidx/compose/ui/graphics/Color;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Landroidx/compose/ui/unit/TextUnit;", "o", "Landroidx/compose/ui/text/font/FontWeight;", "h", "()Landroidx/compose/ui/text/font/FontWeight;", "Landroidx/compose/ui/text/font/FontStyle;", "f", "Landroidx/compose/ui/text/font/FontSynthesis;", "g", "Landroid/os/Parcel;", "Landroid/os/Parcel;", "parcel", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class DecodeHelper {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Parcel parcel;

    public DecodeHelper(String str) {
        Parcel parcelObtain = Parcel.obtain();
        this.parcel = parcelObtain;
        byte[] bArrDecode = Base64.decode(str, 0);
        parcelObtain.unmarshall(bArrDecode, 0, bArrDecode.length);
        parcelObtain.setDataPosition(0);
    }

    /* JADX INFO: renamed from: a */
    private final int m21195a() {
        return this.parcel.dataAvail();
    }

    /* JADX INFO: renamed from: b */
    private final float m21196b() {
        return BaselineShift.m23295c(m21198e());
    }

    /* JADX INFO: renamed from: c */
    private final byte m21197c() {
        return this.parcel.readByte();
    }

    /* JADX INFO: renamed from: e */
    private final float m21198e() {
        return this.parcel.readFloat();
    }

    /* JADX INFO: renamed from: i */
    private final int m21199i() {
        return this.parcel.readInt();
    }

    /* JADX INFO: renamed from: j */
    private final Shadow m21200j() {
        return new Shadow(m21205d(), OffsetKt.m17475a(m21198e(), m21198e()), m21198e(), null);
    }

    /* JADX INFO: renamed from: l */
    private final String m21201l() {
        return this.parcel.readString();
    }

    /* JADX INFO: renamed from: m */
    private final TextDecoration m21202m() {
        int iM21199i = m21199i();
        TextDecoration.Companion companion = TextDecoration.INSTANCE;
        boolean z2 = (companion.m23434b().getMask() & iM21199i) != 0;
        boolean z3 = (iM21199i & companion.m23436d().getMask()) != 0;
        if (z2 && z3) {
            return companion.m23433a(CollectionsKt.m151045q(companion.m23434b(), companion.m23436d()));
        }
        if (z2) {
            return companion.m23434b();
        }
        return z3 ? companion.m23436d() : companion.m23435c();
    }

    /* JADX INFO: renamed from: n */
    private final TextGeometricTransform m21203n() {
        return new TextGeometricTransform(m21198e(), m21198e());
    }

    /* JADX INFO: renamed from: p */
    private final long m21204p() {
        return ULong.m150752b(this.parcel.readLong());
    }

    /* JADX INFO: renamed from: d */
    public final long m21205d() {
        return Color.m17823i(m21204p());
    }

    /* JADX INFO: renamed from: f */
    public final int m21206f() {
        byte bM21197c = m21197c();
        if (bM21197c != 0 && bM21197c == 1) {
            return FontStyle.INSTANCE.m22849a();
        }
        return FontStyle.INSTANCE.m22850b();
    }

    /* JADX INFO: renamed from: g */
    public final int m21207g() {
        byte bM21197c = m21197c();
        if (bM21197c == 0) {
            return FontSynthesis.INSTANCE.m22865b();
        }
        if (bM21197c == 1) {
            return FontSynthesis.INSTANCE.m22864a();
        }
        if (bM21197c == 3) {
            return FontSynthesis.INSTANCE.m22866c();
        }
        return bM21197c == 2 ? FontSynthesis.INSTANCE.m22867d() : FontSynthesis.INSTANCE.m22865b();
    }

    /* JADX INFO: renamed from: h */
    public final FontWeight m21208h() {
        return new FontWeight(m21199i());
    }

    /* JADX INFO: renamed from: k */
    public final SpanStyle m21209k() {
        MutableSpanStyle mutableSpanStyle;
        MutableSpanStyle mutableSpanStyle2 = mutableSpanStyle;
        MutableSpanStyle mutableSpanStyle3 = new MutableSpanStyle(0L, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, 16383, null);
        while (this.parcel.dataAvail() > 1) {
            byte bM21197c = m21197c();
            if (bM21197c != 1) {
                mutableSpanStyle = mutableSpanStyle2;
                if (bM21197c == 2) {
                    if (m21195a() < 5) {
                        return mutableSpanStyle.m21326m();
                    }
                    mutableSpanStyle.m21318e(m21210o());
                    mutableSpanStyle2 = mutableSpanStyle;
                } else if (bM21197c == 3) {
                    if (m21195a() < 4) {
                        return mutableSpanStyle.m21326m();
                    }
                    mutableSpanStyle.m21321h(m21208h());
                    mutableSpanStyle2 = mutableSpanStyle;
                } else if (bM21197c == 4) {
                    if (m21195a() < 1) {
                        return mutableSpanStyle.m21326m();
                    }
                    mutableSpanStyle.m21319f(FontStyle.m22842c(m21206f()));
                    mutableSpanStyle2 = mutableSpanStyle;
                } else if (bM21197c != 5) {
                    if (bM21197c == 6) {
                        mutableSpanStyle.m21317d(m21201l());
                    } else if (bM21197c == 7) {
                        if (m21195a() < 5) {
                            return mutableSpanStyle.m21326m();
                        }
                        mutableSpanStyle.m21322i(m21210o());
                    } else if (bM21197c == 8) {
                        if (m21195a() < 4) {
                            return mutableSpanStyle.m21326m();
                        }
                        mutableSpanStyle.m21315b(BaselineShift.m23294b(m21196b()));
                    } else if (bM21197c == 9) {
                        if (m21195a() < 8) {
                            return mutableSpanStyle.m21326m();
                        }
                        mutableSpanStyle.m21325l(m21203n());
                    } else if (bM21197c == 10) {
                        if (m21195a() < 8) {
                            return mutableSpanStyle.m21326m();
                        }
                        mutableSpanStyle.m21314a(m21205d());
                    } else if (bM21197c == 11) {
                        if (m21195a() < 4) {
                            return mutableSpanStyle.m21326m();
                        }
                        mutableSpanStyle.m21324k(m21202m());
                    } else if (bM21197c == 12) {
                        if (m21195a() < 20) {
                            return mutableSpanStyle.m21326m();
                        }
                        mutableSpanStyle.m21323j(m21200j());
                    }
                    mutableSpanStyle2 = mutableSpanStyle;
                } else {
                    if (m21195a() < 1) {
                        return mutableSpanStyle.m21326m();
                    }
                    mutableSpanStyle.m21320g(FontSynthesis.m22855e(m21207g()));
                    mutableSpanStyle2 = mutableSpanStyle;
                }
            } else {
                if (m21195a() < 8) {
                    break;
                }
                mutableSpanStyle2.m21316c(m21205d());
            }
        }
        mutableSpanStyle = mutableSpanStyle2;
        return mutableSpanStyle.m21326m();
    }

    /* JADX INFO: renamed from: o */
    public final long m21210o() {
        long jM23681a;
        byte bM21197c = m21197c();
        if (bM21197c == 1) {
            jM23681a = TextUnitType.INSTANCE.m23682b();
        } else {
            jM23681a = bM21197c == 2 ? TextUnitType.INSTANCE.m23681a() : TextUnitType.INSTANCE.m23683c();
        }
        return TextUnitType.m23677g(jM23681a, TextUnitType.INSTANCE.m23683c()) ? TextUnit.INSTANCE.m23661a() : TextUnitKt.m23662a(m21198e(), jM23681a);
    }
}
