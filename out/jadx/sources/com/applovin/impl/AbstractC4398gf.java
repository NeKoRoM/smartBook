package com.applovin.impl;

import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.unity3d.services.UnityAdsConstants;

/* JADX INFO: renamed from: com.applovin.impl.gf */
/* JADX INFO: loaded from: classes5.dex */
abstract class AbstractC4398gf {

    /* JADX INFO: renamed from: a */
    static final String[] f54722a = {"Blues", "Classic Rock", "Country", "Dance", "Disco", "Funk", "Grunge", "Hip-Hop", "Jazz", "Metal", "New Age", "Oldies", "Other", "Pop", "R&B", "Rap", "Reggae", "Rock", "Techno", "Industrial", "Alternative", "Ska", "Death Metal", "Pranks", "Soundtrack", "Euro-Techno", "Ambient", "Trip-Hop", "Vocal", "Jazz+Funk", "Fusion", "Trance", "Classical", "Instrumental", "Acid", "House", "Game", "Sound Clip", "Gospel", "Noise", "AlternRock", "Bass", "Soul", "Punk", "Space", "Meditative", "Instrumental Pop", "Instrumental Rock", "Ethnic", "Gothic", "Darkwave", "Techno-Industrial", "Electronic", "Pop-Folk", "Eurodance", "Dream", "Southern Rock", "Comedy", "Cult", "Gangsta", "Top 40", "Christian Rap", "Pop/Funk", "Jungle", "Native American", "Cabaret", "New Wave", "Psychadelic", "Rave", "Showtunes", "Trailer", "Lo-Fi", "Tribal", "Acid Punk", "Acid Jazz", "Polka", "Retro", "Musical", "Rock & Roll", "Hard Rock", "Folk", "Folk-Rock", "National Folk", "Swing", "Fast Fusion", "Bebob", "Latin", "Revival", "Celtic", "Bluegrass", "Avantgarde", "Gothic Rock", "Progressive Rock", "Psychedelic Rock", "Symphonic Rock", "Slow Rock", "Big Band", "Chorus", "Easy Listening", "Acoustic", "Humour", "Speech", "Chanson", "Opera", "Chamber Music", "Sonata", "Symphony", "Booty Bass", "Primus", "Porn Groove", "Satire", "Slow Jam", "Club", "Tango", "Samba", "Folklore", "Ballad", "Power Ballad", "Rhythmic Soul", "Freestyle", "Duet", "Punk Rock", "Drum Solo", "A capella", "Euro-House", "Dance Hall", "Goa", "Drum & Bass", "Club-House", "Hardcore", "Terror", "Indie", "BritPop", "Afro-Punk", "Polsk Punk", "Beat", "Christian Gangsta Rap", "Heavy Metal", "Black Metal", "Crossover", "Contemporary Christian", "Christian Rock", "Merengue", "Salsa", "Thrash Metal", "Anime", "Jpop", "Synthpop", "Abstract", "Art Rock", "Baroque", "Bhangra", "Big beat", "Breakbeat", "Chillout", "Downtempo", "Dub", "EBM", "Eclectic", "Electro", "Electroclash", "Emo", "Experimental", "Garage", "Global", "IDM", "Illbient", "Industro-Goth", "Jam Band", "Krautrock", "Leftfield", "Lounge", "Math Rock", "New Romantic", "Nu-Breakz", "Post-Punk", "Post-Rock", "Psytrance", "Shoegaze", "Space Rock", "Trop Rock", "World Music", "Neoclassical", "Audiobook", "Audio theatre", "Neue Deutsche Welle", "Podcast", "Indie-Rock", "G-Funk", "Dubstep", "Garage Rock", "Psybient"};

    /* JADX INFO: renamed from: a */
    public static C4322ed m48270a(C4177ah c4177ah, int i3, String str) {
        while (true) {
            int iM46088d = c4177ah.m46088d();
            if (iM46088d >= i3) {
                return null;
            }
            int iM46098j = c4177ah.m46098j();
            if (c4177ah.m46098j() == 1684108385) {
                int iM46098j2 = c4177ah.m46098j();
                int iM46098j3 = c4177ah.m46098j();
                int i4 = iM46098j - 16;
                byte[] bArr = new byte[i4];
                c4177ah.m46083a(bArr, 0, i4);
                return new C4322ed(str, bArr, iM46098j3, iM46098j2);
            }
            c4177ah.m46093f(iM46088d + iM46098j);
        }
    }

    /* JADX INFO: renamed from: a */
    private static C5155u3 m48271a(int i3, C4177ah c4177ah) {
        int iM46098j = c4177ah.m46098j();
        if (c4177ah.m46098j() == 1684108385) {
            c4177ah.m46095g(8);
            String strM46085b = c4177ah.m46085b(iM46098j - 16);
            return new C5155u3(C16907C.LANGUAGE_UNDETERMINED, strM46085b, strM46085b);
        }
        AbstractC4791oc.m50452d("MetadataUtil", "Failed to parse comment attribute: " + AbstractC4494j1.m48890a(i3));
        return null;
    }

