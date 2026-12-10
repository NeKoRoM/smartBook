package com.google.android.gms.internal.ads;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.SpannableStringBuilder;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import android.util.Base64;
import android.util.Pair;
import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.TreeSet;

/* JADX INFO: loaded from: classes8.dex */
final class zzalf {

    @Nullable
    public final String zza;

    @Nullable
    public final String zzb;
    public final boolean zzc;
    public final long zzd;
    public final long zze;

    @Nullable
    public final zzall zzf;
    public final String zzg;

    @Nullable
    public final String zzh;

    @Nullable
    public final zzalf zzi;

    @Nullable
    private final String[] zzj;
    private final HashMap zzk;
    private final HashMap zzl;
    private List zzm;

    private zzalf(@Nullable String str, @Nullable String str2, long j3, long j4, @Nullable zzall zzallVar, @Nullable String[] strArr, String str3, @Nullable String str4, @Nullable zzalf zzalfVar) {
        this.zza = str;
        this.zzb = str2;
        this.zzh = str4;
        this.zzf = zzallVar;
        this.zzj = strArr;
        this.zzc = str2 != null;
        this.zzd = j3;
        this.zze = j4;
        str3.getClass();
        this.zzg = str3;
        this.zzi = zzalfVar;
        this.zzk = new HashMap();
        this.zzl = new HashMap();
    }

    public static zzalf zzb(@Nullable String str, long j3, long j4, @Nullable zzall zzallVar, @Nullable String[] strArr, String str2, @Nullable String str3, @Nullable zzalf zzalfVar) {
        return new zzalf(str, null, j3, j4, zzallVar, strArr, str2, str3, zzalfVar);
    }

    public static zzalf zzc(String str) {
        return new zzalf(null, str.replaceAll("\r\n", "\n").replaceAll(" *\n *", "\n").replaceAll("\n", " ").replaceAll("[ \t\\x0B\f\r]+", " "), C16907C.TIME_UNSET, C16907C.TIME_UNSET, null, null, "", null, null);
    }

    private static SpannableStringBuilder zzi(String str, Map map) {
        if (!map.containsKey(str)) {
            zzcr zzcrVar = new zzcr();
            zzcrVar.zzl(new SpannableStringBuilder());
            map.put(str, zzcrVar);
        }
        CharSequence charSequenceZzq = ((zzcr) map.get(str)).zzq();
        charSequenceZzq.getClass();
        return (SpannableStringBuilder) charSequenceZzq;
    }

    private final void zzj(TreeSet treeSet, boolean z2) {
        String str = this.zza;
        boolean zEquals = TtmlNode.TAG_P.equals(str);
        boolean zEquals2 = TtmlNode.TAG_DIV.equals(str);
        if (z2 || zEquals || (zEquals2 && this.zzh != null)) {
            long j3 = this.zzd;
            if (j3 != C16907C.TIME_UNSET) {
                treeSet.add(Long.valueOf(j3));
            }
            long j4 = this.zze;
            if (j4 != C16907C.TIME_UNSET) {
                treeSet.add(Long.valueOf(j4));
            }
        }
        if (this.zzm != null) {
            for (int i3 = 0; i3 < this.zzm.size(); i3++) {
                zzalf zzalfVar = (zzalf) this.zzm.get(i3);
                boolean z3 = true;
                if (!z2 && !zEquals) {
                    z3 = false;
                }
                zzalfVar.zzj(treeSet, z3);
            }
        }
    }

