package com.google.common.net;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Ascii;
import com.google.common.base.CharMatcher;
import com.google.common.base.Charsets;
import com.google.common.base.Function;
import com.google.common.base.Joiner;
import com.google.common.base.Objects;
import com.google.common.base.Optional;
import com.google.common.collect.ImmutableListMultimap;
import com.google.common.collect.ImmutableMultiset;
import com.google.common.collect.Maps;
import com.google.common.collect.Multimaps;
import com.google.errorprone.annotations.Immutable;
import com.json.C13832nb;
import com.json.C14170v8;
import io.appmetrica.analytics.BuildConfig;
import java.util.Collection;
import java.util.Map;

/* JADX INFO: loaded from: classes12.dex */
@Immutable
@GwtCompatible
@ElementTypesAreNonnullByDefault
public final class MediaType {

    /* JADX INFO: renamed from: a */
    private final String f88046a;

    /* JADX INFO: renamed from: b */
    private final String f88047b;

    /* JADX INFO: renamed from: c */
    private final ImmutableListMultimap f88048c;

    /* JADX INFO: renamed from: d */
    private String f88049d;

    /* JADX INFO: renamed from: e */
    private int f88050e;

    /* JADX INFO: renamed from: f */
    private Optional f88051f;

    /* JADX INFO: renamed from: g */
    private static final ImmutableListMultimap f87990g = ImmutableListMultimap.m80224E(C13832nb.f102271M, Ascii.m79169e(Charsets.f85968c.name()));

    /* JADX INFO: renamed from: h */
    private static final CharMatcher f87993h = CharMatcher.m79187f().mo79197b(CharMatcher.m79192n().mo79205r()).mo79197b(CharMatcher.m79191m(' ')).mo79197b(CharMatcher.m79194t("()<>@,;:\\\"/[]?="));

    /* JADX INFO: renamed from: i */
    private static final CharMatcher f87996i = CharMatcher.m79187f().mo79197b(CharMatcher.m79194t("\"\\\r"));

    /* JADX INFO: renamed from: j */
    private static final CharMatcher f87999j = CharMatcher.m79186d(" \t\r\n");

    /* JADX INFO: renamed from: k */
    private static final Map f88002k = Maps.m80659A();

    /* JADX INFO: renamed from: l */
    public static final MediaType f88005l = m81612d("*", "*");

    /* JADX INFO: renamed from: m */
    public static final MediaType f88008m = m81612d("text", "*");

    /* JADX INFO: renamed from: n */
    public static final MediaType f88011n = m81612d("image", "*");

    /* JADX INFO: renamed from: o */
    public static final MediaType f88014o = m81612d("audio", "*");

    /* JADX INFO: renamed from: p */
    public static final MediaType f88017p = m81612d("video", "*");

    /* JADX INFO: renamed from: q */
    public static final MediaType f88020q = m81612d("application", "*");

    /* JADX INFO: renamed from: r */
    public static final MediaType f88023r = m81612d("font", "*");

    /* JADX INFO: renamed from: s */
    public static final MediaType f88026s = m81613e("text", "cache-manifest");

    /* JADX INFO: renamed from: t */
    public static final MediaType f88029t = m81613e("text", "css");

    /* JADX INFO: renamed from: u */
    public static final MediaType f88032u = m81613e("text", "csv");

    /* JADX INFO: renamed from: v */
    public static final MediaType f88035v = m81613e("text", "html");

    /* JADX INFO: renamed from: w */
    public static final MediaType f88038w = m81613e("text", "calendar");

    /* JADX INFO: renamed from: x */
    public static final MediaType f88040x = m81613e("text", "plain");

    /* JADX INFO: renamed from: y */
    public static final MediaType f88042y = m81613e("text", "javascript");

    /* JADX INFO: renamed from: z */
    public static final MediaType f88044z = m81613e("text", "tab-separated-values");

    /* JADX INFO: renamed from: A */
    public static final MediaType f87926A = m81613e("text", "vcard");

