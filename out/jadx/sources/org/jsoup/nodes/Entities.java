package org.jsoup.nodes;

import com.json.C13832nb;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.io.IOException;
import java.nio.charset.CharsetEncoder;
import java.util.Arrays;
import java.util.HashMap;
import org.jsoup.helper.Validate;
import org.jsoup.internal.StringUtil;
import org.jsoup.parser.CharacterReader;

/* JADX INFO: loaded from: classes14.dex */
public class Entities {

    /* JADX INFO: renamed from: a */
    private static final char[] f186591a = {',', ';'};

    /* JADX INFO: renamed from: b */
    private static final HashMap f186592b = new HashMap();

    /* JADX INFO: renamed from: org.jsoup.nodes.Entities$1 */
    /* JADX INFO: loaded from: classes5.dex */
    static /* synthetic */ class C258051 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f186593a;

        static {
            int[] iArr = new int[CoreCharset.values().length];
            f186593a = iArr;
            try {
                iArr[CoreCharset.ascii.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f186593a[CoreCharset.utf.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    enum CoreCharset {
        ascii,
        utf,
        fallback;

        /* JADX INFO: renamed from: b */
        static CoreCharset m164312b(String str) {
            if (str.equals(C16907C.ASCII_NAME)) {
                return ascii;
            }
            return str.startsWith("UTF-") ? utf : fallback;
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    public enum EscapeMode {
        xhtml(EntitiesData.f186606a, 4),
        base(EntitiesData.f186607b, 106),
        extended(EntitiesData.f186608c, 2125);


        /* JADX INFO: renamed from: b */
        private String[] f186602b;

        /* JADX INFO: renamed from: c */
        private int[] f186603c;

        /* JADX INFO: renamed from: d */
        private int[] f186604d;

        /* JADX INFO: renamed from: f */
        private String[] f186605f;

        EscapeMode(String str, int i3) {
            Entities.m164310h(this, str, i3);
        }

        /* JADX INFO: renamed from: m */
        int m164322m(String str) {
            int iBinarySearch = Arrays.binarySearch(this.f186602b, str);
            if (iBinarySearch >= 0) {
                return this.f186603c[iBinarySearch];
            }
            return -1;
        }

        /* JADX INFO: renamed from: n */
        String m164323n(int i3) {
            int iBinarySearch = Arrays.binarySearch(this.f186604d, i3);
            if (iBinarySearch < 0) {
                return "";
            }
            String[] strArr = this.f186605f;
            if (iBinarySearch < strArr.length - 1) {
                int i4 = iBinarySearch + 1;
                if (this.f186604d[i4] == i3) {
                    return strArr[i4];
                }
            }
            return strArr[iBinarySearch];
        }
    }

    /* JADX INFO: renamed from: b */
    private static void m164304b(Appendable appendable, EscapeMode escapeMode, int i3) throws IOException {
        String strM164323n = escapeMode.m164323n(i3);
        if ("".equals(strM164323n)) {
            appendable.append("&#x").append(Integer.toHexString(i3)).append(';');
        } else {
            appendable.append('&').append(strM164323n).append(';');
        }
    }

    /* JADX INFO: renamed from: c */
    private static boolean m164305c(CoreCharset coreCharset, char c3, CharsetEncoder charsetEncoder) {
        int i3 = C258051.f186593a[coreCharset.ordinal()];
        if (i3 == 1) {
            return c3 < 128;
        }
        if (i3 != 2) {
            return charsetEncoder.canEncode(c3);
        }
        return true;
    }

    /* JADX INFO: renamed from: d */
    public static int m164306d(String str, int[] iArr) {
        String str2 = (String) f186592b.get(str);
        if (str2 != null) {
            iArr[0] = str2.codePointAt(0);
            iArr[1] = str2.codePointAt(1);
            return 2;
        }
        int iM164322m = EscapeMode.extended.m164322m(str);
        if (iM164322m == -1) {
            return 0;
        }
        iArr[0] = iM164322m;
        return 1;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x004b  */
    /* JADX WARN: Code duplicated, block: B:62:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:63:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:65:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:66:0x00dd  */
    /* JADX INFO: renamed from: e */
    static void m164307e(Appendable appendable, String str, Document.OutputSettings outputSettings, boolean z2, boolean z3, boolean z4, boolean z5) {
        String str2;
        char c3;
        EscapeMode escapeModeM164215f = outputSettings.m164215f();
        CharsetEncoder charsetEncoderM164213d = outputSettings.m164213d();
        CoreCharset coreCharset = outputSettings.f186568d;
        int length = str.length();
        int iCharCount = 0;
        boolean z6 = false;
        boolean z7 = false;
        boolean z8 = false;
        while (iCharCount < length) {
            int iCodePointAt = str.codePointAt(iCharCount);
            if (z3) {
                if (!StringUtil.m164123i(iCodePointAt)) {
                    if (z6) {
                        appendable.append(' ');
                        z6 = false;
                    }
                    z7 = true;
                    z8 = false;
                    if (iCodePointAt < 65536) {
                        c3 = (char) iCodePointAt;
                        if (c3 != '\t') {
                            appendable.append(c3);
                        } else {
                            appendable.append(c3);
                        }
                    } else {
                        str2 = new String(Character.toChars(iCodePointAt));
                        if (charsetEncoderM164213d.canEncode(str2)) {
                            appendable.append(str2);
                        } else {
                            m164304b(appendable, escapeModeM164215f, iCodePointAt);
                        }
                    }
                } else if ((!z4 || z7) && !z8) {
                    if (z5) {
                        z6 = true;
                    } else {
                        appendable.append(' ');
                        z8 = true;
                    }
                }
            } else if (iCodePointAt < 65536) {
                c3 = (char) iCodePointAt;
                if (c3 != '\t' || c3 == '\n' || c3 == '\r') {
                    appendable.append(c3);
                } else if (c3 != '\"') {
                    if (c3 == '&') {
                        appendable.append("&amp;");
                    } else if (c3 != '<') {
                        if (c3 != '>') {
                            if (c3 != 160) {
                                if (c3 < ' ' || !m164305c(coreCharset, c3, charsetEncoderM164213d)) {
                                    m164304b(appendable, escapeModeM164215f, iCodePointAt);
                                } else {
                                    appendable.append(c3);
                                }
                            } else if (escapeModeM164215f != EscapeMode.xhtml) {
                                appendable.append("&nbsp;");
                            } else {
                                appendable.append("&#xa0;");
                            }
                        } else if (z2) {
                            appendable.append(c3);
                        } else {
                            appendable.append("&gt;");
                        }
                    } else if (!z2 || escapeModeM164215f == EscapeMode.xhtml || outputSettings.m164222p() == Document.OutputSettings.Syntax.xml) {
                        appendable.append("&lt;");
                    } else {
                        appendable.append(c3);
                    }
                } else if (z2) {
                    appendable.append("&quot;");
                } else {
                    appendable.append(c3);
                }
            } else {
                str2 = new String(Character.toChars(iCodePointAt));
                if (charsetEncoderM164213d.canEncode(str2)) {
                    appendable.append(str2);
                } else {
                    m164304b(appendable, escapeModeM164215f, iCodePointAt);
                }
            }
            iCharCount += Character.charCount(iCodePointAt);
        }
    }

    /* JADX INFO: renamed from: f */
    public static boolean m164308f(String str) {
        return EscapeMode.base.m164322m(str) != -1;
    }

    /* JADX INFO: renamed from: g */
    public static boolean m164309g(String str) {
        return EscapeMode.extended.m164322m(str) != -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public static void m164310h(EscapeMode escapeMode, String str, int i3) {
        int i4;
        escapeMode.f186602b = new String[i3];
        escapeMode.f186603c = new int[i3];
        escapeMode.f186604d = new int[i3];
        escapeMode.f186605f = new String[i3];
        CharacterReader characterReader = new CharacterReader(str);
        int i5 = 0;
        while (!characterReader.m164430w()) {
            try {
                String strM164423p = characterReader.m164423p(C13832nb.f102278T);
                characterReader.m164410a();
                int i6 = Integer.parseInt(characterReader.m164425r(f186591a), 36);
                char cM164429v = characterReader.m164429v();
                characterReader.m164410a();
                if (cM164429v == ',') {
                    i4 = Integer.parseInt(characterReader.m164423p(';'), 36);
                    characterReader.m164410a();
                } else {
                    i4 = -1;
                }
                int i7 = Integer.parseInt(characterReader.m164423p('&'), 36);
                characterReader.m164410a();
                escapeMode.f186602b[i5] = strM164423p;
                escapeMode.f186603c[i5] = i6;
                escapeMode.f186604d[i7] = i6;
                escapeMode.f186605f[i7] = strM164423p;
                if (i4 != -1) {
                    f186592b.put(strM164423p, new String(new int[]{i6, i4}, 0, 2));
                }
                i5++;
            } catch (Throwable th) {
                characterReader.m164411d();
                throw th;
            }
        }
        Validate.m164096d(i5 == i3, "Unexpected count of entities loaded");
        characterReader.m164411d();
    }
}
