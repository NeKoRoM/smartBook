package com.facebook.ads.redexgen.core;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.util.Log;
import com.applovin.exoplayer2.common.base.Ascii;
import com.json.InterfaceC13347c3;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import okio.Utf8;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.6g */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C74796g {
    public static byte[] A02;
    public static String[] A03 = {"hUOGynEtmSUNsKdJkghkOGNAWtryygzy", "wzPRxUupX2XKUl6NSNI9kT750batbohw", "Jhw1FAiFO5yEDnp58HFyVFkAnHcYvwe5", "TOMeOtqGrF4uQ0cY9hasq1ESWlFY5vR9", "yYpnUvpVzVqKhRvrciBHRtLUwNGFzaUs", "hHaB", "31TBXmQRr4tlfWcucEg5Ko3P35yO7", "Q2"};
    public static final String A04;
    public static volatile C74796g A05;
    public final C9236Zr A00;
    public final Map<String, C74766d> A01 = Collections.synchronizedMap(new HashMap());

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    private Bitmap A02(C75317j c75317j, C74766d c74766d, String str) throws Throwable {
        Bitmap bitmapA01;
        String str2 = c74766d.A07;
        int i3 = c74766d.A03;
        int i4 = c74766d.A04;
        long jCurrentTimeMillis = System.currentTimeMillis();
        IOException e3 = null;
        String strA08 = A08(223, 9, 68);
        boolean zStartsWith = str2.startsWith(strA08);
        String strA09 = A08(239, 22, 119);
        if (zStartsWith || str2.startsWith(strA09)) {
            String strSubstring = str2.startsWith(strA08) ? str2.substring(strA08.length()) : str2.substring(strA09.length());
            InputStream inputStreamOpen = null;
            try {
                try {
                    inputStreamOpen = this.A00.getAssets().open(strSubstring);
                    if (A0C(i3, i4)) {
                        try {
                            bitmapA01 = AbstractC74836k.A01(inputStreamOpen, i3, i4);
                        } catch (IOException e4) {
                            e = e4;
                            A0B(e);
                            if (inputStreamOpen != null) {
                                A0A(inputStreamOpen);
                            }
                            return null;
                        } catch (OutOfMemoryError e5) {
                            e = e5;
                            A0B(e);
                            if (inputStreamOpen != null) {
                                A0A(inputStreamOpen);
                            }
                            return null;
                        } catch (Throwable th) {
                            th = th;
                            if (inputStreamOpen != null) {
                                A0A(inputStreamOpen);
                            }
                            throw th;
                        }
                    } else {
                        bitmapA01 = BitmapFactory.decodeStream(inputStreamOpen);
                    }
                    if (inputStreamOpen != null) {
                        A0A(inputStreamOpen);
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (IOException e6) {
                e = e6;
            } catch (OutOfMemoryError e7) {
                e = e7;
            } catch (Throwable th3) {
                th = th3;
            }
        } else if (A0C(i3, i4)) {
            try {
                bitmapA01 = A05(str2, i3, i4);
            } catch (IOException e8) {
                e3 = e8;
                A0B(e3);
                bitmapA01 = A03(str2);
            }
        } else {
            bitmapA01 = A03(str2);
        }
        String string = e3 != null ? e3.toString() : null;
        if (bitmapA01 == null) {
            C74816i.A03(c75317j, c74766d, str, C74816i.A03, string, null, null);
            return null;
        }
        long jA00 = A00(str2, bitmapA01);
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        if (jA00 > 0) {
            C74816i.A03(c75317j, c74766d, str, C74816i.A02, string, Long.valueOf(jA00), Long.valueOf(jCurrentTimeMillis2));
            return bitmapA01;
        }
        C74816i.A03(c75317j, c74766d, str, C74816i.A01, string, null, null);
        if (C8187Im.A0x(c75317j)) {
            return null;
        }
        return bitmapA01;
    }

    public static String A08(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ 67);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A09() {
        A02 = new byte[]{3, 4, 119, 41, 55, 62, 58, Ascii.f52481EM, Ascii.f52483FS, 88, Ascii.ETB, Ascii.f52480CR, Ascii.f52482FF, 8, Ascii.f52480CR, Ascii.f52482FF, 88, Ascii.f52483FS, Ascii.f52484GS, Ascii.f52493VT, Ascii.f52482FF, 17, Ascii.SYN, Ascii.f52481EM, Ascii.f52482FF, 17, Ascii.ETB, Ascii.SYN, 88, 80, Ascii.f52488RS, 17, Ascii.DC4, Ascii.f52484GS, 69, 122, 81, 76, 85, 89, 72, Ascii.CAN, 75, 81, 66, 93, Ascii.CAN, 93, 64, 91, 93, 93, 92, 75, Ascii.CAN, 85, 89, 64, Ascii.CAN, 75, 81, 66, 93, Ascii.CAN, 94, 87, 74, Ascii.CAN, 75, 76, 87, 74, 89, 95, 93, 2, Ascii.CAN, Ascii.DC2, 48, 50, 57, 52, 113, 52, 35, 35, 62, 35, Ascii.DEL, 113, 19, 56, 37, 60, 48, 33, 113, 56, 34, 113, Utf8.REPLACEMENT_BYTE, 36, 61, 61, Ascii.DEL, 125, 90, 82, 87, 94, 95, Ascii.ESC, 79, 84, Ascii.ESC, 88, 84, 75, 66, Ascii.ESC, 87, 84, 88, 90, 87, Ascii.ESC, 82, 86, 90, 92, 94, Ascii.ESC, 82, 85, 79, 84, Ascii.ESC, 88, 90, 88, 83, 94, Ascii.ESC, 19, 78, 73, 87, 6, 38, Ascii.f52484GS, Ascii.DC2, 17, Ascii.f52492US, Ascii.SYN, 83, 7, Ascii.f52483FS, 83, 4, 1, Ascii.SUB, 7, Ascii.SYN, 83, 17, Ascii.SUB, 7, Ascii.f52488RS, Ascii.DC2, 3, 83, 7, Ascii.f52483FS, 83, Ascii.NAK, Ascii.SUB, Ascii.f52492US, Ascii.SYN, 83, 91, 6, 1, Ascii.f52492US, 78, 70, 125, 114, 113, Ascii.DEL, 118, 51, 103, 124, 51, 100, 97, 122, 103, 118, 51, 113, 122, 103, 126, 114, 99, 51, 103, 124, 51, 124, 102, 103, 99, 102, 103, 51, 96, 103, 97, 118, 114, 126, 102, 116, 116, 98, 115, 61, 40, 40, 40, 85, 90, 95, 86, 9, Ascii.f52483FS, Ascii.f52483FS, 82, 93, 88, 81, Ascii.f52490SO, Ascii.ESC, Ascii.ESC, Ascii.ESC, 85, 90, 80, 70, 91, 93, 80, 107, 85, 71, 71, 81, 64, Ascii.ESC, 115, 119, 123, 125, Ascii.DEL, 10, 9, 7, 2, 42, 49, 52, 49, 48, 40, 49};
    }

    static {
        A09();
        A04 = C74796g.class.getSimpleName();
    }

    public C74796g(C9236Zr c9236Zr) {
        this.A00 = c9236Zr;
    }

    private int A00(String str, Bitmap bitmap) {
        String strA08 = A08(0, 2, 105);
        if (bitmap == null) {
            A0B(null);
            return 0;
        }
        File file = new File(A07(this.A00), str.hashCode() + A08(2, 4, 26));
        ByteArrayOutputStream bOut = null;
        FileOutputStream fileOutputStream = null;
        try {
            bOut = new ByteArrayOutputStream();
            bitmap.compress(Bitmap.CompressFormat.PNG, 100, bOut);
            int size = bOut.size();
            if (size >= C8187Im.A0G(this.A00)) {
                A0B(new Throwable(A08(35, 42, 123) + size));
                return 0;
            }
            fileOutputStream = new FileOutputStream(file);
            bOut.writeTo(fileOutputStream);
            fileOutputStream.flush();
            return size;
        } catch (OutOfMemoryError e3) {
            A0B(e3);
            Log.e(A04, A08(184, 39, 80), e3);
            return 0;
        } catch (FileNotFoundException e4) {
            Log.e(A04, A08(6, 29, 59) + file.getPath() + strA08, e4);
            A0B(e4);
            return 0;
        } catch (IOException e5) {
            A0B(e5);
            Log.e(A04, A08(148, 36, 48) + str + strA08, e5);
            return 0;
        } finally {
            A0A(bOut);
            A0A(fileOutputStream);
        }
    }

    private final Bitmap A01(C75317j c75317j, C74766d c74766d, int i3, int i4, String str) {
        if (C74816i.A06(c75317j) && A08(266, 4, 37).equals(str)) {
            this.A01.put(c74766d.A07, c74766d);
        }
        String str2 = c74766d.A07;
        C74806h c74806h = new C74806h(c74766d.A05, c74766d.A06, A08(261, 5, 89), str, str2);
        File fileA07 = A07(this.A00);
        StringBuilder sbAppend = new StringBuilder().append(str2.hashCode());
        String url = A08(2, 4, 26);
        File file = new File(fileA07, sbAppend.append(url).toString());
        if (!file.exists()) {
            C74816i.A04(c75317j, c74806h, false);
            String url2 = A08(232, 7, InterfaceC13347c3.d.b.INSTANCE_DESTROYED);
            if (str2.startsWith(url2)) {
                if (A03[4].charAt(22) == 'U') {
                    throw new RuntimeException();
                }
                A03[4] = "1yvOkimt2rWPU4mmWW1HHQmjZRsiMbmk";
                String url3 = A08(239, 22, 119);
                if (!str2.startsWith(url3)) {
                    return A04(str2, i4, i3);
                }
            }
            return A02(c75317j, c74766d, str);
        }
        C74816i.A04(c75317j, c74806h, true);
        try {
            if (A0C(i4, i3)) {
                return AbstractC74836k.A02(file.getCanonicalPath(), i4, i3, this.A00);
            }
            String url4 = file.getCanonicalPath();
            return BitmapFactory.decodeFile(url4);
        } catch (IOException e3) {
            A0B(e3);
            return null;
        }
    }

    private Bitmap A03(String str) {
        byte[] bArrA6W;
        InterfaceC8743Rp interfaceC8743RpAER = C8762S8.A00(this.A00).AER(str, new C8758S4());
        if (interfaceC8743RpAER == null || (bArrA6W = interfaceC8743RpAER.A6W()) == null) {
            return null;
        }
        int length = bArrA6W.length;
        if (A03[4].charAt(22) == 'U') {
            throw new RuntimeException();
        }
        A03[2] = "99IwdndnBnCK07hgvsXqxjXsnHcettbD";
        return BitmapFactory.decodeByteArray(bArrA6W, 0, length);
    }

    private Bitmap A04(String str, int i3, int i4) {
        Bitmap bitmapDecodeStream;
        try {
            boolean zA0C = A0C(i3, i4);
            String strA08 = A08(232, 7, InterfaceC13347c3.d.b.INSTANCE_DESTROYED);
            if (zA0C) {
                bitmapDecodeStream = AbstractC74836k.A02(str.substring(strA08.length()), i3, i4, this.A00);
            } else {
                bitmapDecodeStream = BitmapFactory.decodeStream(new FileInputStream(str.substring(strA08.length())), null, null);
            }
            int iA00 = A00(str, bitmapDecodeStream);
            if (C8187Im.A0x(this.A00) && iA00 <= 0) {
                return null;
            }
            return bitmapDecodeStream;
        } catch (IOException e3) {
            Log.e(A04, A08(105, 43, 120) + str + A08(0, 2, 105), e3);
        }
    }

    private Bitmap A05(String str, int i3, int i4) throws IOException {
        URL urlObj = new URL(str);
        HttpURLConnection connection = (HttpURLConnection) urlObj.openConnection();
        connection.setDoInput(true);
        connection.connect();
        InputStream inputStream = connection.getInputStream();
        Bitmap bitmapA01 = AbstractC74836k.A01(inputStream, i3, i4);
        A0A(inputStream);
        return bitmapA01;
    }

    public static C74796g A06(C9236Zr c9236Zr) {
        if (A05 == null) {
            synchronized (C74796g.class) {
                if (A05 == null) {
                    A05 = new C74796g(c9236Zr);
                }
            }
        }
        return A05;
    }

    public static File A07(C75317j c75317j) {
        return c75317j.getCacheDir();
    }

    public static void A0A(Closeable closeable) {
        if (closeable == null) {
            return;
        }
        try {
            closeable.close();
        } catch (IOException unused) {
        }
    }

    private void A0B(Throwable th) {
        String strA08 = A08(261, 5, 89);
        if (th != null) {
            this.A00.A07().AA0(strA08, AbstractC75628E.A1f, new C75638F(th));
        } else {
            this.A00.A07().AA0(strA08, AbstractC75628E.A1f, new C75638F(A08(77, 28, 18)));
        }
    }

    private boolean A0C(int i3, int i4) {
        return i3 > 0 && i4 > 0 && C8187Im.A1Q(this.A00);
    }

    public final Bitmap A0D(C74766d c74766d) {
        return A01(this.A00, c74766d, c74766d.A04, c74766d.A03, c74766d.A01);
    }

    public final Bitmap A0E(C75317j c75317j, String str, int i3, int i4, String str2) {
        C74766d c74766d = this.A01.get(str);
        return (!C74816i.A06(c75317j) || c74766d == null) ? A01(c75317j, new C74766d(str, i3, i4, A08(270, 7, 28), A08(270, 7, 28)), i4, i3, str2) : A01(c75317j, c74766d, i4, i3, str2);
    }

    public final File A0F(String str) {
        File file = new File(A07(this.A00), str.hashCode() + A08(2, 4, 26));
        if (file.exists()) {
            return file;
        }
        return null;
    }

    public final String A0G(String str) {
        File file = new File(A07(this.A00), str.hashCode() + A08(2, 4, 26));
        return file.exists() ? file.getPath() : str;
    }
}