    /* JADX INFO: renamed from: B */
    public static final MediaType f87928B = m81613e("text", "vnd.wap.wml");

    /* JADX INFO: renamed from: C */
    public static final MediaType f87930C = m81613e("text", "xml");

    /* JADX INFO: renamed from: D */
    public static final MediaType f87932D = m81613e("text", "vtt");

    /* JADX INFO: renamed from: E */
    public static final MediaType f87934E = m81612d("image", "bmp");

    /* JADX INFO: renamed from: F */
    public static final MediaType f87936F = m81612d("image", "x-canon-crw");

    /* JADX INFO: renamed from: G */
    public static final MediaType f87938G = m81612d("image", "gif");

    /* JADX INFO: renamed from: H */
    public static final MediaType f87940H = m81612d("image", "vnd.microsoft.icon");

    /* JADX INFO: renamed from: I */
    public static final MediaType f87942I = m81612d("image", "jpeg");

    /* JADX INFO: renamed from: J */
    public static final MediaType f87944J = m81612d("image", "png");

    /* JADX INFO: renamed from: K */
    public static final MediaType f87946K = m81612d("image", "vnd.adobe.photoshop");

    /* JADX INFO: renamed from: L */
    public static final MediaType f87948L = m81613e("image", "svg+xml");

    /* JADX INFO: renamed from: M */
    public static final MediaType f87950M = m81612d("image", "tiff");

    /* JADX INFO: renamed from: N */
    public static final MediaType f87952N = m81612d("image", "webp");

    /* JADX INFO: renamed from: O */
    public static final MediaType f87954O = m81612d("image", "heif");

    /* JADX INFO: renamed from: P */
    public static final MediaType f87956P = m81612d("image", "jp2");

    /* JADX INFO: renamed from: Q */
    public static final MediaType f87958Q = m81612d("audio", "mp4");

    /* JADX INFO: renamed from: R */
    public static final MediaType f87960R = m81612d("audio", "mpeg");

    /* JADX INFO: renamed from: S */
    public static final MediaType f87962S = m81612d("audio", "ogg");

    /* JADX INFO: renamed from: T */
    public static final MediaType f87964T = m81612d("audio", "webm");

    /* JADX INFO: renamed from: U */
    public static final MediaType f87966U = m81612d("audio", "l16");

    /* JADX INFO: renamed from: V */
    public static final MediaType f87968V = m81612d("audio", "l24");

    /* JADX INFO: renamed from: W */
    public static final MediaType f87970W = m81612d("audio", "basic");

    /* JADX INFO: renamed from: X */
    public static final MediaType f87972X = m81612d("audio", "aac");

    /* JADX INFO: renamed from: Y */
    public static final MediaType f87974Y = m81612d("audio", "vorbis");

    /* JADX INFO: renamed from: Z */
    public static final MediaType f87976Z = m81612d("audio", "x-ms-wma");

    /* JADX INFO: renamed from: a0 */
    public static final MediaType f87978a0 = m81612d("audio", "x-ms-wax");

    /* JADX INFO: renamed from: b0 */
    public static final MediaType f87980b0 = m81612d("audio", "vnd.rn-realaudio");

    /* JADX INFO: renamed from: c0 */
    public static final MediaType f87982c0 = m81612d("audio", "vnd.wave");

    /* JADX INFO: renamed from: d0 */
    public static final MediaType f87984d0 = m81612d("video", "mp4");

    /* JADX INFO: renamed from: e0 */
    public static final MediaType f87986e0 = m81612d("video", "mpeg");

    /* JADX INFO: renamed from: f0 */
    public static final MediaType f87988f0 = m81612d("video", "ogg");

    /* JADX INFO: renamed from: g0 */
    public static final MediaType f87991g0 = m81612d("video", "quicktime");

    /* JADX INFO: renamed from: h0 */
    public static final MediaType f87994h0 = m81612d("video", "webm");

    /* JADX INFO: renamed from: i0 */
    public static final MediaType f87997i0 = m81612d("video", "x-ms-wmv");

