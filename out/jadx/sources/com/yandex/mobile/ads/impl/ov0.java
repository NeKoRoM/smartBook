package com.yandex.mobile.ads.impl;

import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.monetization.ads.exo.metadata.id3.ApicFrame;
import com.monetization.ads.exo.metadata.id3.CommentFrame;
import com.monetization.ads.exo.metadata.id3.Id3Frame;
import com.monetization.ads.exo.metadata.id3.InternalFrame;
import com.monetization.ads.exo.metadata.id3.TextInformationFrame;
import com.unity3d.services.UnityAdsConstants;

/* JADX INFO: loaded from: classes11.dex */
final class ov0 {

    /* JADX INFO: renamed from: a */
    @VisibleForTesting
    static final String[] f156483a = {"Blues", "Classic Rock", "Country", "Dance", "Disco", "Funk", "Grunge", "Hip-Hop", "Jazz", "Metal", "New Age", "Oldies", "Other", "Pop", "R&B", "Rap", "Reggae", "Rock", "Techno", "Industrial", "Alternative", "Ska", "Death Metal", "Pranks", "Soundtrack", "Euro-Techno", "Ambient", "Trip-Hop", "Vocal", "Jazz+Funk", "Fusion", "Trance", "Classical", "Instrumental", "Acid", "House", "Game", "Sound Clip", "Gospel", "Noise", "AlternRock", "Bass", "Soul", "Punk", "Space", "Meditative", "Instrumental Pop", "Instrumental Rock", "Ethnic", "Gothic", "Darkwave", "Techno-Industrial", "Electronic", "Pop-Folk", "Eurodance", "Dream", "Southern Rock", "Comedy", "Cult", "Gangsta", "Top 40", "Christian Rap", "Pop/Funk", "Jungle", "Native American", "Cabaret", "New Wave", "Psychadelic", "Rave", "Showtunes", "Trailer", "Lo-Fi", "Tribal", "Acid Punk", "Acid Jazz", "Polka", "Retro", "Musical", "Rock & Roll", "Hard Rock", "Folk", "Folk-Rock", "National Folk", "Swing", "Fast Fusion", "Bebob", "Latin", "Revival", "Celtic", "Bluegrass", "Avantgarde", "Gothic Rock", "Progressive Rock", "Psychedelic Rock", "Symphonic Rock", "Slow Rock", "Big Band", "Chorus", "Easy Listening", "Acoustic", "Humour", "Speech", "Chanson", "Opera", "Chamber Music", "Sonata", "Symphony", "Booty Bass", "Primus", "Porn Groove", "Satire", "Slow Jam", "Club", "Tango", "Samba", "Folklore", "Ballad", "Power Ballad", "Rhythmic Soul", "Freestyle", "Duet", "Punk Rock", "Drum Solo", "A capella", "Euro-House", "Dance Hall", "Goa", "Drum & Bass", "Club-House", "Hardcore", "Terror", "Indie", "BritPop", "Afro-Punk", "Polsk Punk", "Beat", "Christian Gangsta Rap", "Heavy Metal", "Black Metal", "Crossover", "Contemporary Christian", "Christian Rock", "Merengue", "Salsa", "Thrash Metal", "Anime", "Jpop", "Synthpop", "Abstract", "Art Rock", "Baroque", "Bhangra", "Big beat", "Breakbeat", "Chillout", "Downtempo", "Dub", "EBM", "Eclectic", "Electro", "Electroclash", "Emo", "Experimental", "Garage", "Global", "IDM", "Illbient", "Industro-Goth", "Jam Band", "Krautrock", "Leftfield", "Lounge", "Math Rock", "New Romantic", "Nu-Breakz", "Post-Punk", "Post-Rock", "Psytrance", "Shoegaze", "Space Rock", "Trop Rock", "World Music", "Neoclassical", "Audiobook", "Audio theatre", "Neue Deutsche Welle", "Podcast", "Indie-Rock", "G-Funk", "Dubstep", "Garage Rock", "Psybient"};

