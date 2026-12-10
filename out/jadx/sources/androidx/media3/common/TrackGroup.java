package androidx.media3.common;

import android.os.Bundle;
import android.os.Parcelable;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.BundleableUtil;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Util;
import com.google.common.collect.ImmutableList;
import com.json.mediationsdk.logger.IronSourceError;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.util.ArrayList;
import java.util.Arrays;
import okhttp3.internal.http2.Http2;

/* JADX INFO: loaded from: classes5.dex */
public final class TrackGroup implements Bundleable {

    /* JADX INFO: renamed from: h */
    private static final String f39520h = Util.m33029t0(0);

    /* JADX INFO: renamed from: i */
    private static final String f39521i = Util.m33029t0(1);

    /* JADX INFO: renamed from: j */
    public static final Bundleable.Creator f39522j = new Bundleable.Creator() { // from class: androidx.media3.common.y1
        @Override // androidx.media3.common.Bundleable.Creator
        public final Bundleable fromBundle(Bundle bundle) {
            return TrackGroup.m32398e(bundle);
        }
    };

    /* JADX INFO: renamed from: b */
    public final int f39523b;

    /* JADX INFO: renamed from: c */
    public final String f39524c;

    /* JADX INFO: renamed from: d */
    public final int f39525d;

    /* JADX INFO: renamed from: f */
    private final Format[] f39526f;

    /* JADX INFO: renamed from: g */
    private int f39527g;

    public TrackGroup(String str, Format... formatArr) {
        Assertions.m32640a(formatArr.length > 0);
        this.f39524c = str;
        this.f39526f = formatArr;
        this.f39523b = formatArr.length;
        int iM32123k = MimeTypes.m32123k(formatArr[0].f38947n);
        this.f39525d = iM32123k == -1 ? MimeTypes.m32123k(formatArr[0].f38946m) : iM32123k;
        m32402i();
    }

    public TrackGroup(Format... formatArr) {
        this("", formatArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static /* synthetic */ TrackGroup m32398e(Bundle bundle) {
        ArrayList parcelableArrayList = bundle.getParcelableArrayList(f39520h);
        return new TrackGroup(bundle.getString(f39521i, ""), (Format[]) (parcelableArrayList == null ? ImmutableList.m80208z() : BundleableUtil.m32663d(Format.f38924s0, parcelableArrayList)).toArray(new Format[0]));
    }

    /* JADX INFO: renamed from: f */
    private static void m32399f(String str, String str2, String str3, int i3) {
        Log.m32762d("TrackGroup", "", new IllegalStateException("Different " + str + " combined in one TrackGroup: '" + str2 + "' (track 0) and '" + str3 + "' (track " + i3 + ")"));
    }

    /* JADX INFO: renamed from: g */
    private static String m32400g(String str) {
        return (str == null || str.equals(C16907C.LANGUAGE_UNDETERMINED)) ? "" : str;
    }

    /* JADX INFO: renamed from: h */
    private static int m32401h(int i3) {
        return i3 | Http2.INITIAL_MAX_FRAME_SIZE;
    }

    /* JADX INFO: renamed from: i */
    private void m32402i() {
        String strM32400g = m32400g(this.f39526f[0].f38938d);
        int iM32401h = m32401h(this.f39526f[0].f38940g);
        int i3 = 1;
        while (true) {
            Format[] formatArr = this.f39526f;
            if (i3 >= formatArr.length) {
                return;
            }
            if (!strM32400g.equals(m32400g(formatArr[i3].f38938d))) {
                Format[] formatArr2 = this.f39526f;
                m32399f("languages", formatArr2[0].f38938d, formatArr2[i3].f38938d, i3);
                return;
            } else {
                if (iM32401h != m32401h(this.f39526f[i3].f38940g)) {
                    m32399f("role flags", Integer.toBinaryString(this.f39526f[0].f38940g), Integer.toBinaryString(this.f39526f[i3].f38940g), i3);
                    return;
                }
                i3++;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public TrackGroup m32403b(String str) {
        return new TrackGroup(str, this.f39526f);
    }

    /* JADX INFO: renamed from: c */
    public Format m32404c(int i3) {
        return this.f39526f[i3];
    }

    /* JADX INFO: renamed from: d */
    public int m32405d(Format format) {
        int i3 = 0;
        while (true) {
            Format[] formatArr = this.f39526f;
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
        return this.f39524c.equals(trackGroup.f39524c) && Arrays.equals(this.f39526f, trackGroup.f39526f);
    }

    public int hashCode() {
        if (this.f39527g == 0) {
            this.f39527g = ((IronSourceError.ERROR_NON_EXISTENT_INSTANCE + this.f39524c.hashCode()) * 31) + Arrays.hashCode(this.f39526f);
        }
        return this.f39527g;
    }

    @Override // androidx.media3.common.Bundleable
    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>(this.f39526f.length);
        for (Format format : this.f39526f) {
            arrayList.add(format.m31847i(true));
        }
        bundle.putParcelableArrayList(f39520h, arrayList);
        bundle.putString(f39521i, this.f39524c);
        return bundle;
    }
}
