package com.bytedance.sdk.openadsdk.p148EH;

import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.applovin.exoplayer2.common.base.Ascii;
import com.bytedance.sdk.component.utils.YoT;
import com.json.C13467f5;
import com.mbridge.msdk.playercommon.exoplayer2.source.chunk.ChunkedTrackBlacklistUtil;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes11.dex */
public class YFl implements Comparable<YFl> {
    private int DSW;

    /* JADX INFO: renamed from: Sg */
    private final String f65212Sg;
    private long pDU;

    /* JADX INFO: renamed from: tN */
    private int f65215tN;

    /* JADX INFO: renamed from: wN */
    private int f65217wN;
    private final ArrayList<Long> YFl = new ArrayList<>();
    private final ArrayList<Long> AlY = new ArrayList<>();

    /* JADX INFO: renamed from: vc */
    private final ArrayList<Long> f65216vc = new ArrayList<>();
    private final ArrayList<Long> qsH = new ArrayList<>();
    private final HashMap<String, C6265Sg> NjR = new HashMap<>();

    /* JADX INFO: renamed from: nc */
    private int f65214nc = 0;

    /* JADX INFO: renamed from: eT */
    private int f65213eT = 0;
    private final HashMap<String, C6265Sg> YoT = new HashMap<>();

    /* JADX INFO: renamed from: GA */
    private int f65211GA = 0;

    /* JADX INFO: renamed from: EH */
    private final ArrayList<String> f65210EH = new ArrayList<>();

    public YFl(String str) {
        this.f65212Sg = str;
    }

