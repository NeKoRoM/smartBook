package com.json.adqualitysdk.sdk.p209i;

import android.media.AudioTrack;
import com.json.InterfaceC13347c3;
import java.io.UnsupportedEncodingException;
import java.util.List;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.df */
/* JADX INFO: loaded from: classes7.dex */
public final class C13083df extends C13078da {

    /* JADX INFO: renamed from: ﮐ */
    private static int f97811 = 1;

    /* JADX INFO: renamed from: ﻐ */
    private static int f97812 = 15;

    /* JADX INFO: renamed from: ﻛ */
    private static boolean f97813 = true;

    /* JADX INFO: renamed from: ｋ */
    private static boolean f97814 = true;

    /* JADX INFO: renamed from: ﾇ */
    private static char[] f97815 = {'T', 129, '~', '/', 'r', 't', 'p', 131, 'x', '}', 'v', '|', 'w', 's', 132, 'q', '{'};

    /* JADX INFO: renamed from: ﾒ */
    private static int f97816;

    /* JADX WARN: Code duplicated, block: B:12:0x0035  */
    /* JADX WARN: Code duplicated, block: B:14:0x003b  */
    /* JADX WARN: Code duplicated, block: B:16:0x004f A[ORIG_RETURN, RETURN] */
    /* JADX INFO: renamed from: ﻐ */
    private static long m92375(List<Object> list) {
        int iIntValue;
        int i3 = f97816 + 99;
        f97811 = i3 % 128;
        if (i3 % 2 != 0 ? list.size() > 1 : list.size() > 0) {
            f97816 = (f97811 + 27) % 128;
            if (C13078da.m92280(list, 1, Integer.class)) {
                iIntValue = ((Integer) C13078da.m92277(list, 1, Integer.class)).intValue();
            } else {
                if (list.size() > 2) {
                    return 0L;
                }
                f97816 = (f97811 + 19) % 128;
                iIntValue = ((Integer) C13078da.m92277(list, 2, Integer.class)).intValue();
            }
        } else {
            if (list.size() > 2) {
                return 0L;
            }
            f97816 = (f97811 + 19) % 128;
            iIntValue = ((Integer) C13078da.m92277(list, 2, Integer.class)).intValue();
        }
        return iIntValue;
    }

