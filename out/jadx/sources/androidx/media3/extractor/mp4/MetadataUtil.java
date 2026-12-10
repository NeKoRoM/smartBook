package androidx.media3.extractor.mp4;

import androidx.media3.common.Format;
import androidx.media3.common.Metadata;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.container.MdtaMetadataEntry;
import androidx.media3.extractor.GaplessInfoHolder;
import androidx.media3.extractor.metadata.id3.ApicFrame;
import androidx.media3.extractor.metadata.id3.CommentFrame;
import androidx.media3.extractor.metadata.id3.Id3Frame;
import androidx.media3.extractor.metadata.id3.InternalFrame;
import androidx.media3.extractor.metadata.id3.TextInformationFrame;
import com.google.common.collect.ImmutableList;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.unity3d.services.UnityAdsConstants;

/* JADX INFO: loaded from: classes2.dex */
final class MetadataUtil {

    /* JADX INFO: renamed from: a */
    static final String[] f44670a = {"Blues", "Classic Rock", "Country", "Dance", "Disco", "Funk", "Grunge", "Hip-Hop", "Jazz", "Metal", "New Age", "Oldies", "Other", "Pop", "R&B", "Rap", "Reggae", "Rock", "Techno", "Industrial", "Alternative", "Ska", "Death Metal", "Pranks", "Soundtrack", "Euro-Techno", "Ambient", "Trip-Hop", "Vocal", "Jazz+Funk", "Fusion", "Trance", "Classical", "Instrumental", "Acid", "House", "Game", "Sound Clip", "Gospel", "Noise", "AlternRock", "Bass", "Soul", "Punk", "Space", "Meditative", "Instrumental Pop", "Instrumental Rock", "Ethnic", "Gothic", "Darkwave", "Techno-Industrial", "Electronic", "Pop-Folk", "Eurodance", "Dream", "Southern Rock", "Comedy", "Cult", "Gangsta", "Top 40", "Christian Rap", "Pop/Funk", "Jungle", "Native American", "Cabaret", "New Wave", "Psychadelic", "Rave", "Showtunes", "Trailer", "Lo-Fi", "Tribal", "Acid Punk", "Acid Jazz", "Polka", "Retro", "Musical", "Rock & Roll", "Hard Rock", "Folk", "Folk-Rock", "National Folk", "Swing", "Fast Fusion", "Bebob", "Latin", "Revival", "Celtic", "Bluegrass", "Avantgarde", "Gothic Rock", "Progressive Rock", "Psychedelic Rock", "Symphonic Rock", "Slow Rock", "Big Band", "Chorus", "Easy Listening", "Acoustic", "Humour", "Speech", "Chanson", "Opera", "Chamber Music", "Sonata", "Symphony", "Booty Bass", "Primus", "Porn Groove", "Satire", "Slow Jam", "Club", "Tango", "Samba", "Folklore", "Ballad", "Power Ballad", "Rhythmic Soul", "Freestyle", "Duet", "Punk Rock", "Drum Solo", "A capella", "Euro-House", "Dance Hall", "Goa", "Drum & Bass", "Club-House", "Hardcore", "Terror", "Indie", "BritPop", "Afro-Punk", "Polsk Punk", "Beat", "Christian Gangsta Rap", "Heavy Metal", "Black Metal", "Crossover", "Contemporary Christian", "Christian Rock", "Merengue", "Salsa", "Thrash Metal", "Anime", "Jpop", "Synthpop", "Abstract", "Art Rock", "Baroque", "Bhangra", "Big beat", "Breakbeat", "Chillout", "Downtempo", "Dub", "EBM", "Eclectic", "Electro", "Electroclash", "Emo", "Experimental", "Garage", "Global", "IDM", "Illbient", "Industro-Goth", "Jam Band", "Krautrock", "Leftfield", "Lounge", "Math Rock", "New Romantic", "Nu-Breakz", "Post-Punk", "Post-Rock", "Psytrance", "Shoegaze", "Space Rock", "Trop Rock", "World Music", "Neoclassical", "Audiobook", "Audio theatre", "Neue Deutsche Welle", "Podcast", "Indie-Rock", "G-Funk", "Dubstep", "Garage Rock", "Psybient"};