    private final void zzk(long j3, String str, List list) {
        String str2;
        if (!"".equals(this.zzg)) {
            str = this.zzg;
        }
        if (zzg(j3) && TtmlNode.TAG_DIV.equals(this.zza) && (str2 = this.zzh) != null) {
            list.add(new Pair(str, str2));
            return;
        }
        for (int i3 = 0; i3 < zza(); i3++) {
            zzd(i3).zzk(j3, str, list);
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:105:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:107:0x0202  */
    /* JADX WARN: Code duplicated, block: B:110:0x0206  */
    /* JADX WARN: Code duplicated, block: B:111:0x0211  */
    /* JADX WARN: Code duplicated, block: B:112:0x0220  */
    /* JADX WARN: Code duplicated, block: B:115:0x023a  */
    /* JADX WARN: Code duplicated, block: B:117:0x0245  */
    /* JADX WARN: Code duplicated, block: B:120:0x0257  */
    /* JADX WARN: Code duplicated, block: B:123:0x0264  */
    private final void zzl(long j3, Map map, Map map2, String str, Map map3) {
        zzalf zzalfVar;
        zzall zzallVarZza;
        int iZze;
        int i3;
        int i4 = -1;
        if (zzg(j3)) {
            String str2 = !"".equals(this.zzg) ? this.zzg : str;
            Iterator it = this.zzl.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                String str3 = (String) entry.getKey();
                int iIntValue = this.zzk.containsKey(str3) ? ((Integer) this.zzk.get(str3)).intValue() : 0;
                int iIntValue2 = ((Integer) entry.getValue()).intValue();
                if (iIntValue != iIntValue2) {
                    zzcr zzcrVar = (zzcr) map3.get(str3);
                    zzcrVar.getClass();
                    zzalj zzaljVar = (zzalj) map2.get(str2);
                    zzaljVar.getClass();
                    int i5 = zzaljVar.zzj;
                    zzall zzallVarZza2 = zzalk.zza(this.zzf, this.zzj, map);
                    SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) zzcrVar.zzq();
                    if (spannableStringBuilder == null) {
                        spannableStringBuilder = new SpannableStringBuilder();
                        zzcrVar.zzl(spannableStringBuilder);
                    }
                    if (zzallVarZza2 != null) {
                        zzalf zzalfVar2 = this.zzi;
                        if (zzallVarZza2.zzh() != i4) {
                            spannableStringBuilder.setSpan(new StyleSpan(zzallVarZza2.zzh()), iIntValue, iIntValue2, 33);
                        }
                        if (zzallVarZza2.zzI()) {
                            spannableStringBuilder.setSpan(new StrikethroughSpan(), iIntValue, iIntValue2, 33);
                        }
                        if (zzallVarZza2.zzJ()) {
                            spannableStringBuilder.setSpan(new UnderlineSpan(), iIntValue, iIntValue2, 33);
                        }
                        if (zzallVarZza2.zzH()) {
                            zzcy.zzb(spannableStringBuilder, new ForegroundColorSpan(zzallVarZza2.zzd()), iIntValue, iIntValue2, 33);
                        }
                        if (zzallVarZza2.zzG()) {
                            zzcy.zzb(spannableStringBuilder, new BackgroundColorSpan(zzallVarZza2.zzc()), iIntValue, iIntValue2, 33);
                        }
                        if (zzallVarZza2.zzD() != null) {
                            zzcy.zzb(spannableStringBuilder, new TypefaceSpan(zzallVarZza2.zzD()), iIntValue, iIntValue2, 33);
                        }
                        if (zzallVarZza2.zzk() != null) {
                            zzale zzaleVarZzk = zzallVarZza2.zzk();
                            zzaleVarZzk.getClass();
                            int i6 = zzaleVarZzk.zza;
                            if (i6 == -1) {
                                i6 = (i5 == 2 || i5 == 1) ? 3 : 1;
                                i3 = 1;
                            } else {
                                i3 = zzaleVarZzk.zzb;
                            }
                            int i7 = zzaleVarZzk.zzc;
                            if (i7 == -2) {
                                i7 = 1;
                            }
                            zzcy.zzb(spannableStringBuilder, new zzcz(i6, i3, i7), iIntValue, iIntValue2, 33);
                        }
                        int iZzg = zzallVarZza2.zzg();
                        if (iZzg == 2) {
                            while (true) {
                                if (zzalfVar2 == null) {
                                    zzalfVar2 = null;
                                    break;
                                }
                                zzall zzallVarZza3 = zzalk.zza(zzalfVar2.zzf, zzalfVar2.zzj, map);
                                if (zzallVarZza3 != null && zzallVarZza3.zzg() == 1) {
                                    break;
                                } else {
                                    zzalfVar2 = zzalfVar2.zzi;
                                }
                            }
                            if (zzalfVar2 != null) {
                                ArrayDeque arrayDeque = new ArrayDeque();
                                arrayDeque.push(zzalfVar2);
                                while (true) {
                                    if (arrayDeque.isEmpty()) {
                                        zzalfVar = null;
                                        break;
                                    }
                                    zzalf zzalfVar3 = (zzalf) arrayDeque.pop();
                                    zzall zzallVarZza4 = zzalk.zza(zzalfVar3.zzf, zzalfVar3.zzj, map);
                                    if (zzallVarZza4 != null && zzallVarZza4.zzg() == 3) {
                                        zzalfVar = zzalfVar3;
                                        break;
                                    }
                                    for (int iZza = zzalfVar3.zza() - 1; iZza >= 0; iZza--) {
                                        arrayDeque.push(zzalfVar3.zzd(iZza));
                                    }
                                }
                                if (zzalfVar != null) {
                                    if (zzalfVar.zza() != 1 || zzalfVar.zzd(0).zzb == null) {
                                        zzdt.zze("TtmlRenderUtil", "Skipping rubyText node without exactly one text child.");
                                    } else {
                                        String str4 = zzalfVar.zzd(0).zzb;
                                        int i8 = zzen.zza;
                                        zzall zzallVarZza5 = zzalk.zza(zzalfVar.zzf, zzalfVar.zzj, map);
                                        int iZzf = zzallVarZza5 != null ? zzallVarZza5.zzf() : -1;
                                        if (iZzf == -1 && (zzallVarZza = zzalk.zza(zzalfVar2.zzf, zzalfVar2.zzj, map)) != null) {
                                            iZzf = zzallVarZza.zzf();
                                        }
                                        spannableStringBuilder.setSpan(new zzcx(str4, iZzf), iIntValue, iIntValue2, 33);
                                    }
                                }
                            }
                            if (zzallVarZza2.zzF()) {
                                zzcy.zzb(spannableStringBuilder, new zzcw(), iIntValue, iIntValue2, 33);
                            }
                            iZze = zzallVarZza2.zze();
                            if (iZze != 1) {
                                zzcy.zzb(spannableStringBuilder, new AbsoluteSizeSpan((int) zzallVarZza2.zza(), true), iIntValue, iIntValue2, 33);
                            } else if (iZze != 2) {
                                zzcy.zzb(spannableStringBuilder, new RelativeSizeSpan(zzallVarZza2.zza()), iIntValue, iIntValue2, 33);
                            } else if (iZze == 3) {
                                zzcy.zza(spannableStringBuilder, zzallVarZza2.zza() / 100.0f, iIntValue, iIntValue2, 33);
                            }
                            if (TtmlNode.TAG_P.equals(this.zza)) {
                                if (zzallVarZza2.zzb() != Float.MAX_VALUE) {
                                    zzcrVar.zzj((zzallVarZza2.zzb() * (-90.0f)) / 100.0f);
                                }
                                if (zzallVarZza2.zzj() != null) {
                                    zzcrVar.zzm(zzallVarZza2.zzj());
                                }
                                if (zzallVarZza2.zzi() != null) {
                                    zzcrVar.zzg(zzallVarZza2.zzi());
                                }
                            }
                            it = it;
                            i4 = -1;
                        } else if (iZzg == 3 || iZzg == 4) {
                            spannableStringBuilder.setSpan(new zzald(), iIntValue, iIntValue2, 33);
                        }
                        if (zzallVarZza2.zzF()) {
                            zzcy.zzb(spannableStringBuilder, new zzcw(), iIntValue, iIntValue2, 33);
                        }
                        iZze = zzallVarZza2.zze();
                        if (iZze != 1) {
                            zzcy.zzb(spannableStringBuilder, new AbsoluteSizeSpan((int) zzallVarZza2.zza(), true), iIntValue, iIntValue2, 33);
                        } else if (iZze != 2) {
                            zzcy.zzb(spannableStringBuilder, new RelativeSizeSpan(zzallVarZza2.zza()), iIntValue, iIntValue2, 33);
                        } else if (iZze == 3) {
                            zzcy.zza(spannableStringBuilder, zzallVarZza2.zza() / 100.0f, iIntValue, iIntValue2, 33);
                        }
                        if (TtmlNode.TAG_P.equals(this.zza)) {
                            if (zzallVarZza2.zzb() != Float.MAX_VALUE) {
                                zzcrVar.zzj((zzallVarZza2.zzb() * (-90.0f)) / 100.0f);
                            }
                            if (zzallVarZza2.zzj() != null) {
                                zzcrVar.zzm(zzallVarZza2.zzj());
                            }
                            if (zzallVarZza2.zzi() != null) {
                                zzcrVar.zzg(zzallVarZza2.zzi());
                            }
                        }
                        it = it;
                        i4 = -1;
                    }
                }
            }
            for (int i9 = 0; i9 < zza(); i9++) {
                zzd(i9).zzl(j3, map, map2, str2, map3);
            }
        }
    }

