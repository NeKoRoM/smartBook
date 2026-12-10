package com.google.android.exoplayer2.source.hls.playlist;

import android.net.Uri;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.offline.StreamKey;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
@Deprecated
public final class HlsMultivariantPlaylist extends HlsPlaylist {

    /* JADX INFO: renamed from: n */
    public static final HlsMultivariantPlaylist f78093n = new HlsMultivariantPlaylist("", Collections.emptyList(), Collections.emptyList(), Collections.emptyList(), Collections.emptyList(), Collections.emptyList(), Collections.emptyList(), null, Collections.emptyList(), false, Collections.emptyMap(), Collections.emptyList());

    /* JADX INFO: renamed from: d */
    public final List f78094d;

    /* JADX INFO: renamed from: e */
    public final List f78095e;

    /* JADX INFO: renamed from: f */
    public final List f78096f;

    /* JADX INFO: renamed from: g */
    public final List f78097g;

    /* JADX INFO: renamed from: h */
    public final List f78098h;

    /* JADX INFO: renamed from: i */
    public final List f78099i;

    /* JADX INFO: renamed from: j */
    public final Format f78100j;

    /* JADX INFO: renamed from: k */
    public final List f78101k;

    /* JADX INFO: renamed from: l */
    public final Map f78102l;

    /* JADX INFO: renamed from: m */
    public final List f78103m;

    /* JADX INFO: loaded from: classes9.dex */
    public static final class Rendition {

        /* JADX INFO: renamed from: a */
        public final Uri f78104a;

        /* JADX INFO: renamed from: b */
        public final Format f78105b;

        /* JADX INFO: renamed from: c */
        public final String f78106c;

        /* JADX INFO: renamed from: d */
        public final String f78107d;

        public Rendition(Uri uri, Format format, String str, String str2) {
            this.f78104a = uri;
            this.f78105b = format;
            this.f78106c = str;
            this.f78107d = str2;
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    public static final class Variant {

        /* JADX INFO: renamed from: a */
        public final Uri f78108a;

        /* JADX INFO: renamed from: b */
        public final Format f78109b;

        /* JADX INFO: renamed from: c */
        public final String f78110c;

        /* JADX INFO: renamed from: d */
        public final String f78111d;

        /* JADX INFO: renamed from: e */
        public final String f78112e;

        /* JADX INFO: renamed from: f */
        public final String f78113f;

        public Variant(Uri uri, Format format, String str, String str2, String str3, String str4) {
            this.f78108a = uri;
            this.f78109b = format;
            this.f78110c = str;
            this.f78111d = str2;
            this.f78112e = str3;
            this.f78113f = str4;
        }

        /* JADX INFO: renamed from: b */
        public static Variant m71739b(Uri uri) {
            return new Variant(uri, new Format.Builder().m67622U("0").m67614M(MimeTypes.APPLICATION_M3U8).m67608G(), null, null, null, null);
        }

        /* JADX INFO: renamed from: a */
        public Variant m71740a(Format format) {
            return new Variant(this.f78108a, format, this.f78110c, this.f78111d, this.f78112e, this.f78113f);
        }
    }

    public HlsMultivariantPlaylist(String str, List list, List list2, List list3, List list4, List list5, List list6, Format format, List list7, boolean z2, Map map, List list8) {
        super(str, list, z2);
        this.f78094d = Collections.unmodifiableList(m71737e(list2, list3, list4, list5, list6));
        this.f78095e = Collections.unmodifiableList(list2);
        this.f78096f = Collections.unmodifiableList(list3);
        this.f78097g = Collections.unmodifiableList(list4);
        this.f78098h = Collections.unmodifiableList(list5);
        this.f78099i = Collections.unmodifiableList(list6);
        this.f78100j = format;
        this.f78101k = list7 != null ? Collections.unmodifiableList(list7) : null;
        this.f78102l = Collections.unmodifiableMap(map);
        this.f78103m = Collections.unmodifiableList(list8);
    }

    /* JADX INFO: renamed from: a */
    private static void m71734a(List list, List list2) {
        for (int i3 = 0; i3 < list.size(); i3++) {
            Uri uri = ((Rendition) list.get(i3)).f78104a;
            if (uri != null && !list2.contains(uri)) {
                list2.add(uri);
            }
        }
    }

    /* JADX INFO: renamed from: c */
    private static List m71735c(List list, int i3, List list2) {
        ArrayList arrayList = new ArrayList(list2.size());
        for (int i4 = 0; i4 < list.size(); i4++) {
            Object obj = list.get(i4);
            for (int i5 = 0; i5 < list2.size(); i5++) {
                StreamKey streamKey = (StreamKey) list2.get(i5);
                if (streamKey.f76844c == i3 && streamKey.f76845d == i4) {
                    arrayList.add(obj);
                    break;
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: d */
    public static HlsMultivariantPlaylist m71736d(String str) {
        return new HlsMultivariantPlaylist("", Collections.emptyList(), Collections.singletonList(Variant.m71739b(Uri.parse(str))), Collections.emptyList(), Collections.emptyList(), Collections.emptyList(), Collections.emptyList(), null, null, false, Collections.emptyMap(), Collections.emptyList());
    }

    /* JADX INFO: renamed from: e */
    private static List m71737e(List list, List list2, List list3, List list4, List list5) {
        ArrayList arrayList = new ArrayList();
        for (int i3 = 0; i3 < list.size(); i3++) {
            Uri uri = ((Variant) list.get(i3)).f78108a;
            if (!arrayList.contains(uri)) {
                arrayList.add(uri);
            }
        }
        m71734a(list2, arrayList);
        m71734a(list3, arrayList);
        m71734a(list4, arrayList);
        m71734a(list5, arrayList);
        return arrayList;
    }

    @Override // com.google.android.exoplayer2.offline.FilterableManifest
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public HlsMultivariantPlaylist copy(List list) {
        return new HlsMultivariantPlaylist(this.f78114a, this.f78115b, m71735c(this.f78095e, 0, list), Collections.emptyList(), m71735c(this.f78097g, 1, list), m71735c(this.f78098h, 2, list), Collections.emptyList(), this.f78100j, this.f78101k, this.f78116c, this.f78102l, this.f78103m);
    }
}