    /* JADX INFO: renamed from: a */
    private static CommentFrame m37773a(int i3, ParsableByteArray parsableByteArray) {
        int iM32867q = parsableByteArray.m32867q();
        if (parsableByteArray.m32867q() == 1684108385) {
            parsableByteArray.m32853V(8);
            String strM32834C = parsableByteArray.m32834C(iM32867q - 16);
            return new CommentFrame(C16907C.LANGUAGE_UNDETERMINED, strM32834C, strM32834C);
        }
        Log.m32767i("MetadataUtil", "Failed to parse comment attribute: " + Atom.m37672a(i3));
        return null;
    }

    /* JADX INFO: renamed from: b */
    private static ApicFrame m37774b(ParsableByteArray parsableByteArray) {
        String str;
        int iM32867q = parsableByteArray.m32867q();
        if (parsableByteArray.m32867q() != 1684108385) {
            Log.m32767i("MetadataUtil", "Failed to parse cover art attribute");
            return null;
        }
        int iM37673b = Atom.m37673b(parsableByteArray.m32867q());
        if (iM37673b == 13) {
            str = "image/jpeg";
        } else {
            str = iM37673b == 14 ? "image/png" : null;
        }
        if (str == null) {
            Log.m32767i("MetadataUtil", "Unrecognized cover art flags: " + iM37673b);
            return null;
        }
        parsableByteArray.m32853V(4);
        int i3 = iM32867q - 16;
        byte[] bArr = new byte[i3];
        parsableByteArray.m32863l(bArr, 0, i3);
        return new ApicFrame(str, null, 3, bArr);
    }