    /* JADX WARN: Code duplicated, block: B:43:0x0109 A[PHI: r10 r14
      0x0109: PHI (r10v3 int) = (r10v2 int), (r10v5 int), (r10v5 int) binds: [B:34:0x00e8, B:39:0x00fc, B:41:0x0101] A[DONT_GENERATE, DONT_INLINE]
      0x0109: PHI (r14v2 long) = (r14v1 long), (r14v4 long), (r14v4 long) binds: [B:34:0x00e8, B:39:0x00fc, B:41:0x0101] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: Sg */
    private void m57973Sg(@NonNull JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        int i3;
        int i4;
        int i5;
        long j3;
        HashSet hashSet;
        HashSet hashSet2;
        HashSet hashSet3;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        HashSet hashSet4 = new HashSet();
        HashSet hashSet5 = new HashSet();
        int[] iArrYoT = com.bytedance.sdk.openadsdk.p189vc.YFl.YFl().YoT();
        long j4 = ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS;
        if (iArrYoT != null) {
            int i6 = 0;
            while (i6 < iArrYoT.length) {
                int i7 = iArrYoT[i6];
                long j5 = jElapsedRealtime - (((long) i7) * j4);
                Iterator<String> it = this.YoT.keySet().iterator();
                long j6 = 0;
                while (it.hasNext()) {
                    String next = it.next();
                    Iterator<String> it2 = it;
                    C6265Sg c6265Sg = this.YoT.get(next);
                    if (c6265Sg != null) {
                        long jYFl = c6265Sg.YFl(j5, jElapsedRealtime);
                        j6 += jYFl;
                        if (jYFl <= 0 && i6 == iArrYoT.length - 1) {
                            hashSet4.add(next);
                        }
                    }
                    it = it2;
                }
                if (j6 != 0) {
                    jSONObject.put("lp_stay_t_".concat(String.valueOf(i7)), j6);
                    hashSet2 = hashSet4;
                    hashSet3 = hashSet5;
                    long jOptInt = ((long) jSONObject2.optInt("lp_stay_t_".concat(String.valueOf(i7)))) + j6;
                    if (jOptInt != 0) {
                        jSONObject2.put("lp_stay_t_".concat(String.valueOf(i7)), jOptInt);
                    }
                } else {
                    hashSet2 = hashSet4;
                    hashSet3 = hashSet5;
                }
                i6++;
                hashSet4 = hashSet2;
                hashSet5 = hashSet3;
                j4 = ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS;
            }
        }
        HashSet hashSet6 = hashSet4;
        HashSet hashSet7 = hashSet5;
        int[] iArrM60216GA = com.bytedance.sdk.openadsdk.p189vc.YFl.YFl().m60216GA();
        if (iArrM60216GA != null) {
            int i8 = 0;
            while (i8 < iArrM60216GA.length) {
                int i9 = iArrM60216GA[i8];
                long j7 = jElapsedRealtime - (((long) i9) * ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS);
                Iterator<String> it3 = this.NjR.keySet().iterator();
                int i10 = 0;
                long j8 = 0;
                while (it3.hasNext()) {
                    String next2 = it3.next();
                    Iterator<String> it4 = it3;
                    C6265Sg c6265Sg2 = this.NjR.get(next2);
                    if (c6265Sg2 != null) {
                        long jYFl2 = c6265Sg2.YFl(j7, jElapsedRealtime);
                        j8 += jYFl2;
                        if (jYFl2 > 20000) {
                            i10++;
                        }
                        if (jYFl2 > 0 || i8 != iArrM60216GA.length - 1) {
                            hashSet = hashSet7;
                        } else {
                            hashSet = hashSet7;
                            hashSet.add(next2);
                        }
                    } else {
                        hashSet = hashSet7;
                    }
                    hashSet7 = hashSet;
                    it3 = it4;
                }
                HashSet hashSet8 = hashSet7;
                if (j8 != 0) {
                    jSONObject.put("v_stay_t_".concat(String.valueOf(i9)), j8);
                    j3 = jElapsedRealtime;
                    long jOptInt2 = ((long) jSONObject2.optInt("v_stay_t_".concat(String.valueOf(i9)))) + j8;
                    if (jOptInt2 != 0) {
                        jSONObject2.put("v_stay_t_".concat(String.valueOf(i9)), jOptInt2);
                    }
                } else {
                    j3 = jElapsedRealtime;
                }
                if (i10 != 0) {
                    jSONObject.put("v_20s_play_c_".concat(String.valueOf(i9)), i10);
                    int iOptInt = jSONObject2.optInt("v_20s_play_c_".concat(String.valueOf(i9))) + i10;
                    if (iOptInt != 0) {
                        jSONObject2.put("v_20s_play_c_".concat(String.valueOf(i9)), iOptInt);
                    }
                }
                i8++;
                hashSet7 = hashSet8;
                jElapsedRealtime = j3;
            }
        }
        HashSet hashSet9 = hashSet7;
        if (!hashSet6.isEmpty()) {
            Iterator it5 = hashSet6.iterator();
            while (it5.hasNext()) {
                this.YoT.remove((String) it5.next());
            }
        }
        if (!hashSet9.isEmpty()) {
            Iterator it6 = hashSet9.iterator();
            while (it6.hasNext()) {
                this.NjR.remove((String) it6.next());
            }
        }
        if (com.bytedance.sdk.openadsdk.p189vc.YFl.YFl().m60215EH() && (i5 = this.f65214nc) != 0) {
            jSONObject.put("v_stay_t_s", i5);
            int iOptInt2 = jSONObject2.optInt("v_stay_t_s") + this.f65214nc;
            if (iOptInt2 != 0) {
                jSONObject2.put("v_stay_t_s", iOptInt2);
            }
        }
        if (com.bytedance.sdk.openadsdk.p189vc.YFl.YFl().pDU() && (i4 = this.f65211GA) != 0) {
            jSONObject.put("lp_stay_t_s", i4);
            int iOptInt3 = jSONObject2.optInt("lp_stay_t_s") + this.f65211GA;
            if (iOptInt3 != 0) {
                jSONObject2.put("lp_stay_t_s", iOptInt3);
            }
        }
        if (!com.bytedance.sdk.openadsdk.p189vc.YFl.YFl().m60219lG() || (i3 = this.f65213eT) == 0) {
            return;
        }
        jSONObject.put("v_30p_play_c_s", i3);
        int iOptInt4 = jSONObject2.optInt("v_30p_play_c_s") + this.f65213eT;
        if (iOptInt4 != 0) {
            jSONObject2.put("v_30p_play_c_s", iOptInt4);
        }
    }

    private void YFl(String str, JSONObject jSONObject, ArrayList<Long> arrayList, int[] iArr, long j3, JSONObject jSONObject2) throws JSONException {
        int size = arrayList.size() - 1;
        int i3 = 0;
        for (int i4 : iArr) {
            long j4 = j3 - (((long) i4) * ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS);
            while (size >= 0 && arrayList.get(size).longValue() >= j4) {
                i3++;
                size--;
            }
            if (i3 != 0) {
                jSONObject.put(str + i4, i3);
                int iOptInt = jSONObject2.optInt(str + i4) + i3;
                if (iOptInt != 0) {
                    jSONObject2.put(str + i4, iOptInt);
                }
            }
        }
        while (size >= 0) {
            arrayList.remove(0);
            size--;
        }
    }