    /* JADX INFO: renamed from: a */
    private static C5189v0 m48272a(C4177ah c4177ah) {
        String str;
        int iM46098j = c4177ah.m46098j();
        if (c4177ah.m46098j() != 1684108385) {
            AbstractC4791oc.m50452d("MetadataUtil", "Failed to parse cover art attribute");
            return null;
        }
        int iM48891b = AbstractC4494j1.m48891b(c4177ah.m46098j());
        if (iM48891b == 13) {
            str = "image/jpeg";
        } else {
            str = iM48891b == 14 ? "image/png" : null;
        }
        if (str == null) {
            AbstractC4791oc.m50452d("MetadataUtil", "Unrecognized cover art flags: " + iM48891b);
            return null;
        }
        c4177ah.m46095g(4);
        int i3 = iM46098j - 16;
        byte[] bArr = new byte[i3];
        c4177ah.m46083a(bArr, 0, i3);
        return new C5189v0(str, null, 3, bArr);
    }

    /* JADX INFO: renamed from: a */
    private static AbstractC5273xa m48273a(int i3, String str, C4177ah c4177ah, boolean z2, boolean z3) {
        int iM48281d = m48281d(c4177ah);
        if (z3) {
            iM48281d = Math.min(1, iM48281d);
        }
        if (iM48281d >= 0) {
            return z2 ? new C5360zn(str, null, Integer.toString(iM48281d)) : new C5155u3(C16907C.LANGUAGE_UNDETERMINED, str, Integer.toString(iM48281d));
        }
        AbstractC4791oc.m50452d("MetadataUtil", "Failed to parse uint8 attribute: " + AbstractC4494j1.m48890a(i3));
        return null;
    }

    /* JADX INFO: renamed from: a */
    private static AbstractC5273xa m48274a(C4177ah c4177ah, int i3) {
        String strM46085b = null;
        String strM46085b2 = null;
        int i4 = -1;
        int i5 = -1;
        while (c4177ah.m46088d() < i3) {
            int iM46088d = c4177ah.m46088d();
            int iM46098j = c4177ah.m46098j();
            int iM46098j2 = c4177ah.m46098j();
            c4177ah.m46095g(4);
            if (iM46098j2 == 1835360622) {
                strM46085b = c4177ah.m46085b(iM46098j - 12);
            } else if (iM46098j2 == 1851878757) {
                strM46085b2 = c4177ah.m46085b(iM46098j - 12);
            } else {
                if (iM46098j2 == 1684108385) {
                    i4 = iM46088d;
                    i5 = iM46098j;
                }
                c4177ah.m46095g(iM46098j - 12);
            }
        }
        if (strM46085b == null || strM46085b2 == null || i4 == -1) {
            return null;
        }
        c4177ah.m46093f(i4);
        c4177ah.m46095g(16);
        return new C4907rb(strM46085b, strM46085b2, c4177ah.m46085b(i5 - 16));
    }