    /* JADX INFO: renamed from: c */
    public static Metadata.Entry m37775c(ParsableByteArray parsableByteArray) {
        int iM32858f = parsableByteArray.m32858f() + parsableByteArray.m32867q();
        int iM32867q = parsableByteArray.m32867q();
        int i3 = (iM32867q >> 24) & 255;
        try {
            if (i3 == 169 || i3 == 253) {
                int i4 = 16777215 & iM32867q;
                if (i4 == 6516084) {
                    CommentFrame commentFrameM37773a = m37773a(iM32867q, parsableByteArray);
                    parsableByteArray.m32852U(iM32858f);
                    return commentFrameM37773a;
                }
                if (i4 == 7233901 || i4 == 7631467) {
                    TextInformationFrame textInformationFrameM37780h = m37780h(iM32867q, "TIT2", parsableByteArray);
                    parsableByteArray.m32852U(iM32858f);
                    return textInformationFrameM37780h;
                }
                if (i4 == 6516589 || i4 == 7828084) {
                    TextInformationFrame textInformationFrameM37780h2 = m37780h(iM32867q, "TCOM", parsableByteArray);
                    parsableByteArray.m32852U(iM32858f);
                    return textInformationFrameM37780h2;
                }
                if (i4 == 6578553) {
                    TextInformationFrame textInformationFrameM37780h3 = m37780h(iM32867q, "TDRC", parsableByteArray);
                    parsableByteArray.m32852U(iM32858f);
                    return textInformationFrameM37780h3;
                }
                if (i4 == 4280916) {
                    TextInformationFrame textInformationFrameM37780h4 = m37780h(iM32867q, "TPE1", parsableByteArray);
                    parsableByteArray.m32852U(iM32858f);
                    return textInformationFrameM37780h4;
                }
                if (i4 == 7630703) {
                    TextInformationFrame textInformationFrameM37780h5 = m37780h(iM32867q, "TSSE", parsableByteArray);
                    parsableByteArray.m32852U(iM32858f);
                    return textInformationFrameM37780h5;
                }
                if (i4 == 6384738) {
                    TextInformationFrame textInformationFrameM37780h6 = m37780h(iM32867q, "TALB", parsableByteArray);
                    parsableByteArray.m32852U(iM32858f);
                    return textInformationFrameM37780h6;
                }
                if (i4 == 7108978) {
                    TextInformationFrame textInformationFrameM37780h7 = m37780h(iM32867q, "USLT", parsableByteArray);
                    parsableByteArray.m32852U(iM32858f);
                    return textInformationFrameM37780h7;
                }
                if (i4 == 6776174) {
                    TextInformationFrame textInformationFrameM37780h8 = m37780h(iM32867q, "TCON", parsableByteArray);
                    parsableByteArray.m32852U(iM32858f);
                    return textInformationFrameM37780h8;
                }
                if (i4 == 6779504) {
                    TextInformationFrame textInformationFrameM37780h9 = m37780h(iM32867q, "TIT1", parsableByteArray);
                    parsableByteArray.m32852U(iM32858f);
                    return textInformationFrameM37780h9;
                }
            } else {
                if (iM32867q == 1735291493) {
                    TextInformationFrame textInformationFrameM37779g = m37779g(parsableByteArray);
                    parsableByteArray.m32852U(iM32858f);
                    return textInformationFrameM37779g;
                }
                if (iM32867q == 1684632427) {
                    TextInformationFrame textInformationFrameM37776d = m37776d(iM32867q, "TPOS", parsableByteArray);
                    parsableByteArray.m32852U(iM32858f);
                    return textInformationFrameM37776d;
                }
                if (iM32867q == 1953655662) {
                    TextInformationFrame textInformationFrameM37776d2 = m37776d(iM32867q, "TRCK", parsableByteArray);
                    parsableByteArray.m32852U(iM32858f);
                    return textInformationFrameM37776d2;
                }
                if (iM32867q == 1953329263) {
                    Id3Frame id3FrameM37781i = m37781i(iM32867q, "TBPM", parsableByteArray, true, false);
                    parsableByteArray.m32852U(iM32858f);
                    return id3FrameM37781i;
                }
                if (iM32867q == 1668311404) {
                    Id3Frame id3FrameM37781i2 = m37781i(iM32867q, "TCMP", parsableByteArray, true, true);
                    parsableByteArray.m32852U(iM32858f);
                    return id3FrameM37781i2;
                }
                if (iM32867q == 1668249202) {
                    ApicFrame apicFrameM37774b = m37774b(parsableByteArray);
                    parsableByteArray.m32852U(iM32858f);
                    return apicFrameM37774b;
                }
                if (iM32867q == 1631670868) {
                    TextInformationFrame textInformationFrameM37780h10 = m37780h(iM32867q, "TPE2", parsableByteArray);
                    parsableByteArray.m32852U(iM32858f);
                    return textInformationFrameM37780h10;
                }
                if (iM32867q == 1936682605) {
                    TextInformationFrame textInformationFrameM37780h11 = m37780h(iM32867q, "TSOT", parsableByteArray);
                    parsableByteArray.m32852U(iM32858f);
                    return textInformationFrameM37780h11;
                }
                if (iM32867q == 1936679276) {
                    TextInformationFrame textInformationFrameM37780h12 = m37780h(iM32867q, "TSO2", parsableByteArray);
                    parsableByteArray.m32852U(iM32858f);
                    return textInformationFrameM37780h12;
                }
                if (iM32867q == 1936679282) {
                    TextInformationFrame textInformationFrameM37780h13 = m37780h(iM32867q, "TSOA", parsableByteArray);
                    parsableByteArray.m32852U(iM32858f);
                    return textInformationFrameM37780h13;
                }
                if (iM32867q == 1936679265) {
                    TextInformationFrame textInformationFrameM37780h14 = m37780h(iM32867q, "TSOP", parsableByteArray);
                    parsableByteArray.m32852U(iM32858f);
                    return textInformationFrameM37780h14;
                }
                if (iM32867q == 1936679791) {
                    TextInformationFrame textInformationFrameM37780h15 = m37780h(iM32867q, "TSOC", parsableByteArray);
                    parsableByteArray.m32852U(iM32858f);
                    return textInformationFrameM37780h15;
                }
                if (iM32867q == 1920233063) {
                    Id3Frame id3FrameM37781i3 = m37781i(iM32867q, "ITUNESADVISORY", parsableByteArray, false, false);
                    parsableByteArray.m32852U(iM32858f);
                    return id3FrameM37781i3;
                }
                if (iM32867q == 1885823344) {
                    Id3Frame id3FrameM37781i4 = m37781i(iM32867q, "ITUNESGAPLESS", parsableByteArray, false, true);
                    parsableByteArray.m32852U(iM32858f);
                    return id3FrameM37781i4;
                }
                if (iM32867q == 1936683886) {
                    TextInformationFrame textInformationFrameM37780h16 = m37780h(iM32867q, "TVSHOWSORT", parsableByteArray);
                    parsableByteArray.m32852U(iM32858f);
                    return textInformationFrameM37780h16;
                }
                if (iM32867q == 1953919848) {
                    TextInformationFrame textInformationFrameM37780h17 = m37780h(iM32867q, "TVSHOW", parsableByteArray);
                    parsableByteArray.m32852U(iM32858f);
                    return textInformationFrameM37780h17;
                }
                if (iM32867q == 757935405) {
                    Id3Frame id3FrameM37777e = m37777e(parsableByteArray, iM32858f);
                    parsableByteArray.m32852U(iM32858f);
                    return id3FrameM37777e;
                }
            }
            Log.m32760b("MetadataUtil", "Skipped unknown metadata entry: " + Atom.m37672a(iM32867q));
            parsableByteArray.m32852U(iM32858f);
            return null;
        } catch (Throwable th) {
            parsableByteArray.m32852U(iM32858f);
            throw th;
        }
    }