    private void YFl(@NonNull JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        int i3;
        int i4;
        int i5;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        YFl("show_c_", jSONObject, this.YFl, com.bytedance.sdk.openadsdk.p189vc.YFl.YFl().NjR(), jElapsedRealtime, jSONObject2);
        YFl("click_c_", jSONObject, this.AlY, com.bytedance.sdk.openadsdk.p189vc.YFl.YFl().m60220nc(), jElapsedRealtime, jSONObject2);
        YFl("v_play_c_", jSONObject, this.f65216vc, com.bytedance.sdk.openadsdk.p189vc.YFl.YFl().m60218eT(), jElapsedRealtime, jSONObject2);
        YFl("dislike_c_", jSONObject, this.qsH, com.bytedance.sdk.openadsdk.p189vc.YFl.YFl().rkt(), jElapsedRealtime, jSONObject2);
        if (com.bytedance.sdk.openadsdk.p189vc.YFl.YFl().m60222vc() && (i5 = this.f65215tN) != 0) {
            jSONObject.put("show_c_s", i5);
            int iOptInt = jSONObject2.optInt("show_c_s") + this.f65215tN;
            if (iOptInt != 0) {
                jSONObject2.put("show_c_s", iOptInt);
            }
        }
        if (com.bytedance.sdk.openadsdk.p189vc.YFl.YFl().DSW() && (i4 = this.f65217wN) != 0) {
            jSONObject.put("click_c_s", i4);
            int iOptInt2 = jSONObject2.optInt("click_c_s") + this.f65217wN;
            if (iOptInt2 != 0) {
                jSONObject2.put("click_c_s", iOptInt2);
            }
        }
        if (!com.bytedance.sdk.openadsdk.p189vc.YFl.YFl().qsH() || (i3 = this.DSW) == 0) {
            return;
        }
        jSONObject.put("v_play_c_s", i3);
        int iOptInt3 = jSONObject2.optInt("v_play_c_s") + this.DSW;
        if (iOptInt3 != 0) {
            jSONObject2.put("v_play_c_s", iOptInt3);
        }
    }