    /* JADX INFO: renamed from: j0 */
    public static final MediaType f88000j0 = m81612d("video", "x-flv");

    /* JADX INFO: renamed from: k0 */
    public static final MediaType f88003k0 = m81612d("video", "3gpp");

    /* JADX INFO: renamed from: l0 */
    public static final MediaType f88006l0 = m81612d("video", "3gpp2");

    /* JADX INFO: renamed from: m0 */
    public static final MediaType f88009m0 = m81613e("application", "xml");

    /* JADX INFO: renamed from: n0 */
    public static final MediaType f88012n0 = m81613e("application", "atom+xml");

    /* JADX INFO: renamed from: o0 */
    public static final MediaType f88015o0 = m81612d("application", "x-bzip2");

    /* JADX INFO: renamed from: p0 */
    public static final MediaType f88018p0 = m81613e("application", "dart");

    /* JADX INFO: renamed from: q0 */
    public static final MediaType f88021q0 = m81612d("application", "vnd.apple.pkpass");

    /* JADX INFO: renamed from: r0 */
    public static final MediaType f88024r0 = m81612d("application", "vnd.ms-fontobject");

    /* JADX INFO: renamed from: s0 */
    public static final MediaType f88027s0 = m81612d("application", "epub+zip");

    /* JADX INFO: renamed from: t0 */
    public static final MediaType f88030t0 = m81612d("application", "x-www-form-urlencoded");

    /* JADX INFO: renamed from: u0 */
    public static final MediaType f88033u0 = m81612d("application", "pkcs12");

    /* JADX INFO: renamed from: v0 */
    public static final MediaType f88036v0 = m81612d("application", BuildConfig.SDK_DEPENDENCY);

    /* JADX INFO: renamed from: w0 */
    public static final MediaType f88039w0 = m81612d("application", "geo+json");

    /* JADX INFO: renamed from: x0 */
    public static final MediaType f88041x0 = m81612d("application", "x-gzip");

    /* JADX INFO: renamed from: y0 */
    public static final MediaType f88043y0 = m81612d("application", "hal+json");

    /* JADX INFO: renamed from: z0 */
    public static final MediaType f88045z0 = m81613e("application", "javascript");

    /* JADX INFO: renamed from: A0 */
    public static final MediaType f87927A0 = m81612d("application", "jose");

    /* JADX INFO: renamed from: B0 */
    public static final MediaType f87929B0 = m81612d("application", "jose+json");

    /* JADX INFO: renamed from: C0 */
    public static final MediaType f87931C0 = m81613e("application", "json");

    /* JADX INFO: renamed from: D0 */
    public static final MediaType f87933D0 = m81613e("application", "manifest+json");

    /* JADX INFO: renamed from: E0 */
    public static final MediaType f87935E0 = m81612d("application", "vnd.google-earth.kml+xml");

    /* JADX INFO: renamed from: F0 */
    public static final MediaType f87937F0 = m81612d("application", "vnd.google-earth.kmz");

    /* JADX INFO: renamed from: G0 */
    public static final MediaType f87939G0 = m81612d("application", "mbox");

    /* JADX INFO: renamed from: H0 */
    public static final MediaType f87941H0 = m81612d("application", "x-apple-aspen-config");

    /* JADX INFO: renamed from: I0 */
    public static final MediaType f87943I0 = m81612d("application", "vnd.ms-excel");

    /* JADX INFO: renamed from: J0 */
    public static final MediaType f87945J0 = m81612d("application", "vnd.ms-outlook");

    /* JADX INFO: renamed from: K0 */
    public static final MediaType f87947K0 = m81612d("application", "vnd.ms-powerpoint");

    /* JADX INFO: renamed from: L0 */
    public static final MediaType f87949L0 = m81612d("application", "msword");

    /* JADX INFO: renamed from: M0 */
    public static final MediaType f87951M0 = m81612d("application", "dash+xml");

    /* JADX INFO: renamed from: N0 */
    public static final MediaType f87953N0 = m81612d("application", "wasm");

