package androidx.media3.exoplayer.hls.playlist;

import android.net.Uri;
import androidx.media3.common.Format;
import androidx.media3.common.StreamKey;
import androidx.media3.common.util.UnstableApi;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes11.dex */
@UnstableApi
public final class HlsMultivariantPlaylist extends HlsPlaylist {

    /* JADX INFO: renamed from: n */
    public static final HlsMultivariantPlaylist f41995n = new HlsMultivariantPlaylist("", Collections.emptyList(), Collections.emptyList(), Collections.emptyList(), Collections.emptyList(), Collections.emptyList(), Collections.emptyList(), null, Collections.emptyList(), false, Collections.emptyMap(), Collections.emptyList());

    /* JADX INFO: renamed from: d */
    public final List f41996d;

    /* JADX INFO: renamed from: e */
    public final List f41997e;

    /* JADX INFO: renamed from: f */
    public final List f41998f;

    /* JADX INFO: renamed from: g */
    public final List f41999g;

    /* JADX INFO: renamed from: h */
    public final List f42000h;

    /* JADX INFO: renamed from: i */
    public final List f42001i;

    /* JADX INFO: renamed from: j */
    public final Format f42002j;

    /* JADX INFO: renamed from: k */
    public final List f42003k;

    /* JADX INFO: renamed from: l */
    public final Map f42004l;

    /* JADX INFO: renamed from: m */
    public final List f42005m;

    /* JADX INFO: loaded from: classes10.dex */
    public static final class Rendition {

        /* JADX INFO: renamed from: a */
        public final Uri f42006a;

        /* JADX INFO: renamed from: b */
        public final Format f42007b;

        /* JADX INFO: renamed from: c */
        public final String f42008c;

        /* JADX INFO: renamed from: d */
        public final String f42009d;

        public Rendition(Uri uri, Format format, String str, String str2) {
            this.f42006a = uri;
            this.f42007b = format;
            this.f42008c = str;
            this.f42009d = str2;
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    public static final class Variant {

        /* JADX INFO: renamed from: a */
        public final Uri f42010a;

        /* JADX INFO: renamed from: b */
        public final Format f42011b;

        /* JADX INFO: renamed from: c */
        public final String f42012c;

        /* JADX INFO: renamed from: d */
        public final String f42013d;

        /* JADX INFO: renamed from: e */
        public final String f42014e;

        /* JADX INFO: renamed from: f */
        public final String f42015f;

        public Variant(Uri uri, Format format, String str, String str2, String str3, String str4) {
            this.f42010a = uri;
            this.f42011b = format;
            this.f42012c = str;
            this.f42013d = str2;
            this.f42014e = str3;
            this.f42015f = str4;
        }

        /* JADX INFO: renamed from: b */
        public static Variant m35334b(Uri uri) {
            return new Variant(uri, new Format.Builder().m31897W("0").m31888N(MimeTypes.APPLICATION_M3U8).m31882H(), null, null, null, null);
        }

        /* JADX INFO: renamed from: a */
        public Variant m35335a(Format format) {
            return new Variant(this.f42010a, format, this.f42012c, this.f42013d, this.f42014e, this.f42015f);
        }
    }

    public HlsMultivariantPlaylist(String str, List list, List list2, List list3, List list4, List list5, List list6, Format format, List list7, boolean z2, Map map, List list8) {
        super(str, list, z2);
        this.f41996d = Collections.unmodifiableList(m35332e(list2, list3, list4, list5, list6));
        this.f41997e = Collections.unmodifiableList(list2);
        this.f41998f = Collections.unmodifiableList(list3);
        this.f41999g = Collections.unmodifiableList(list4);
        this.f42000h = Collections.unmodifiableList(list5);
        this.f42001i = Collections.unmodifiableList(list6);
        this.f42002j = format;
        this.f42003k = list7 != null ? Collections.unmodifiableList(list7) : null;
        this.f42004l = Collections.unmodifiableMap(map);
        this.f42005m = Collections.unmodifiableList(list8);
    }

    /* JADX INFO: renamed from: a */
    private static void m35329a(List list, List list2) {
        for (int i3 = 0; i3 < list.size(); i3++) {
            Uri uri = ((Rendition) list.get(i3)).f42006a;
            if (uri != null && !list2.contains(uri)) {
                list2.add(uri);
            }
        }
    }

    /* JADX INFO: renamed from: c */
    private static List m35330c(List list, int i3, List list2) {
        ArrayList arrayList = new ArrayList(list2.size());
        for (int i4 = 0; i4 < list.size(); i4++) {
            Object obj = list.get(i4);
            for (int i5 = 0; i5 < list2.size(); i5++) {
                StreamKey streamKey = (StreamKey) list2.get(i5);
                if (streamKey.f39453c == i3 && streamKey.f39454d == i4) {
                    arrayList.add(obj);
                    break;
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: d */
    public static HlsMultivariantPlaylist m35331d(String str) {
        return new HlsMultivariantPlaylist("", Collections.emptyList(), Collections.singletonList(Variant.m35334b(Uri.parse(str))), Collections.emptyList(), Collections.emptyList(), Collections.emptyList(), Collections.emptyList(), null, null, false, Collections.emptyMap(), Collections.emptyList());
    }

    /* JADX INFO: renamed from: e */
    private static List m35332e(List list, List list2, List list3, List list4, List list5) {
        ArrayList arrayList = new ArrayList();
        for (int i3 = 0; i3 < list.size(); i3++) {
            Uri uri = ((Variant) list.get(i3)).f42010a;
            if (!arrayList.contains(uri)) {
                arrayList.add(uri);
            }
        }
        m35329a(list2, arrayList);
        m35329a(list3, arrayList);
        m35329a(list4, arrayList);
        m35329a(list5, arrayList);
        return arrayList;
    }

    @Override // androidx.media3.exoplayer.offline.FilterableManifest
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public HlsMultivariantPlaylist copy(List list) {
        return new HlsMultivariantPlaylist(this.f42016a, this.f42017b, m35330c(this.f41997e, 0, list), Collections.emptyList(), m35330c(this.f41999g, 1, list), m35330c(this.f42000h, 2, list), Collections.emptyList(), this.f42002j, this.f42003k, this.f42018c, this.f42004l, this.f42005m);
    }
}