    private final void zzm(long j3, boolean z2, String str, Map map) {
        this.zzk.clear();
        this.zzl.clear();
        if (TtmlNode.TAG_METADATA.equals(this.zza)) {
            return;
        }
        if (!"".equals(this.zzg)) {
            str = this.zzg;
        }
        if (this.zzc && z2) {
            SpannableStringBuilder spannableStringBuilderZzi = zzi(str, map);
            String str2 = this.zzb;
            str2.getClass();
            spannableStringBuilderZzi.append((CharSequence) str2);
            return;
        }
        if (TtmlNode.TAG_BR.equals(this.zza) && z2) {
            zzi(str, map).append('\n');
            return;
        }
        if (zzg(j3)) {
            for (Map.Entry entry : map.entrySet()) {
                HashMap map2 = this.zzk;
                String str3 = (String) entry.getKey();
                CharSequence charSequenceZzq = ((zzcr) entry.getValue()).zzq();
                charSequenceZzq.getClass();
                map2.put(str3, Integer.valueOf(charSequenceZzq.length()));
            }
            boolean zEquals = TtmlNode.TAG_P.equals(this.zza);
            for (int i3 = 0; i3 < zza(); i3++) {
                zzd(i3).zzm(j3, z2 || zEquals, str, map);
            }
            if (zEquals) {
                SpannableStringBuilder spannableStringBuilderZzi2 = zzi(str, map);
                int length = spannableStringBuilderZzi2.length();
                do {
                    length--;
                    if (length < 0) {
                        break;
                    }
                } while (spannableStringBuilderZzi2.charAt(length) == ' ');
                if (length >= 0 && spannableStringBuilderZzi2.charAt(length) != '\n') {
                    spannableStringBuilderZzi2.append('\n');
                }
            }
            for (Map.Entry entry2 : map.entrySet()) {
                HashMap map3 = this.zzl;
                String str4 = (String) entry2.getKey();
                CharSequence charSequenceZzq2 = ((zzcr) entry2.getValue()).zzq();
                charSequenceZzq2.getClass();
                map3.put(str4, Integer.valueOf(charSequenceZzq2.length()));
            }
        }
    }