    /* JADX INFO: renamed from: O0 */
    public static final MediaType f87955O0 = m81612d("application", "x-nacl");

    /* JADX INFO: renamed from: P0 */
    public static final MediaType f87957P0 = m81612d("application", "x-pnacl");

    /* JADX INFO: renamed from: Q0 */
    public static final MediaType f87959Q0 = m81612d("application", "octet-stream");

    /* JADX INFO: renamed from: R0 */
    public static final MediaType f87961R0 = m81612d("application", "ogg");

    /* JADX INFO: renamed from: S0 */
    public static final MediaType f87963S0 = m81612d("application", "vnd.openxmlformats-officedocument.wordprocessingml.document");

    /* JADX INFO: renamed from: T0 */
    public static final MediaType f87965T0 = m81612d("application", "vnd.openxmlformats-officedocument.presentationml.presentation");

    /* JADX INFO: renamed from: U0 */
    public static final MediaType f87967U0 = m81612d("application", "vnd.openxmlformats-officedocument.spreadsheetml.sheet");

    /* JADX INFO: renamed from: V0 */
    public static final MediaType f87969V0 = m81612d("application", "vnd.oasis.opendocument.graphics");

    /* JADX INFO: renamed from: W0 */
    public static final MediaType f87971W0 = m81612d("application", "vnd.oasis.opendocument.presentation");

    /* JADX INFO: renamed from: X0 */
    public static final MediaType f87973X0 = m81612d("application", "vnd.oasis.opendocument.spreadsheet");

    /* JADX INFO: renamed from: Y0 */
    public static final MediaType f87975Y0 = m81612d("application", "vnd.oasis.opendocument.text");

    /* JADX INFO: renamed from: Z0 */
    public static final MediaType f87977Z0 = m81613e("application", "opensearchdescription+xml");

    /* JADX INFO: renamed from: a1 */
    public static final MediaType f87979a1 = m81612d("application", "pdf");

    /* JADX INFO: renamed from: b1 */
    public static final MediaType f87981b1 = m81612d("application", "postscript");

    /* JADX INFO: renamed from: c1 */
    public static final MediaType f87983c1 = m81612d("application", "protobuf");

    /* JADX INFO: renamed from: d1 */
    public static final MediaType f87985d1 = m81613e("application", "rdf+xml");

    /* JADX INFO: renamed from: e1 */
    public static final MediaType f87987e1 = m81613e("application", "rtf");

    /* JADX INFO: renamed from: f1 */
    public static final MediaType f87989f1 = m81612d("application", "font-sfnt");

    /* JADX INFO: renamed from: g1 */
    public static final MediaType f87992g1 = m81612d("application", "x-shockwave-flash");

    /* JADX INFO: renamed from: h1 */
    public static final MediaType f87995h1 = m81612d("application", "vnd.sketchup.skp");

    /* JADX INFO: renamed from: i1 */
    public static final MediaType f87998i1 = m81613e("application", "soap+xml");

    /* JADX INFO: renamed from: j1 */
    public static final MediaType f88001j1 = m81612d("application", "x-tar");

    /* JADX INFO: renamed from: k1 */
    public static final MediaType f88004k1 = m81612d("application", "font-woff");

    /* JADX INFO: renamed from: l1 */
    public static final MediaType f88007l1 = m81612d("application", "font-woff2");

    /* JADX INFO: renamed from: m1 */
    public static final MediaType f88010m1 = m81613e("application", "xhtml+xml");

    /* JADX INFO: renamed from: n1 */
    public static final MediaType f88013n1 = m81613e("application", "xrd+xml");

    /* JADX INFO: renamed from: o1 */
    public static final MediaType f88016o1 = m81612d("application", "zip");

    /* JADX INFO: renamed from: p1 */
    public static final MediaType f88019p1 = m81612d("font", "collection");

    /* JADX INFO: renamed from: q1 */
    public static final MediaType f88022q1 = m81612d("font", "otf");