    @Nullable
    /* JADX INFO: renamed from: a */
    private static ApicFrame m139547a(ca1 ca1Var) {
        String str;
        int iM134770h = ca1Var.m134770h();
        if (ca1Var.m134770h() != 1684108385) {
            oo0.m139506d("MetadataUtil", "Failed to parse cover art attribute");
            return null;
        }
        int iM134770h2 = ca1Var.m134770h() & 16777215;
        if (iM134770h2 == 13) {
            str = "image/jpeg";
        } else {
            str = iM134770h2 == 14 ? "image/png" : null;
        }
        if (str == null) {
            hn0.m137068a("Unrecognized cover art flags: ", iM134770h2, "MetadataUtil");
            return null;
        }
        ca1Var.m134768f(4);
        int i3 = iM134770h - 16;
        byte[] bArr = new byte[i3];
        ca1Var.m134758a(bArr, 0, i3);
        return new ApicFrame(str, null, 3, bArr);
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    private static CommentFrame m139548a(int i3, ca1 ca1Var) {
        int iM134770h = ca1Var.m134770h();
        if (ca1Var.m134770h() == 1684108385) {
            ca1Var.m134768f(8);
            String strM134760b = ca1Var.m134760b(iM134770h - 16);
            return new CommentFrame(C16907C.LANGUAGE_UNDETERMINED, strM134760b, strM134760b);
        }
        oo0.m139506d("MetadataUtil", "Failed to parse comment attribute: " + AbstractC22127nf.m139118a(i3));
        return null;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    private static Id3Frame m139549a(int i3, String str, ca1 ca1Var, boolean z2, boolean z3) {
        int iMin;
        ca1Var.m134768f(4);
        if (ca1Var.m134770h() == 1684108385) {
            ca1Var.m134768f(8);
            iMin = ca1Var.m134782t();
        } else {
            oo0.m139506d("MetadataUtil", "Failed to parse uint8 attribute value");
            iMin = -1;
        }
        if (z3) {
            iMin = Math.min(1, iMin);
        }
        if (iMin >= 0) {
            return z2 ? new TextInformationFrame(str, null, Integer.toString(iMin)) : new CommentFrame(C16907C.LANGUAGE_UNDETERMINED, str, Integer.toString(iMin));
        }
        oo0.m139506d("MetadataUtil", "Failed to parse uint8 attribute: " + AbstractC22127nf.m139118a(i3));
        return null;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    private static TextInformationFrame m139550a(int i3, ca1 ca1Var, String str) {
        int iM134770h = ca1Var.m134770h();
        if (ca1Var.m134770h() == 1684108385 && iM134770h >= 22) {
            ca1Var.m134768f(10);
            int iM134788z = ca1Var.m134788z();
            if (iM134788z > 0) {
                String strM141386a = C22550uc.m141386a("", iM134788z);
                int iM134788z2 = ca1Var.m134788z();
                if (iM134788z2 > 0) {
                    strM141386a = strM141386a + UnityAdsConstants.DefaultUrls.AD_ASSET_PATH + iM134788z2;
                }
                return new TextInformationFrame(str, null, strM141386a);
            }
        }
        oo0.m139506d("MetadataUtil", "Failed to parse index/count attribute: " + AbstractC22127nf.m139118a(i3));
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0054  */
    @Nullable
    /* JADX INFO: renamed from: b */
    public static Id3Frame m139551b(ca1 ca1Var) {
        String str;
        int iM134770h = ca1Var.m134770h() + ca1Var.m134763d();
        int iM134770h2 = ca1Var.m134770h();
        int i3 = (iM134770h2 >> 24) & 255;
        Id3Frame internalFrame = null;
        try {
            if (i3 == 169 || i3 == 253) {
                int i4 = 16777215 & iM134770h2;
                if (i4 == 6516084) {
                    CommentFrame commentFrameM139548a = m139548a(iM134770h2, ca1Var);
                    ca1Var.m134766e(iM134770h);
                    return commentFrameM139548a;
                }
                if (i4 == 7233901 || i4 == 7631467) {
                    TextInformationFrame textInformationFrameM139552b = m139552b(iM134770h2, ca1Var, "TIT2");
                    ca1Var.m134766e(iM134770h);
                    return textInformationFrameM139552b;
                }
                if (i4 == 6516589 || i4 == 7828084) {
                    TextInformationFrame textInformationFrameM139552b2 = m139552b(iM134770h2, ca1Var, "TCOM");
                    ca1Var.m134766e(iM134770h);
                    return textInformationFrameM139552b2;
                }
                if (i4 == 6578553) {
                    TextInformationFrame textInformationFrameM139552b3 = m139552b(iM134770h2, ca1Var, "TDRC");
                    ca1Var.m134766e(iM134770h);
                    return textInformationFrameM139552b3;
                }
                if (i4 == 4280916) {
                    TextInformationFrame textInformationFrameM139552b4 = m139552b(iM134770h2, ca1Var, "TPE1");
                    ca1Var.m134766e(iM134770h);
                    return textInformationFrameM139552b4;
                }
                if (i4 == 7630703) {
                    TextInformationFrame textInformationFrameM139552b5 = m139552b(iM134770h2, ca1Var, "TSSE");
                    ca1Var.m134766e(iM134770h);
                    return textInformationFrameM139552b5;
                }
                if (i4 == 6384738) {
                    TextInformationFrame textInformationFrameM139552b6 = m139552b(iM134770h2, ca1Var, "TALB");
                    ca1Var.m134766e(iM134770h);
                    return textInformationFrameM139552b6;
                }
                if (i4 == 7108978) {
                    TextInformationFrame textInformationFrameM139552b7 = m139552b(iM134770h2, ca1Var, "USLT");
                    ca1Var.m134766e(iM134770h);
                    return textInformationFrameM139552b7;
                }
                if (i4 == 6776174) {
                    TextInformationFrame textInformationFrameM139552b8 = m139552b(iM134770h2, ca1Var, "TCON");
                    ca1Var.m134766e(iM134770h);
                    return textInformationFrameM139552b8;
                }
                if (i4 == 6779504) {
                    TextInformationFrame textInformationFrameM139552b9 = m139552b(iM134770h2, ca1Var, "TIT1");
                    ca1Var.m134766e(iM134770h);
                    return textInformationFrameM139552b9;
                }
            } else {
                int iM134782t = -1;
                if (iM134770h2 == 1735291493) {
                    ca1Var.m134768f(4);
                    if (ca1Var.m134770h() == 1684108385) {
                        ca1Var.m134768f(8);
                        iM134782t = ca1Var.m134782t();
                    } else {
                        oo0.m139506d("MetadataUtil", "Failed to parse uint8 attribute value");
                    }
                    if (iM134782t > 0) {
                        String[] strArr = f156483a;
                        if (iM134782t <= 192) {
                            str = strArr[iM134782t - 1];
                        } else {
                            str = null;
                        }
                    } else {
                        str = null;
                    }
                    if (str != null) {
                        internalFrame = new TextInformationFrame("TCON", null, str);
                    } else {
                        oo0.m139506d("MetadataUtil", "Failed to parse standard genre code");
                    }
                    ca1Var.m134766e(iM134770h);
                    return internalFrame;
                }
                if (iM134770h2 == 1684632427) {
                    TextInformationFrame textInformationFrameM139550a = m139550a(iM134770h2, ca1Var, "TPOS");
                    ca1Var.m134766e(iM134770h);
                    return textInformationFrameM139550a;
                }
                if (iM134770h2 == 1953655662) {
                    TextInformationFrame textInformationFrameM139550a2 = m139550a(iM134770h2, ca1Var, "TRCK");
                    ca1Var.m134766e(iM134770h);
                    return textInformationFrameM139550a2;
                }
                if (iM134770h2 == 1953329263) {
                    Id3Frame id3FrameM139549a = m139549a(iM134770h2, "TBPM", ca1Var, true, false);
                    ca1Var.m134766e(iM134770h);
                    return id3FrameM139549a;
                }
                if (iM134770h2 == 1668311404) {
                    Id3Frame id3FrameM139549a2 = m139549a(iM134770h2, "TCMP", ca1Var, true, true);
                    ca1Var.m134766e(iM134770h);
                    return id3FrameM139549a2;
                }
                if (iM134770h2 == 1668249202) {
                    ApicFrame apicFrameM139547a = m139547a(ca1Var);
                    ca1Var.m134766e(iM134770h);
                    return apicFrameM139547a;
                }
                if (iM134770h2 == 1631670868) {
                    TextInformationFrame textInformationFrameM139552b10 = m139552b(iM134770h2, ca1Var, "TPE2");
                    ca1Var.m134766e(iM134770h);
                    return textInformationFrameM139552b10;
                }
                if (iM134770h2 == 1936682605) {
                    TextInformationFrame textInformationFrameM139552b11 = m139552b(iM134770h2, ca1Var, "TSOT");
                    ca1Var.m134766e(iM134770h);
                    return textInformationFrameM139552b11;
                }
                if (iM134770h2 == 1936679276) {
                    TextInformationFrame textInformationFrameM139552b12 = m139552b(iM134770h2, ca1Var, "TSO2");
                    ca1Var.m134766e(iM134770h);
                    return textInformationFrameM139552b12;
                }
                if (iM134770h2 == 1936679282) {
                    TextInformationFrame textInformationFrameM139552b13 = m139552b(iM134770h2, ca1Var, "TSOA");
                    ca1Var.m134766e(iM134770h);
                    return textInformationFrameM139552b13;
                }
                if (iM134770h2 == 1936679265) {
                    TextInformationFrame textInformationFrameM139552b14 = m139552b(iM134770h2, ca1Var, "TSOP");
                    ca1Var.m134766e(iM134770h);
                    return textInformationFrameM139552b14;
                }
                if (iM134770h2 == 1936679791) {
                    TextInformationFrame textInformationFrameM139552b15 = m139552b(iM134770h2, ca1Var, "TSOC");
                    ca1Var.m134766e(iM134770h);
                    return textInformationFrameM139552b15;
                }
                if (iM134770h2 == 1920233063) {
                    Id3Frame id3FrameM139549a3 = m139549a(iM134770h2, "ITUNESADVISORY", ca1Var, false, false);
                    ca1Var.m134766e(iM134770h);
                    return id3FrameM139549a3;
                }
                if (iM134770h2 == 1885823344) {
                    Id3Frame id3FrameM139549a4 = m139549a(iM134770h2, "ITUNESGAPLESS", ca1Var, false, true);
                    ca1Var.m134766e(iM134770h);
                    return id3FrameM139549a4;
                }
                if (iM134770h2 == 1936683886) {
                    TextInformationFrame textInformationFrameM139552b16 = m139552b(iM134770h2, ca1Var, "TVSHOWSORT");
                    ca1Var.m134766e(iM134770h);
                    return textInformationFrameM139552b16;
                }
                if (iM134770h2 == 1953919848) {
                    TextInformationFrame textInformationFrameM139552b17 = m139552b(iM134770h2, ca1Var, "TVSHOW");
                    ca1Var.m134766e(iM134770h);
                    return textInformationFrameM139552b17;
                }
                if (iM134770h2 == 757935405) {
                    String strM134760b = null;
                    String strM134760b2 = null;
                    int i5 = -1;
                    int i6 = -1;
                    while (ca1Var.m134763d() < iM134770h) {
                        int iM134763d = ca1Var.m134763d();
                        int iM134770h3 = ca1Var.m134770h();
                        int iM134770h4 = ca1Var.m134770h();
                        ca1Var.m134768f(4);
                        if (iM134770h4 == 1835360622) {
                            strM134760b = ca1Var.m134760b(iM134770h3 - 12);
                        } else if (iM134770h4 == 1851878757) {
                            strM134760b2 = ca1Var.m134760b(iM134770h3 - 12);
                        } else {
                            if (iM134770h4 == 1684108385) {
                                i5 = iM134763d;
                                i6 = iM134770h3;
                            }
                            ca1Var.m134768f(iM134770h3 - 12);
                        }
                    }
                    if (strM134760b != null && strM134760b2 != null && i5 != -1) {
                        ca1Var.m134766e(i5);
                        ca1Var.m134768f(16);
                        internalFrame = new InternalFrame(strM134760b, strM134760b2, ca1Var.m134760b(i6 - 16));
                    }
                    ca1Var.m134766e(iM134770h);
                    return internalFrame;
                }
            }
            oo0.m139501a("MetadataUtil", "Skipped unknown metadata entry: " + AbstractC22127nf.m139118a(iM134770h2));
            ca1Var.m134766e(iM134770h);
            return null;
        } catch (Throwable th) {
            ca1Var.m134766e(iM134770h);
            throw th;
        }
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    private static TextInformationFrame m139552b(int i3, ca1 ca1Var, String str) {
        int iM134770h = ca1Var.m134770h();
        if (ca1Var.m134770h() == 1684108385) {
            ca1Var.m134768f(8);
            return new TextInformationFrame(str, null, ca1Var.m134760b(iM134770h - 16));
        }
        oo0.m139506d("MetadataUtil", "Failed to parse text attribute: " + AbstractC22127nf.m139118a(i3));
        return null;
    }
}