    public final int zza() {
        List list = this.zzm;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public final zzalf zzd(int i3) {
        List list = this.zzm;
        if (list != null) {
            return (zzalf) list.get(i3);
        }
        throw new IndexOutOfBoundsException();
    }

    public final List zze(long j3, Map map, Map map2, Map map3) {
        List arrayList = new ArrayList();
        zzk(j3, this.zzg, arrayList);
        TreeMap treeMap = new TreeMap();
        zzm(j3, false, this.zzg, treeMap);
        zzl(j3, map, map2, this.zzg, treeMap);
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            Pair pair = (Pair) arrayList.get(i3);
            String str = (String) map3.get(pair.second);
            if (str != null) {
                byte[] bArrDecode = Base64.decode(str, 0);
                Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length);
                zzalj zzaljVar = (zzalj) map2.get(pair.first);
                zzaljVar.getClass();
                zzcr zzcrVar = new zzcr();
                zzcrVar.zzc(bitmapDecodeByteArray);
                zzcrVar.zzh(zzaljVar.zzb);
                zzcrVar.zzi(0);
                zzcrVar.zze(zzaljVar.zzc, 0);
                zzcrVar.zzf(zzaljVar.zze);
                zzcrVar.zzk(zzaljVar.zzf);
                zzcrVar.zzd(zzaljVar.zzg);
                zzcrVar.zzo(zzaljVar.zzj);
                arrayList2.add(zzcrVar.zzp());
            }
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            zzalj zzaljVar2 = (zzalj) map2.get(entry.getKey());
            zzaljVar2.getClass();
            zzcr zzcrVar2 = (zzcr) entry.getValue();
            CharSequence charSequenceZzq = zzcrVar2.zzq();
            charSequenceZzq.getClass();
            SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) charSequenceZzq;
            for (zzald zzaldVar : (zzald[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), zzald.class)) {
                spannableStringBuilder.replace(spannableStringBuilder.getSpanStart(zzaldVar), spannableStringBuilder.getSpanEnd(zzaldVar), (CharSequence) "");
            }
            int i4 = 0;
            while (i4 < spannableStringBuilder.length()) {
                int i5 = i4 + 1;
                if (spannableStringBuilder.charAt(i4) == ' ') {
                    int i6 = i5;
                    while (i6 < spannableStringBuilder.length() && spannableStringBuilder.charAt(i6) == ' ') {
                        i6++;
                    }
                    int i7 = i6 - i5;
                    if (i7 > 0) {
                        spannableStringBuilder.delete(i4, i7 + i4);
                    }
                }
                i4 = i5;
            }
            if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(0) == ' ') {
                spannableStringBuilder.delete(0, 1);
            }
            int i8 = 0;
            while (i8 < spannableStringBuilder.length() - 1) {
                int i9 = i8 + 1;
                if (spannableStringBuilder.charAt(i8) == '\n' && spannableStringBuilder.charAt(i9) == ' ') {
                    spannableStringBuilder.delete(i9, i8 + 2);
                }
                i8 = i9;
            }
            if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) == ' ') {
                spannableStringBuilder.delete(spannableStringBuilder.length() - 1, spannableStringBuilder.length());
            }
            int i10 = 0;
            while (i10 < spannableStringBuilder.length() - 1) {
                int i11 = i10 + 1;
                if (spannableStringBuilder.charAt(i10) == ' ' && spannableStringBuilder.charAt(i11) == '\n') {
                    spannableStringBuilder.delete(i10, i11);
                }
                i10 = i11;
            }
            if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) == '\n') {
                spannableStringBuilder.delete(spannableStringBuilder.length() - 1, spannableStringBuilder.length());
            }
            zzcrVar2.zze(zzaljVar2.zzc, zzaljVar2.zzd);
            zzcrVar2.zzf(zzaljVar2.zze);
            zzcrVar2.zzh(zzaljVar2.zzb);
            zzcrVar2.zzk(zzaljVar2.zzf);
            zzcrVar2.zzn(zzaljVar2.zzi, zzaljVar2.zzh);
            zzcrVar2.zzo(zzaljVar2.zzj);
            arrayList2.add(zzcrVar2.zzp());
        }
        return arrayList2;
    }

    public final void zzf(zzalf zzalfVar) {
        if (this.zzm == null) {
            this.zzm = new ArrayList();
        }
        this.zzm.add(zzalfVar);
    }

    public final boolean zzg(long j3) {
        long j4 = this.zzd;
        if (j4 == C16907C.TIME_UNSET) {
            if (this.zze == C16907C.TIME_UNSET) {
                return true;
            }
            j4 = -9223372036854775807L;
        }
        if (j4 <= j3 && this.zze == C16907C.TIME_UNSET) {
            return true;
        }
        if (j4 != C16907C.TIME_UNSET || j3 >= this.zze) {
            return j4 <= j3 && j3 < this.zze;
        }
        return true;
    }

    public final long[] zzh() {
        TreeSet treeSet = new TreeSet();
        int i3 = 0;
        zzj(treeSet, false);
        long[] jArr = new long[treeSet.size()];
        Iterator it = treeSet.iterator();
        while (it.hasNext()) {
            jArr[i3] = ((Long) it.next()).longValue();
            i3++;
        }
        return jArr;
    }
}