    /* JADX INFO: renamed from: r1 */
    public static final MediaType f88025r1 = m81612d("font", "sfnt");

    /* JADX INFO: renamed from: s1 */
    public static final MediaType f88028s1 = m81612d("font", "ttf");

    /* JADX INFO: renamed from: t1 */
    public static final MediaType f88031t1 = m81612d("font", "woff");

    /* JADX INFO: renamed from: u1 */
    public static final MediaType f88034u1 = m81612d("font", "woff2");

    /* JADX INFO: renamed from: v1 */
    private static final Joiner.MapJoiner f88037v1 = Joiner.m79244i("; ").mo79253l(C14170v8.i.f104242b);

    /* JADX INFO: loaded from: classes13.dex */
    private static final class Tokenizer {
    }

    private MediaType(String str, String str2, ImmutableListMultimap immutableListMultimap) {
        this.f88046a = str;
        this.f88047b = str2;
        this.f88048c = immutableListMultimap;
    }

    /* JADX INFO: renamed from: b */
    private static MediaType m81610b(MediaType mediaType) {
        f88002k.put(mediaType, mediaType);
        return mediaType;
    }

    /* JADX INFO: renamed from: c */
    private String m81611c() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f88046a);
        sb.append('/');
        sb.append(this.f88047b);
        if (!this.f88048c.isEmpty()) {
            sb.append("; ");
            f88037v1.m79255b(sb, Multimaps.m80806f(this.f88048c, new Function() { // from class: com.google.common.net.a
                @Override // com.google.common.base.Function
                public final Object apply(Object obj) {
                    return MediaType.m81615g((String) obj);
                }
            }).mo79632b());
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: d */
    private static MediaType m81612d(String str, String str2) {
        MediaType mediaTypeM81610b = m81610b(new MediaType(str, str2, ImmutableListMultimap.m80223D()));
        mediaTypeM81610b.f88051f = Optional.m79274a();
        return mediaTypeM81610b;
    }

    /* JADX INFO: renamed from: e */
    private static MediaType m81613e(String str, String str2) {
        MediaType mediaTypeM81610b = m81610b(new MediaType(str, str2, f87990g));
        mediaTypeM81610b.f88051f = Optional.m79275d(Charsets.f85968c);
        return mediaTypeM81610b;
    }

    /* JADX INFO: renamed from: f */
    private static String m81614f(String str) {
        StringBuilder sb = new StringBuilder(str.length() + 16);
        sb.append('\"');
        for (int i3 = 0; i3 < str.length(); i3++) {
            char cCharAt = str.charAt(i3);
            if (cCharAt == '\r' || cCharAt == '\\' || cCharAt == '\"') {
                sb.append('\\');
            }
            sb.append(cCharAt);
        }
        sb.append('\"');
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static /* synthetic */ String m81615g(String str) {
        return (!f87993h.mo79203p(str) || str.isEmpty()) ? m81614f(str) : str;
    }

    /* JADX INFO: renamed from: h */
    private Map m81616h() {
        return Maps.m80676R(this.f88048c.mo79621x(), new Function() { // from class: com.google.common.net.b
            @Override // com.google.common.base.Function
            public final Object apply(Object obj) {
                return ImmutableMultiset.m80266m((Collection) obj);
            }
        });
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof MediaType)) {
            return false;
        }
        MediaType mediaType = (MediaType) obj;
        return this.f88046a.equals(mediaType.f88046a) && this.f88047b.equals(mediaType.f88047b) && m81616h().equals(mediaType.m81616h());
    }

    public int hashCode() {
        int i3 = this.f88050e;
        if (i3 != 0) {
            return i3;
        }
        int iM79273b = Objects.m79273b(this.f88046a, this.f88047b, m81616h());
        this.f88050e = iM79273b;
        return iM79273b;
    }

    public String toString() {
        String str = this.f88049d;
        if (str != null) {
            return str;
        }
        String strM81611c = m81611c();
        this.f88049d = strM81611c;
        return strM81611c;
    }
}