    /* JADX INFO: renamed from: ｋ */
    private static String m92376(String str, int[] iArr, int i3, String str2) throws UnsupportedEncodingException {
        Object bytes = str2;
        if (str2 != null) {
            bytes = str2.getBytes("ISO-8859-1");
        }
        byte[] bArr = (byte[]) bytes;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (C13273o.f99039) {
            try {
                char[] cArr2 = f97815;
                int i4 = f97812;
                if (f97813) {
                    int length = bArr.length;
                    C13273o.f99038 = length;
                    char[] cArr3 = new char[length];
                    C13273o.f99037 = 0;
                    while (C13273o.f99037 < C13273o.f99038) {
                        int i5 = C13273o.f99037;
                        int i6 = C13273o.f99038 - 1;
                        int i7 = C13273o.f99037;
                        cArr3[i5] = (char) (cArr2[bArr[i6 - i7] + i3] - i4);
                        C13273o.f99037 = i7 + 1;
                    }
                    return new String(cArr3);
                }
                if (f97814) {
                    int length2 = cArr.length;
                    C13273o.f99038 = length2;
                    char[] cArr4 = new char[length2];
                    C13273o.f99037 = 0;
                    while (C13273o.f99037 < C13273o.f99038) {
                        int i8 = C13273o.f99037;
                        int i9 = C13273o.f99038 - 1;
                        int i10 = C13273o.f99037;
                        cArr4[i8] = (char) (cArr2[cArr[i9 - i10] - i3] - i4);
                        C13273o.f99037 = i10 + 1;
                    }
                    return new String(cArr4);
                }
                int length3 = iArr.length;
                C13273o.f99038 = length3;
                char[] cArr5 = new char[length3];
                C13273o.f99037 = 0;
                while (C13273o.f99037 < C13273o.f99038) {
                    int i11 = C13273o.f99037;
                    int i12 = C13273o.f99038 - 1;
                    int i13 = C13273o.f99037;
                    cArr5[i11] = (char) (cArr2[iArr[i12 - i13] - i3] - i4);
                    C13273o.f99037 = i13 + 1;
                }
                return new String(cArr5);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: ﱡ */
    public final Object m92377(C13059ci c13059ci, List<Object> list, C13094dq c13094dq) {
        int i3 = f97811 + 117;
        f97816 = i3 % 128;
        if (i3 % 2 != 0) {
            C13278t.m93381(m92380(c13059ci, list, c13094dq));
            throw null;
        }
        C13278t.m93381(m92380(c13059ci, list, c13094dq));
        f97811 = (f97816 + 61) % 128;
        return null;
    }

    /* JADX INFO: renamed from: ﺙ */
    public final Object m92378(C13059ci c13059ci, List<Object> list, C13094dq c13094dq) {
        int i3 = f97816 + InterfaceC13347c3.d.b.INSTANCE_AUCTION_RESPONSE_WATERFALL;
        f97811 = i3 % 128;
        if (i3 % 2 == 0) {
            C13278t.m93390(m92380(c13059ci, list, c13094dq), m92375(list));
            throw null;
        }
        C13278t.m93390(m92380(c13059ci, list, c13094dq), m92375(list));
        f97811 = (f97816 + 19) % 128;
        return null;
    }

    /* JADX INFO: renamed from: ﻐ */
    public final Object m92379(C13059ci c13059ci, List<Object> list, C13094dq c13094dq) {
        int i3 = f97811 + 47;
        f97816 = i3 % 128;
        if (i3 % 2 != 0) {
            C13278t.m93387(m92380(c13059ci, list, c13094dq));
            throw null;
        }
        C13278t.m93387(m92380(c13059ci, list, c13094dq));
        f97811 = (f97816 + 93) % 128;
        return null;
    }

    /* JADX INFO: renamed from: ﻛ */
    public final AbstractRunnableC13227io m92380(final C13059ci c13059ci, List<Object> list, final C13094dq c13094dq) {
        final List<Object> listM92279;
        try {
            if (!(!C13078da.m92280(list, 0, AbstractRunnableC13227io.class))) {
                int i3 = f97816 + 89;
                f97811 = i3 % 128;
                return i3 % 2 == 0 ? (AbstractRunnableC13227io) C13078da.m92277(list, 0, AbstractRunnableC13227io.class) : (AbstractRunnableC13227io) C13078da.m92277(list, 0, AbstractRunnableC13227io.class);
            }
            final C13093dp c13093dp = (C13093dp) C13078da.m92277(list, 0, C13093dp.class);
            if (list.size() > 2) {
                listM92279 = C13078da.m92279(list, 2);
                f97816 = (f97811 + 67) % 128;
            } else {
                listM92279 = C13078da.m92279(list, 1);
            }
            return new AbstractRunnableC13227io() { // from class: com.ironsource.adqualitysdk.sdk.i.df.1
                @Override // com.json.adqualitysdk.sdk.p209i.AbstractRunnableC13227io
                /* JADX INFO: renamed from: ｋ */
                public final void mo90808() {
                    listM92279.add(0, this);
                    c13093dp.m92502(c13094dq, c13059ci, listM92279);
                    listM92279.remove(0);
                }
            };
        } catch (Exception e3) {
            C13066cp.m92184(c13059ci.m92050(), m92376(null, null, 128 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)), "\u0086\u0091\u0090\u0087\u008a\u008a\u008f\u0082\u0084\u008e\u0083\u008d\u0088\u0086\u008c\u0084\u008b\u008a\u0089\u0088\u0087\u0086\u0082\u0085\u0084\u0082\u0083\u0082\u0082\u0081").intern(), e3);
            return null;
        }
    }

    /* JADX INFO: renamed from: ｋ */
    public final Object m92381(C13059ci c13059ci, List<Object> list, C13094dq c13094dq) {
        f97816 = (f97811 + 19) % 128;
        C13278t.m93382(m92380(c13059ci, list, c13094dq), m92375(list));
        f97811 = (f97816 + 121) % 128;
        return null;
    }

    /* JADX INFO: renamed from: ﾇ */
    public final Object m92382(C13059ci c13059ci, List<Object> list, C13094dq c13094dq) {
        f97811 = (f97816 + 51) % 128;
        C13278t.m93386(m92380(c13059ci, list, c13094dq));
        int i3 = f97811 + 31;
        f97816 = i3 % 128;
        if (i3 % 2 == 0) {
            return null;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾒ */
    public final Object m92383(C13059ci c13059ci, List<Object> list, C13094dq c13094dq) {
        f97811 = (f97816 + 117) % 128;
        C13278t.m93389(m92380(c13059ci, list, c13094dq));
        int i3 = f97816 + 39;
        f97811 = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 52 / 0;
        }
        return null;
    }
}