    /* JADX INFO: renamed from: d */
    private static TextInformationFrame m37776d(int i3, String str, ParsableByteArray parsableByteArray) {
        int iM32867q = parsableByteArray.m32867q();
        if (parsableByteArray.m32867q() == 1684108385 && iM32867q >= 22) {
            parsableByteArray.m32853V(10);
            int iM32845N = parsableByteArray.m32845N();
            if (iM32845N > 0) {
                String str2 = "" + iM32845N;
                int iM32845N2 = parsableByteArray.m32845N();
                if (iM32845N2 > 0) {
                    str2 = str2 + UnityAdsConstants.DefaultUrls.AD_ASSET_PATH + iM32845N2;
                }
                return new TextInformationFrame(str, null, ImmutableList.m80194A(str2));
            }
        }
        Log.m32767i("MetadataUtil", "Failed to parse index/count attribute: " + Atom.m37672a(i3));
        return null;
    }

    /* JADX INFO: renamed from: e */
    private static Id3Frame m37777e(ParsableByteArray parsableByteArray, int i3) {
        String strM32834C = null;
        String strM32834C2 = null;
        int i4 = -1;
        int i5 = -1;
        while (parsableByteArray.m32858f() < i3) {
            int iM32858f = parsableByteArray.m32858f();
            int iM32867q = parsableByteArray.m32867q();
            int iM32867q2 = parsableByteArray.m32867q();
            parsableByteArray.m32853V(4);
            if (iM32867q2 == 1835360622) {
                strM32834C = parsableByteArray.m32834C(iM32867q - 12);
            } else if (iM32867q2 == 1851878757) {
                strM32834C2 = parsableByteArray.m32834C(iM32867q - 12);
            } else {
                if (iM32867q2 == 1684108385) {
                    i4 = iM32858f;
                    i5 = iM32867q;
                }
                parsableByteArray.m32853V(iM32867q - 12);
            }
        }
        if (strM32834C == null || strM32834C2 == null || i4 == -1) {
            return null;
        }
        parsableByteArray.m32852U(i4);
        parsableByteArray.m32853V(16);
        return new InternalFrame(strM32834C, strM32834C2, parsableByteArray.m32834C(i5 - 16));
    }

