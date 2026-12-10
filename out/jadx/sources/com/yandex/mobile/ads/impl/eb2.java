package com.yandex.mobile.ads.impl;

import android.util.Base64;
import androidx.annotation.Nullable;
import com.json.C14170v8;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.PsExtractor;
import com.monetization.ads.exo.metadata.Metadata;
import com.monetization.ads.exo.metadata.flac.PictureFrame;
import com.monetization.ads.exo.metadata.vorbis.VorbisComment;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes11.dex */
public final class eb2 {

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.eb2$a */
    /* JADX INFO: loaded from: classes7.dex */
    public static final class C21533a {

        /* JADX INFO: renamed from: a */
        public final String[] f151883a;

        public C21533a(String[] strArr) {
            this.f151883a = strArr;
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.eb2$b */
    /* JADX INFO: loaded from: classes10.dex */
    public static final class C21534b {

        /* JADX INFO: renamed from: a */
        public final boolean f151884a;

        public C21534b(boolean z2) {
            this.f151884a = z2;
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.eb2$c */
    /* JADX INFO: loaded from: classes7.dex */
    public static final class C21535c {

        /* JADX INFO: renamed from: a */
        public final int f151885a;

        /* JADX INFO: renamed from: b */
        public final int f151886b;

        /* JADX INFO: renamed from: c */
        public final int f151887c;

        /* JADX INFO: renamed from: d */
        public final int f151888d;

        /* JADX INFO: renamed from: e */
        public final int f151889e;

        /* JADX INFO: renamed from: f */
        public final int f151890f;

        /* JADX INFO: renamed from: g */
        public final byte[] f151891g;

        public C21535c(int i3, int i4, int i5, int i6, int i7, int i8, byte[] bArr) {
            this.f151885a = i3;
            this.f151886b = i4;
            this.f151887c = i5;
            this.f151888d = i6;
            this.f151889e = i7;
            this.f151890f = i8;
            this.f151891g = bArr;
        }
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public static Metadata m135749a(List<String> list) {
        ArrayList arrayList = new ArrayList();
        for (int i3 = 0; i3 < list.size(); i3++) {
            String str = list.get(i3);
            int i4 = u12.f159069a;
            String[] strArrSplit = str.split(C14170v8.i.f104242b, 2);
            if (strArrSplit.length != 2) {
                oo0.m139506d("VorbisUtil", "Failed to parse Vorbis comment: ".concat(str));
            } else if (strArrSplit[0].equals("METADATA_BLOCK_PICTURE")) {
                try {
                    ca1 ca1Var = new ca1(Base64.decode(strArrSplit[1], 0));
                    int iM134770h = ca1Var.m134770h();
                    String strM134754a = ca1Var.m134754a(ca1Var.m134770h(), C21557em.f152017a);
                    String strM134754a2 = ca1Var.m134754a(ca1Var.m134770h(), C21557em.f152019c);
                    int iM134770h2 = ca1Var.m134770h();
                    int iM134770h3 = ca1Var.m134770h();
                    int iM134770h4 = ca1Var.m134770h();
                    int iM134770h5 = ca1Var.m134770h();
                    int iM134770h6 = ca1Var.m134770h();
                    byte[] bArr = new byte[iM134770h6];
                    ca1Var.m134758a(bArr, 0, iM134770h6);
                    arrayList.add(new PictureFrame(iM134770h, strM134754a, strM134754a2, iM134770h2, iM134770h3, iM134770h4, iM134770h5, bArr));
                } catch (RuntimeException e3) {
                    oo0.m139504b("VorbisUtil", "Failed to parse vorbis picture", e3);
                }
            } else {
                arrayList.add(new VorbisComment(strArrSplit[0], strArrSplit[1]));
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new Metadata(arrayList);
    }

    /* JADX INFO: renamed from: a */
    public static C21533a m135750a(ca1 ca1Var, boolean z2, boolean z3) throws ga1 {
        if (z2) {
            m135752a(3, ca1Var, false);
        }
        ca1Var.m134754a((int) ca1Var.m134776n(), C21557em.f152019c);
        long jM134776n = ca1Var.m134776n();
        String[] strArr = new String[(int) jM134776n];
        for (int i3 = 0; i3 < jM134776n; i3++) {
            strArr[i3] = ca1Var.m134754a((int) ca1Var.m134776n(), C21557em.f152019c);
        }
        if (z3 && (ca1Var.m134782t() & 1) == 0) {
            throw ga1.m136630a("framing bit expected to be set", (Exception) null);
        }
        return new C21533a(strArr);
    }

    /* JADX INFO: renamed from: a */
    public static C21535c m135751a(ca1 ca1Var) throws ga1 {
        m135752a(1, ca1Var, false);
        int iM134773k = ca1Var.m134773k();
        if (iM134773k < 0) {
            throw new IllegalStateException(C22550uc.m141386a("Top bit not zero: ", iM134773k));
        }
        int iM134782t = ca1Var.m134782t();
        int iM134773k2 = ca1Var.m134773k();
        if (iM134773k2 < 0) {
            throw new IllegalStateException(C22550uc.m141386a("Top bit not zero: ", iM134773k2));
        }
        int iM134773k3 = ca1Var.m134773k();
        int i3 = iM134773k3 <= 0 ? -1 : iM134773k3;
        int iM134773k4 = ca1Var.m134773k();
        int i4 = iM134773k4 <= 0 ? -1 : iM134773k4;
        ca1Var.m134773k();
        int iM134782t2 = ca1Var.m134782t();
        int iPow = (int) Math.pow(2.0d, iM134782t2 & 15);
        int iPow2 = (int) Math.pow(2.0d, (iM134782t2 & PsExtractor.VIDEO_STREAM_MASK) >> 4);
        ca1Var.m134782t();
        return new C21535c(iM134782t, iM134773k2, i3, i4, iPow, iPow2, Arrays.copyOf(ca1Var.m134762c(), ca1Var.m134765e()));
    }

    /* JADX INFO: renamed from: a */
    public static boolean m135752a(int i3, ca1 ca1Var, boolean z2) throws ga1 {
        if (ca1Var.m134753a() < 7) {
            if (z2) {
                return false;
            }
            throw ga1.m136630a("too short header: " + ca1Var.m134753a(), (Exception) null);
        }
        if (ca1Var.m134782t() != i3) {
            if (z2) {
                return false;
            }
            throw ga1.m136630a("expected header type " + Integer.toHexString(i3), (Exception) null);
        }
        if (ca1Var.m134782t() == 118 && ca1Var.m134782t() == 111 && ca1Var.m134782t() == 114 && ca1Var.m134782t() == 98 && ca1Var.m134782t() == 105 && ca1Var.m134782t() == 115) {
            return true;
        }
        if (z2) {
            return false;
        }
        throw ga1.m136630a("expected characters 'vorbis'", (Exception) null);
    }
}
