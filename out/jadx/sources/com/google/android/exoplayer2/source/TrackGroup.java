package com.google.android.exoplayer2.source;

import android.os.Bundle;
import android.os.Parcelable;
import com.google.android.exoplayer2.Bundleable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.BundleableUtil;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.util.Util;
import com.google.common.collect.ImmutableList;
import com.json.mediationsdk.logger.IronSourceError;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.util.ArrayList;
import java.util.Arrays;
import okhttp3.internal.http2.Http2;

/* JADX INFO: loaded from: classes6.dex */
@Deprecated
public final class TrackGroup implements Bundleable {

    /* JADX INFO: renamed from: h */
    private static final String f77293h = Util.m74051q0(0);

    /* JADX INFO: renamed from: i */
    private static final String f77294i = Util.m74051q0(1);

    /* JADX INFO: renamed from: j */
    public static final Bundleable.Creator f77295j = new Bundleable.Creator() { // from class: com.google.android.exoplayer2.source.y
        @Override // com.google.android.exoplayer2.Bundleable.Creator
        public final Bundleable fromBundle(Bundle bundle) {
            return TrackGroup.m71026e(bundle);
        }
    };

    /* JADX INFO: renamed from: b */
    public final int f77296b;

    /* JADX INFO: renamed from: c */
    public final String f77297c;

    /* JADX INFO: renamed from: d */
    public final int f77298d;

    /* JADX INFO: renamed from: f */
    private final Format[] f77299f;

    /* JADX INFO: renamed from: g */
    private int f77300g;

    public TrackGroup(String str, Format... formatArr) {
        Assertions.m73582a(formatArr.length > 0);
        this.f77297c = str;
        this.f77299f = formatArr;
        this.f77296b = formatArr.length;
        int iM73774k = MimeTypes.m73774k(formatArr[0].f73597n);
        this.f77298d = iM73774k == -1 ? MimeTypes.m73774k(formatArr[0].f73596m) : iM73774k;
        m71030i();
    }

    public TrackGroup(Format... formatArr) {
        this("", formatArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static /* synthetic */ TrackGroup m71026e(Bundle bundle) {
        ArrayList parcelableArrayList = bundle.getParcelableArrayList(f77293h);
        return new TrackGroup(bundle.getString(f77294i, ""), (Format[]) (parcelableArrayList == null ? ImmutableList.m80208z() : BundleableUtil.m73605d(Format.f73575r0, parcelableArrayList)).toArray(new Format[0]));
    }

    /* JADX INFO: renamed from: f */
    private static void m71027f(String str, String str2, String str3, int i3) {
        Log.m73737d("TrackGroup", "", new IllegalStateException("Different " + str + " combined in one TrackGroup: '" + str2 + "' (track 0) and '" + str3 + "' (track " + i3 + ")"));
    }

    /* JADX INFO: renamed from: g */
    private static String m71028g(String str) {
        return (str == null || str.equals(C16907C.LANGUAGE_UNDETERMINED)) ? "" : str;
    }

    /* JADX INFO: renamed from: h */
    private static int m71029h(int i3) {
        return i3 | Http2.INITIAL_MAX_FRAME_SIZE;
    }

    /* JADX INFO: renamed from: i */
    private void m71030i() {
        String strM71028g = m71028g(this.f77299f[0].f73588d);
        int iM71029h = m71029h(this.f77299f[0].f73590g);
        int i3 = 1;
        while (true) {
            Format[] formatArr = this.f77299f;
            if (i3 >= formatArr.length) {
                return;
            }
            if (!strM71028g.equals(m71028g(formatArr[i3].f73588d))) {
                Format[] formatArr2 = this.f77299f;
                m71027f("languages", formatArr2[0].f73588d, formatArr2[i3].f73588d, i3);
                return;
            } else {
                if (iM71029h != m71029h(this.f77299f[i3].f73590g)) {
                    m71027f("role flags", Integer.toBinaryString(this.f77299f[0].f73590g), Integer.toBinaryString(this.f77299f[i3].f73590g), i3);
                    return;
                }
                i3++;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public TrackGroup m71031b(String str) {
        return new TrackGroup(str, this.f77299f);
    }

    /* JADX INFO: renamed from: c */
    public Format m71032c(int i3) {
        return this.f77299f[i3];
    }

    /* JADX INFO: renamed from: d */
    public int m71033d(Format format) {
        int i3 = 0;
        while (true) {
            Format[] formatArr = this.f77299f;
            if (i3 >= formatArr.length) {
                return -1;
            }
            if (format == formatArr[i3]) {
                return i3;
            }
            i3++;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || TrackGroup.class != obj.getClass()) {
            return false;
        }
        TrackGroup trackGroup = (TrackGroup) obj;
        return this.f77297c.equals(trackGroup.f77297c) && Arrays.equals(this.f77299f, trackGroup.f77299f);
    }

    public int hashCode() {
        if (this.f77300g == 0) {
            this.f77300g = ((IronSourceError.ERROR_NON_EXISTENT_INSTANCE + this.f77297c.hashCode()) * 31) + Arrays.hashCode(this.f77299f);
        }
        return this.f77300g;
    }

    @Override // com.google.android.exoplayer2.Bundleable
    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>(this.f77299f.length);
        for (Format format : this.f77299f) {
            arrayList.add(format.m67574i(true));
        }
        bundle.putParcelableArrayList(f77293h, arrayList);
        bundle.putString(f77294i, this.f77297c);
        return bundle;
    }
}