    /* JADX INFO: renamed from: Sg */
    public String m57974Sg() {
        return this.f65212Sg;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: YFl, reason: merged with bridge method [inline-methods] */
    public int compareTo(YFl yFl) {
        return yFl.f65215tN - this.f65215tN;
    }

    public JSONObject YFl(JSONObject jSONObject) {
        JSONObject jSONObject2 = new JSONObject();
        try {
            YFl(jSONObject2, jSONObject);
            m57973Sg(jSONObject2, jSONObject);
        } catch (Throwable th) {
            YoT.m57490Sg(th.getMessage());
        }
        return jSONObject2;
    }

    public void YFl() {
        this.pDU = SystemClock.elapsedRealtime();
        this.f65213eT = 0;
        this.f65217wN = 0;
        this.f65215tN = 0;
        this.f65211GA = 0;
        this.f65214nc = 0;
        this.DSW = 0;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public void YFl(@NonNull String str, @Nullable String str2) {
        C6265Sg c6265Sg;
        C6265Sg c6265Sg2;
        C6265Sg c6265Sg3;
        C6265Sg c6265Sg4;
        C6265Sg c6265Sg5;
        C6265Sg c6265Sg6;
        str.hashCode();
        byte b3 = -1;
        switch (str.hashCode()) {
            case -1908685858:
                if (str.equals("landingContinue")) {
                    b3 = 0;
                }
                break;
            case -1769688545:
                if (str.equals("landingPause")) {
                    b3 = 1;
                }
                break;
            case -1766371189:
                if (str.equals("landingStart")) {
                    b3 = 2;
                }
                break;
            case -1643912491:
                if (str.equals("feed_over")) {
                    b3 = 3;
                }
                break;
            case -1643892427:
                if (str.equals("feed_play")) {
                    b3 = 4;
                }
                break;
            case 3529469:
                if (str.equals(C13467f5.f100134u)) {
                    b3 = 5;
                }
                break;
            case 94750088:
                if (str.equals("click")) {
                    b3 = 6;
                }
                break;
            case 533457448:
                if (str.equals("feed_continue")) {
                    b3 = 7;
                }
                break;
            case 566194974:
                if (str.equals("feed_break")) {
                    b3 = 8;
                }
                break;
            case 578633749:
                if (str.equals("feed_pause")) {
                    b3 = 9;
                }
                break;
            case 695109002:
                if (str.equals("landingFinish")) {
                    b3 = 10;
                }
                break;
            case 702698279:
                if (str.equals("videoPercent30")) {
                    b3 = Ascii.f52493VT;
                }
                break;
            case 1338624943:
                if (str.equals("videoForceBreak")) {
                    b3 = Ascii.f52482FF;
                }
                break;
            case 1671642405:
                if (str.equals("dislike")) {
                    b3 = Ascii.f52480CR;
                }
                break;
            case 1912965437:
                if (str.equals("play_error")) {
                    b3 = Ascii.f52490SO;
                }
                break;
        }
        switch (b3) {
            case 0:
                if (!TextUtils.isEmpty(str2) && (c6265Sg = this.YoT.get(str2)) != null) {
                    c6265Sg.AlY(SystemClock.elapsedRealtime());
                    break;
                }
                break;
            case 1:
                if (!TextUtils.isEmpty(str2) && (c6265Sg2 = this.YoT.get(str2)) != null) {
                    c6265Sg2.m57972tN(SystemClock.elapsedRealtime());
                    break;
                }
                break;
            case 2:
                if (!TextUtils.isEmpty(str2) && this.YoT.get(str2) == null) {
                    C6265Sg c6265Sg7 = new C6265Sg();
                    this.YoT.put(str2, c6265Sg7);
                    c6265Sg7.YFl(SystemClock.elapsedRealtime());
                    break;
                }
                break;
            case 3:
            case 8:
            case 12:
            case 14:
                if (!TextUtils.isEmpty(str2) && (c6265Sg3 = this.NjR.get(str2)) != null && c6265Sg3.YFl() != C6265Sg.f65207wN) {
                    c6265Sg3.m57971Sg(SystemClock.elapsedRealtime());
                    if (com.bytedance.sdk.openadsdk.p189vc.YFl.YFl().m60215EH()) {
                        this.f65214nc = (int) (((long) this.f65214nc) + c6265Sg3.YFl(this.pDU, SystemClock.elapsedRealtime()));
                    }
                    break;
                }
                break;
            case 4:
                this.f65216vc.add(Long.valueOf(SystemClock.elapsedRealtime()));
                if (com.bytedance.sdk.openadsdk.p189vc.YFl.YFl().qsH()) {
                    this.DSW++;
                }
                if (!TextUtils.isEmpty(str2) && this.NjR.get(str2) == null) {
                    C6265Sg c6265Sg8 = new C6265Sg();
                    this.NjR.put(str2, c6265Sg8);
                    c6265Sg8.YFl(SystemClock.elapsedRealtime());
                    break;
                }
                break;
            case 5:
                this.YFl.add(Long.valueOf(SystemClock.elapsedRealtime()));
                if (com.bytedance.sdk.openadsdk.p189vc.YFl.YFl().m60222vc()) {
                    this.f65215tN++;
                }
                break;
            case 6:
                if (!this.f65210EH.contains(str2)) {
                    if (this.f65210EH.size() > 50) {
                        this.f65210EH.subList(0, 25).clear();
                    }
                    this.f65210EH.add(str2);
                    this.AlY.add(Long.valueOf(SystemClock.elapsedRealtime()));
                    if (com.bytedance.sdk.openadsdk.p189vc.YFl.YFl().DSW()) {
                        this.f65217wN++;
                    }
                    break;
                }
                break;
            case 7:
                if (!TextUtils.isEmpty(str2) && (c6265Sg4 = this.NjR.get(str2)) != null) {
                    c6265Sg4.AlY(SystemClock.elapsedRealtime());
                    break;
                }
                break;
            case 9:
                if (!TextUtils.isEmpty(str2) && (c6265Sg5 = this.NjR.get(str2)) != null) {
                    c6265Sg5.m57972tN(SystemClock.elapsedRealtime());
                    break;
                }
                break;
            case 10:
                if (!TextUtils.isEmpty(str2) && (c6265Sg6 = this.YoT.get(str2)) != null && c6265Sg6.YFl() != C6265Sg.f65207wN) {
                    c6265Sg6.m57971Sg(SystemClock.elapsedRealtime());
                    if (com.bytedance.sdk.openadsdk.p189vc.YFl.YFl().pDU()) {
                        this.f65211GA = (int) (((long) this.f65211GA) + c6265Sg6.YFl(this.pDU, SystemClock.elapsedRealtime()));
                    }
                    break;
                }
                break;
            case 11:
                if (com.bytedance.sdk.openadsdk.p189vc.YFl.YFl().m60219lG()) {
                    this.f65213eT++;
                }
                break;
            case 13:
                this.qsH.add(Long.valueOf(SystemClock.elapsedRealtime()));
                break;
        }
    }
}