    /* JADX INFO: renamed from: f */
    public static MdtaMetadataEntry m37778f(ParsableByteArray parsableByteArray, int i3, String str) {
        while (true) {
            int iM32858f = parsableByteArray.m32858f();
            if (iM32858f >= i3) {
                return null;
            }
            int iM32867q = parsableByteArray.m32867q();
            if (parsableByteArray.m32867q() == 1684108385) {
                int iM32867q2 = parsableByteArray.m32867q();
                int iM32867q3 = parsableByteArray.m32867q();
                int i4 = iM32867q - 16;
                byte[] bArr = new byte[i4];
                parsableByteArray.m32863l(bArr, 0, i4);
                return new MdtaMetadataEntry(str, bArr, iM32867q3, iM32867q2);
            }
            parsableByteArray.m32852U(iM32858f + iM32867q);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0011  */
    /* JADX INFO: renamed from: g */
    private static TextInformationFrame m37779g(ParsableByteArray parsableByteArray) {
        String str;
        int iM37782j = m37782j(parsableByteArray);
        if (iM37782j > 0) {
            String[] strArr = f44670a;
            if (iM37782j <= strArr.length) {
                str = strArr[iM37782j - 1];
            } else {
                str = null;
            }
        } else {
            str = null;
        }
        if (str != null) {
            return new TextInformationFrame("TCON", null, ImmutableList.m80194A(str));
        }
        Log.m32767i("MetadataUtil", "Failed to parse standard genre code");
        return null;
    }

    /* JADX INFO: renamed from: h */
    private static TextInformationFrame m37780h(int i3, String str, ParsableByteArray parsableByteArray) {
        int iM32867q = parsableByteArray.m32867q();
        if (parsableByteArray.m32867q() == 1684108385) {
            parsableByteArray.m32853V(8);
            return new TextInformationFrame(str, null, ImmutableList.m80194A(parsableByteArray.m32834C(iM32867q - 16)));
        }
        Log.m32767i("MetadataUtil", "Failed to parse text attribute: " + Atom.m37672a(i3));
        return null;
    }

    /* JADX INFO: renamed from: i */
    private static Id3Frame m37781i(int i3, String str, ParsableByteArray parsableByteArray, boolean z2, boolean z3) {
        int iM37782j = m37782j(parsableByteArray);
        if (z3) {
            iM37782j = Math.min(1, iM37782j);
        }
        if (iM37782j >= 0) {
            return z2 ? new TextInformationFrame(str, null, ImmutableList.m80194A(Integer.toString(iM37782j))) : new CommentFrame(C16907C.LANGUAGE_UNDETERMINED, str, Integer.toString(iM37782j));
        }
        Log.m32767i("MetadataUtil", "Failed to parse uint8 attribute: " + Atom.m37672a(i3));
        return null;
    }

    /* JADX INFO: renamed from: j */
    private static int m37782j(ParsableByteArray parsableByteArray) {
        parsableByteArray.m32853V(4);
        if (parsableByteArray.m32867q() == 1684108385) {
            parsableByteArray.m32853V(8);
            return parsableByteArray.m32839H();
        }
        Log.m32767i("MetadataUtil", "Failed to parse uint8 attribute value");
        return -1;
    }

    /* JADX INFO: renamed from: k */
    public static void m37783k(int i3, GaplessInfoHolder gaplessInfoHolder, Format.Builder builder) {
        if (i3 == 1 && gaplessInfoHolder.m37292a()) {
            builder.m31892R(gaplessInfoHolder.f44052a).m31893S(gaplessInfoHolder.f44053b);
        }
    }

    /* JADX INFO: renamed from: l */
    public static void m37784l(int i3, Metadata metadata, Format.Builder builder, Metadata... metadataArr) {
        Metadata metadata2 = new Metadata(new Metadata.Entry[0]);
        if (metadata != null) {
            for (int i4 = 0; i4 < metadata.m32107e(); i4++) {
                Metadata.Entry entryM32106d = metadata.m32106d(i4);
                if (entryM32106d instanceof MdtaMetadataEntry) {
                    MdtaMetadataEntry mdtaMetadataEntry = (MdtaMetadataEntry) entryM32106d;
                    if (!mdtaMetadataEntry.f39972b.equals("com.android.capture.fps")) {
                        metadata2 = metadata2.m32103a(mdtaMetadataEntry);
                    } else if (i3 == 2) {
                        metadata2 = metadata2.m32103a(mdtaMetadataEntry);
                    }
                }
            }
        }
        for (Metadata metadata3 : metadataArr) {
            metadata2 = metadata2.m32104b(metadata3);
        }
        if (metadata2.m32107e() > 0) {
            builder.m31902b0(metadata2);
        }
    }
}