    /* JADX INFO: renamed from: a */
    private static C5360zn m48275a(int i3, String str, C4177ah c4177ah) {
        int iM46098j = c4177ah.m46098j();
        if (c4177ah.m46098j() == 1684108385 && iM46098j >= 22) {
            c4177ah.m46095g(10);
            int iM46074C = c4177ah.m46074C();
            if (iM46074C > 0) {
                String str2 = "" + iM46074C;
                int iM46074C2 = c4177ah.m46074C();
                if (iM46074C2 > 0) {
                    str2 = str2 + UnityAdsConstants.DefaultUrls.AD_ASSET_PATH + iM46074C2;
                }
                return new C5360zn(str, null, str2);
            }
        }
        AbstractC4791oc.m50452d("MetadataUtil", "Failed to parse index/count attribute: " + AbstractC4494j1.m48890a(i3));
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x003b  */
    /* JADX INFO: renamed from: a */
    public static void m48276a(int i3, C4175af c4175af, C4175af c4175af2, C4318e9.b bVar, C4175af... c4175afArr) {
        C4175af c4175af3 = new C4175af(new C4175af.b[0]);
        if (i3 == 1) {
            if (c4175af == null) {
                c4175af = c4175af3;
                break;
            }
        } else {
            if (i3 != 2 || c4175af2 == null) {
                c4175af = c4175af3;
                break;
            }
            int i4 = 0;
            while (true) {
                if (i4 >= c4175af2.m46061c()) {
                    c4175af = c4175af3;
                    break;
                }
                C4175af.b bVarM46058a = c4175af2.m46058a(i4);
                if (bVarM46058a instanceof C4322ed) {
                    C4322ed c4322ed = (C4322ed) bVarM46058a;
                    if ("com.android.capture.fps".equals(c4322ed.f54215a)) {
                        c4175af = new C4175af(c4322ed);
                        break;
                    }
                }
                i4++;
            }
        }
        for (C4175af c4175af4 : c4175afArr) {
            c4175af = c4175af.m46059a(c4175af4);
        }
        if (c4175af.m46061c() > 0) {
            bVar.m47543a(c4175af);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m48277a(int i3, C5309y9 c5309y9, C4318e9.b bVar) {
        if (i3 == 1 && c5309y9.m54126a()) {
            bVar.m47557e(c5309y9.f60639a).m47559f(c5309y9.f60640b);
        }
    }

    /* JADX INFO: renamed from: b */
    public static C4175af.b m48278b(C4177ah c4177ah) {
        int iM46088d = c4177ah.m46088d() + c4177ah.m46098j();
        int iM46098j = c4177ah.m46098j();
        int i3 = (iM46098j >> 24) & 255;
        try {
            if (i3 == 169 || i3 == 253) {
                int i4 = 16777215 & iM46098j;
                if (i4 == 6516084) {
                    C5155u3 c5155u3M48271a = m48271a(iM46098j, c4177ah);
                    c4177ah.m46093f(iM46088d);
                    return c5155u3M48271a;
                }
                if (i4 == 7233901 || i4 == 7631467) {
                    C5360zn c5360znM48279b = m48279b(iM46098j, "TIT2", c4177ah);
                    c4177ah.m46093f(iM46088d);
                    return c5360znM48279b;
                }
                if (i4 == 6516589 || i4 == 7828084) {
                    C5360zn c5360znM48279b2 = m48279b(iM46098j, "TCOM", c4177ah);
                    c4177ah.m46093f(iM46088d);
                    return c5360znM48279b2;
                }
                if (i4 == 6578553) {
                    C5360zn c5360znM48279b3 = m48279b(iM46098j, "TDRC", c4177ah);
                    c4177ah.m46093f(iM46088d);
                    return c5360znM48279b3;
                }
                if (i4 == 4280916) {
                    C5360zn c5360znM48279b4 = m48279b(iM46098j, "TPE1", c4177ah);
                    c4177ah.m46093f(iM46088d);
                    return c5360znM48279b4;
                }
                if (i4 == 7630703) {
                    C5360zn c5360znM48279b5 = m48279b(iM46098j, "TSSE", c4177ah);
                    c4177ah.m46093f(iM46088d);
                    return c5360znM48279b5;
                }
                if (i4 == 6384738) {
                    C5360zn c5360znM48279b6 = m48279b(iM46098j, "TALB", c4177ah);
                    c4177ah.m46093f(iM46088d);
                    return c5360znM48279b6;
                }
                if (i4 == 7108978) {
                    C5360zn c5360znM48279b7 = m48279b(iM46098j, "USLT", c4177ah);
                    c4177ah.m46093f(iM46088d);
                    return c5360znM48279b7;
                }
                if (i4 == 6776174) {
                    C5360zn c5360znM48279b8 = m48279b(iM46098j, "TCON", c4177ah);
                    c4177ah.m46093f(iM46088d);
                    return c5360znM48279b8;
                }
                if (i4 == 6779504) {
                    C5360zn c5360znM48279b9 = m48279b(iM46098j, "TIT1", c4177ah);
                    c4177ah.m46093f(iM46088d);
                    return c5360znM48279b9;
                }
            } else {
                if (iM46098j == 1735291493) {
                    C5360zn c5360znM48280c = m48280c(c4177ah);
                    c4177ah.m46093f(iM46088d);
                    return c5360znM48280c;
                }
                if (iM46098j == 1684632427) {
                    C5360zn c5360znM48275a = m48275a(iM46098j, "TPOS", c4177ah);
                    c4177ah.m46093f(iM46088d);
                    return c5360znM48275a;
                }
                if (iM46098j == 1953655662) {
                    C5360zn c5360znM48275a2 = m48275a(iM46098j, "TRCK", c4177ah);
                    c4177ah.m46093f(iM46088d);
                    return c5360znM48275a2;
                }
                if (iM46098j == 1953329263) {
                    AbstractC5273xa abstractC5273xaM48273a = m48273a(iM46098j, "TBPM", c4177ah, true, false);
                    c4177ah.m46093f(iM46088d);
                    return abstractC5273xaM48273a;
                }
                if (iM46098j == 1668311404) {
                    AbstractC5273xa abstractC5273xaM48273a2 = m48273a(iM46098j, "TCMP", c4177ah, true, true);
                    c4177ah.m46093f(iM46088d);
                    return abstractC5273xaM48273a2;
                }
                if (iM46098j == 1668249202) {
                    C5189v0 c5189v0M48272a = m48272a(c4177ah);
                    c4177ah.m46093f(iM46088d);
                    return c5189v0M48272a;
                }
                if (iM46098j == 1631670868) {
                    C5360zn c5360znM48279b10 = m48279b(iM46098j, "TPE2", c4177ah);
                    c4177ah.m46093f(iM46088d);
                    return c5360znM48279b10;
                }
                if (iM46098j == 1936682605) {
                    C5360zn c5360znM48279b11 = m48279b(iM46098j, "TSOT", c4177ah);
                    c4177ah.m46093f(iM46088d);
                    return c5360znM48279b11;
                }
                if (iM46098j == 1936679276) {
                    C5360zn c5360znM48279b12 = m48279b(iM46098j, "TSO2", c4177ah);
                    c4177ah.m46093f(iM46088d);
                    return c5360znM48279b12;
                }
                if (iM46098j == 1936679282) {
                    C5360zn c5360znM48279b13 = m48279b(iM46098j, "TSOA", c4177ah);
                    c4177ah.m46093f(iM46088d);
                    return c5360znM48279b13;
                }
                if (iM46098j == 1936679265) {
                    C5360zn c5360znM48279b14 = m48279b(iM46098j, "TSOP", c4177ah);
                    c4177ah.m46093f(iM46088d);
                    return c5360znM48279b14;
                }
                if (iM46098j == 1936679791) {
                    C5360zn c5360znM48279b15 = m48279b(iM46098j, "TSOC", c4177ah);
                    c4177ah.m46093f(iM46088d);
                    return c5360znM48279b15;
                }
                if (iM46098j == 1920233063) {
                    AbstractC5273xa abstractC5273xaM48273a3 = m48273a(iM46098j, "ITUNESADVISORY", c4177ah, false, false);
                    c4177ah.m46093f(iM46088d);
                    return abstractC5273xaM48273a3;
                }
                if (iM46098j == 1885823344) {
                    AbstractC5273xa abstractC5273xaM48273a4 = m48273a(iM46098j, "ITUNESGAPLESS", c4177ah, false, true);
                    c4177ah.m46093f(iM46088d);
                    return abstractC5273xaM48273a4;
                }
                if (iM46098j == 1936683886) {
                    C5360zn c5360znM48279b16 = m48279b(iM46098j, "TVSHOWSORT", c4177ah);
                    c4177ah.m46093f(iM46088d);
                    return c5360znM48279b16;
                }
                if (iM46098j == 1953919848) {
                    C5360zn c5360znM48279b17 = m48279b(iM46098j, "TVSHOW", c4177ah);
                    c4177ah.m46093f(iM46088d);
                    return c5360znM48279b17;
                }
                if (iM46098j == 757935405) {
                    AbstractC5273xa abstractC5273xaM48274a = m48274a(c4177ah, iM46088d);
                    c4177ah.m46093f(iM46088d);
                    return abstractC5273xaM48274a;
                }
            }
            AbstractC4791oc.m50445a("MetadataUtil", "Skipped unknown metadata entry: " + AbstractC4494j1.m48890a(iM46098j));
            c4177ah.m46093f(iM46088d);
            return null;
        } catch (Throwable th) {
            c4177ah.m46093f(iM46088d);
            throw th;
        }
    }

    /* JADX INFO: renamed from: b */
    private static C5360zn m48279b(int i3, String str, C4177ah c4177ah) {
        int iM46098j = c4177ah.m46098j();
        if (c4177ah.m46098j() == 1684108385) {
            c4177ah.m46095g(8);
            return new C5360zn(str, null, c4177ah.m46085b(iM46098j - 16));
        }
        AbstractC4791oc.m50452d("MetadataUtil", "Failed to parse text attribute: " + AbstractC4494j1.m48890a(i3));
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0011  */
    /* JADX INFO: renamed from: c */
    private static C5360zn m48280c(C4177ah c4177ah) {
        String str;
        int iM48281d = m48281d(c4177ah);
        if (iM48281d > 0) {
            String[] strArr = f54722a;
            if (iM48281d <= strArr.length) {
                str = strArr[iM48281d - 1];
            } else {
                str = null;
            }
        } else {
            str = null;
        }
        if (str != null) {
            return new C5360zn("TCON", null, str);
        }
        AbstractC4791oc.m50452d("MetadataUtil", "Failed to parse standard genre code");
        return null;
    }

    /* JADX INFO: renamed from: d */
    private static int m48281d(C4177ah c4177ah) {
        c4177ah.m46095g(4);
        if (c4177ah.m46098j() == 1684108385) {
            c4177ah.m46095g(8);
            return c4177ah.m46111w();
        }
        AbstractC4791oc.m50452d("MetadataUtil", "Failed to parse uint8 attribute value");
        return -1;
    }
}
