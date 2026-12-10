package com.facebook.ads.redexgen.core;

import android.util.Pair;
import com.facebook.ads.internal.exoplayer2.thirdparty.source.TrackGroup;
import com.facebook.ads.internal.exoplayer2.thirdparty.source.TrackGroupArray;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.XB */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC9073XB extends AbstractC8067Go {
    public static String[] A01 = {"345", "FfDXMYzxXX", "vOpcwtbjBUDLg7W", "vwl6", "8z1", "veIKYNosptAQN6qLcG3", "gZDMPK8cRuT1y1gEfTueAQyhJzVpTsF6", "gXo"};
    public C8062Gj A00;

    public abstract Pair<C7686AG[], InterfaceC8064Gl[]> A0V(C8062Gj c8062Gj, int[][][] iArr, int[] iArr2) throws C76529h;

    public static int A0Q(InterfaceC7685AF[] interfaceC7685AFArr, TrackGroup trackGroup) throws C76529h {
        int formatSupportLevel = interfaceC7685AFArr.length;
        int trackIndex = 0;
        for (int i3 = 0; i3 < bestRendererIndex; i3++) {
            InterfaceC7685AF interfaceC7685AF = interfaceC7685AFArr[i3];
            for (int bestFormatSupportLevel = 0; bestFormatSupportLevel < bestRendererIndex; bestFormatSupportLevel++) {
                int bestRendererIndex = interfaceC7685AF.AH6(trackGroup.A01(bestFormatSupportLevel));
                int bestRendererIndex2 = bestRendererIndex & 7;
                if (bestRendererIndex2 > trackIndex) {
                    formatSupportLevel = i3;
                    trackIndex = bestRendererIndex2;
                    if (trackIndex == 4) {
                        return formatSupportLevel;
                    }
                }
            }
        }
        return formatSupportLevel;
    }

    public static int[] A0R(InterfaceC7685AF interfaceC7685AF, TrackGroup trackGroup) throws C76529h {
        int[] iArr = new int[trackGroup.A01];
        for (int i3 = 0; i3 < trackGroup.A01; i3++) {
            iArr[i3] = interfaceC7685AF.AH6(trackGroup.A01(i3));
        }
        return iArr;
    }

    public static int[] A0S(InterfaceC7685AF[] interfaceC7685AFArr) throws C76529h {
        int[] iArr = new int[interfaceC7685AFArr.length];
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = interfaceC7685AFArr[i3].AH8();
        }
        return iArr;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC8067Go
    public final C8068Gp A0T(InterfaceC7685AF[] interfaceC7685AFArr, TrackGroupArray trackGroupArray) throws C76529h {
        int[] iArrA0R;
        int[] iArr = new int[interfaceC7685AFArr.length + 1];
        TrackGroup[][] rendererTrackGroups = new TrackGroup[interfaceC7685AFArr.length + 1][];
        int[][][] iArr2 = new int[interfaceC7685AFArr.length + 1][][];
        for (int i3 = 0; i3 < rendererTrackGroups.length; i3++) {
            rendererTrackGroups[i3] = new TrackGroup[trackGroupArray.A01];
            iArr2[i3] = new int[trackGroupArray.A01][];
        }
        int[] iArrA0S = A0S(interfaceC7685AFArr);
        for (int rendererIndex = 0; rendererIndex < trackGroupArray.A01; rendererIndex++) {
            TrackGroup group = trackGroupArray.A01(rendererIndex);
            int groupIndex = A0Q(interfaceC7685AFArr, group);
            if (groupIndex == interfaceC7685AFArr.length) {
                int i4 = group.A01;
                if (A01[1].length() == 20) {
                    throw new RuntimeException();
                }
                A01[1] = "Qr8HrRU9lFqgPA0W8kPuONAnzw";
                iArrA0R = new int[i4];
            } else {
                InterfaceC7685AF interfaceC7685AF = interfaceC7685AFArr[groupIndex];
                String[] strArr = A01;
                if (strArr[7].length() != strArr[4].length()) {
                    iArrA0R = A0R(interfaceC7685AF, group);
                } else {
                    A01[6] = "EvETe5B0Bd5mG8cCaH8U5OecDBUSnDnc";
                    iArrA0R = A0R(interfaceC7685AF, group);
                }
            }
            int i5 = iArr[groupIndex];
            rendererTrackGroups[groupIndex][i5] = group;
            iArr2[groupIndex][i5] = iArrA0R;
            iArr[groupIndex] = iArr[groupIndex] + 1;
        }
        TrackGroupArray[] trackGroupArrayArr = new TrackGroupArray[interfaceC7685AFArr.length];
        int[] iArr3 = new int[interfaceC7685AFArr.length];
        for (int i6 = 0; i6 < interfaceC7685AFArr.length; i6++) {
            int i7 = iArr[i6];
            trackGroupArrayArr[i6] = new TrackGroupArray((TrackGroup[]) AbstractC8161IK.A0k(rendererTrackGroups[i6], i7));
            iArr2[i6] = (int[][]) AbstractC8161IK.A0k(iArr2[i6], i7);
            iArr3[i6] = interfaceC7685AFArr[i6].A8a();
        }
        C8062Gj c8062Gj = new C8062Gj(iArr3, trackGroupArrayArr, iArrA0S, iArr2, new TrackGroupArray((TrackGroup[]) AbstractC8161IK.A0k(rendererTrackGroups[interfaceC7685AFArr.length], iArr[interfaceC7685AFArr.length])));
        Pair<C7686AG[], InterfaceC8064Gl[]> pairA0V = A0V(c8062Gj, iArr2, iArrA0S);
        return new C8068Gp((C7686AG[]) pairA0V.first, (InterfaceC8064Gl[]) pairA0V.second, c8062Gj);
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC8067Go
    public final void A0U(Object obj) {
        this.A00 = (C8062Gj) obj;
    }
}
