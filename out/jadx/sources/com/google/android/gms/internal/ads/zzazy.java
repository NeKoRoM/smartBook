package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.text.Normalizer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: loaded from: classes12.dex */
public final class zzazy {
    private final zzazn zza;
    private final int zzb;
    private final int zzc;

    public zzazy(int i3, int i4, int i5) {
        this.zzb = i3;
        i4 = (i4 > 64 || i4 < 0) ? 64 : i4;
        if (i5 <= 0) {
            this.zzc = 1;
        } else {
            this.zzc = i5;
        }
        this.zza = new zzazw(i4);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0094  */
    public final String zza(ArrayList arrayList, ArrayList arrayList2) {
        Collections.sort(arrayList2, new zzazx(this));
        HashSet hashSet = new HashSet();
        loop0: for (int i3 = 0; i3 < arrayList2.size(); i3++) {
            String[] strArrSplit = Normalizer.normalize((CharSequence) arrayList.get(((zzazm) arrayList2.get(i3)).zze()), Normalizer.Form.NFKC).toLowerCase(Locale.US).split("\n");
            if (strArrSplit.length != 0) {
                for (String str : strArrSplit) {
                    if (str.contains("'")) {
                        StringBuilder sb = new StringBuilder(str);
                        int i4 = 1;
                        boolean z2 = false;
                        while (true) {
                            int i5 = i4 + 2;
                            if (i5 > sb.length()) {
                                break;
                            }
                            if (sb.charAt(i4) == '\'') {
                                if (sb.charAt(i4 - 1) != ' ') {
                                    int i6 = i4 + 1;
                                    if ((sb.charAt(i6) == 's' || sb.charAt(i6) == 'S') && (i5 == sb.length() || sb.charAt(i5) == ' ')) {
                                        sb.insert(i4, ' ');
                                        i4 = i5;
                                    } else {
                                        sb.setCharAt(i4, ' ');
                                    }
                                } else {
                                    sb.setCharAt(i4, ' ');
                                }
                                z2 = true;
                            }
                            i4++;
                        }
                        String string = z2 ? sb.toString() : null;
                        if (string != null) {
                            str = string;
                        }
                    }
                    String[] strArrZzb = zzazr.zzb(str, true);
                    if (strArrZzb.length >= this.zzc) {
                        for (int i7 = 0; i7 < strArrZzb.length; i7++) {
                            String strConcat = "";
                            for (int i8 = 0; i8 < this.zzc; i8++) {
                                int i9 = i7 + i8;
                                if (i9 >= strArrZzb.length) {
                                    break;
                                }
                                if (i8 > 0) {
                                    strConcat = strConcat.concat(" ");
                                }
                                strConcat = strConcat.concat(String.valueOf(strArrZzb[i9]));
                            }
                            hashSet.add(strConcat);
                            if (hashSet.size() >= this.zzb) {
                                break loop0;
                            }
                        }
                        if (hashSet.size() >= this.zzb) {
                            break loop0;
                        }
                    }
                }
            }
        }
        zzazp zzazpVar = new zzazp();
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            try {
                zzazpVar.zzb.write(this.zza.zzb((String) it.next()));
            } catch (IOException e3) {
                com.google.android.gms.ads.internal.util.client.zzm.zzh("Error while writing hash to byteStream", e3);
            }
        }
        return zzazpVar.toString();
    }
}
