package com.google.android.exoplayer2.extractor.mp4;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.extractor.GaplessInfoHolder;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.id3.ApicFrame;
import com.google.android.exoplayer2.metadata.id3.CommentFrame;
import com.google.android.exoplayer2.metadata.id3.Id3Frame;
import com.google.android.exoplayer2.metadata.id3.InternalFrame;
import com.google.android.exoplayer2.metadata.id3.TextInformationFrame;
import com.google.android.exoplayer2.metadata.mp4.MdtaMetadataEntry;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.common.collect.ImmutableList;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.unity3d.services.UnityAdsConstants;

/* JADX INFO: loaded from: classes7.dex */
@Deprecated
final class MetadataUtil {

    /* JADX INFO: renamed from: a */
    static final String[] f75763a = {"Blues", "Classic Rock", "Country", "Dance", "Disco", "Funk", "Grunge", "Hip-Hop", "Jazz", "Metal", "New Age", "Oldies", "Other", "Pop", "R&B", "Rap", "Reggae", "Rock", "Techno", "Industrial", "Alternative", "Ska", "Death Metal", "Pranks", "Soundtrack", "Euro-Techno", "Ambient", "Trip-Hop", "Vocal", "Jazz+Funk", "Fusion", "Trance", "Classical", "Instrumental", "Acid", "House", "Game", "Sound Clip", "Gospel", "Noise", "AlternRock", "Bass", "Soul", "Punk", "Space", "Meditative", "Instrumental Pop", "Instrumental Rock", "Ethnic", "Gothic", "Darkwave", "Techno-Industrial", "Electronic", "Pop-Folk", "Eurodance", "Dream", "Southern Rock", "Comedy", "Cult", "Gangsta", "Top 40", "Christian Rap", "Pop/Funk", "Jungle", "Native American", "Cabaret", "New Wave", "Psychadelic", "Rave", "Showtunes", "Trailer", "Lo-Fi", "Tribal", "Acid Punk", "Acid Jazz", "Polka", "Retro", "Musical", "Rock & Roll", "Hard Rock", "Folk", "Folk-Rock", "National Folk", "Swing", "Fast Fusion", "Bebob", "Latin", "Revival", "Celtic", "Bluegrass", "Avantgarde", "Gothic Rock", "Progressive Rock", "Psychedelic Rock", "Symphonic Rock", "Slow Rock", "Big Band", "Chorus", "Easy Listening", "Acoustic", "Humour", "Speech", "Chanson", "Opera", "Chamber Music", "Sonata", "Symphony", "Booty Bass", "Primus", "Porn Groove", "Satire", "Slow Jam", "Club", "Tango", "Samba", "Folklore", "Ballad", "Power Ballad", "Rhythmic Soul", "Freestyle", "Duet", "Punk Rock", "Drum Solo", "A capella", "Euro-House", "Dance Hall", "Goa", "Drum & Bass", "Club-House", "Hardcore", "Terror", "Indie", "BritPop", "Afro-Punk", "Polsk Punk", "Beat", "Christian Gangsta Rap", "Heavy Metal", "Black Metal", "Crossover", "Contemporary Christian", "Christian Rock", "Merengue", "Salsa", "Thrash Metal", "Anime", "Jpop", "Synthpop", "Abstract", "Art Rock", "Baroque", "Bhangra", "Big beat", "Breakbeat", "Chillout", "Downtempo", "Dub", "EBM", "Eclectic", "Electro", "Electroclash", "Emo", "Experimental", "Garage", "Global", "IDM", "Illbient", "Industro-Goth", "Jam Band", "Krautrock", "Leftfield", "Lounge", "Math Rock", "New Romantic", "Nu-Breakz", "Post-Punk", "Post-Rock", "Psytrance", "Shoegaze", "Space Rock", "Trop Rock", "World Music", "Neoclassical", "Audiobook", "Audio theatre", "Neue Deutsche Welle", "Podcast", "Indie-Rock", "G-Funk", "Dubstep", "Garage Rock", "Psybient"};

    /* JADX INFO: renamed from: a */
    private static CommentFrame m69708a(int i3, ParsableByteArray parsableByteArray) {
        int iM73868q = parsableByteArray.m73868q();
        if (parsableByteArray.m73868q() == 1684108385) {
            parsableByteArray.m73854V(8);
            String strM73835C = parsableByteArray.m73835C(iM73868q - 16);
            return new CommentFrame(C16907C.LANGUAGE_UNDETERMINED, strM73835C, strM73835C);
        }
        Log.m73742i("MetadataUtil", "Failed to parse comment attribute: " + Atom.m69607a(i3));
        return null;
    }

    /* JADX INFO: renamed from: b */
    private static ApicFrame m69709b(ParsableByteArray parsableByteArray) {
        String str;
        int iM73868q = parsableByteArray.m73868q();
        if (parsableByteArray.m73868q() != 1684108385) {
            Log.m73742i("MetadataUtil", "Failed to parse cover art attribute");
            return null;
        }
        int iM69608b = Atom.m69608b(parsableByteArray.m73868q());
        if (iM69608b == 13) {
            str = "image/jpeg";
        } else {
            str = iM69608b == 14 ? "image/png" : null;
        }
        if (str == null) {
            Log.m73742i("MetadataUtil", "Unrecognized cover art flags: " + iM69608b);
            return null;
        }
        parsableByteArray.m73854V(4);
        int i3 = iM73868q - 16;
        byte[] bArr = new byte[i3];
        parsableByteArray.m73864l(bArr, 0, i3);
        return new ApicFrame(str, null, 3, bArr);
    }

    /* JADX INFO: renamed from: c */
    public static Metadata.Entry m69710c(ParsableByteArray parsableByteArray) {
        int iM73859f = parsableByteArray.m73859f() + parsableByteArray.m73868q();
        int iM73868q = parsableByteArray.m73868q();
        int i3 = (iM73868q >> 24) & 255;
        try {
            if (i3 == 169 || i3 == 253) {
                int i4 = 16777215 & iM73868q;
                if (i4 == 6516084) {
                    CommentFrame commentFrameM69708a = m69708a(iM73868q, parsableByteArray);
                    parsableByteArray.m73853U(iM73859f);
                    return commentFrameM69708a;
                }
                if (i4 == 7233901 || i4 == 7631467) {
                    TextInformationFrame textInformationFrameM69715h = m69715h(iM73868q, "TIT2", parsableByteArray);
                    parsableByteArray.m73853U(iM73859f);
                    return textInformationFrameM69715h;
                }
                if (i4 == 6516589 || i4 == 7828084) {
                    TextInformationFrame textInformationFrameM69715h2 = m69715h(iM73868q, "TCOM", parsableByteArray);
                    parsableByteArray.m73853U(iM73859f);
                    return textInformationFrameM69715h2;
                }
                if (i4 == 6578553) {
                    TextInformationFrame textInformationFrameM69715h3 = m69715h(iM73868q, "TDRC", parsableByteArray);
                    parsableByteArray.m73853U(iM73859f);
                    return textInformationFrameM69715h3;
                }
                if (i4 == 4280916) {
                    TextInformationFrame textInformationFrameM69715h4 = m69715h(iM73868q, "TPE1", parsableByteArray);
                    parsableByteArray.m73853U(iM73859f);
                    return textInformationFrameM69715h4;
                }
                if (i4 == 7630703) {
                    TextInformationFrame textInformationFrameM69715h5 = m69715h(iM73868q, "TSSE", parsableByteArray);
                    parsableByteArray.m73853U(iM73859f);
                    return textInformationFrameM69715h5;
                }
                if (i4 == 6384738) {
                    TextInformationFrame textInformationFrameM69715h6 = m69715h(iM73868q, "TALB", parsableByteArray);
                    parsableByteArray.m73853U(iM73859f);
                    return textInformationFrameM69715h6;
                }
                if (i4 == 7108978) {
                    TextInformationFrame textInformationFrameM69715h7 = m69715h(iM73868q, "USLT", parsableByteArray);
                    parsableByteArray.m73853U(iM73859f);
                    return textInformationFrameM69715h7;
                }
                if (i4 == 6776174) {
                    TextInformationFrame textInformationFrameM69715h8 = m69715h(iM73868q, "TCON", parsableByteArray);
                    parsableByteArray.m73853U(iM73859f);
                    return textInformationFrameM69715h8;
                }
                if (i4 == 6779504) {
                    TextInformationFrame textInformationFrameM69715h9 = m69715h(iM73868q, "TIT1", parsableByteArray);
                    parsableByteArray.m73853U(iM73859f);
                    return textInformationFrameM69715h9;
                }
            } else {
                if (iM73868q == 1735291493) {
                    TextInformationFrame textInformationFrameM69714g = m69714g(parsableByteArray);
                    parsableByteArray.m73853U(iM73859f);
                    return textInformationFrameM69714g;
                }
                if (iM73868q == 1684632427) {
                    TextInformationFrame textInformationFrameM69711d = m69711d(iM73868q, "TPOS", parsableByteArray);
                    parsableByteArray.m73853U(iM73859f);
                    return textInformationFrameM69711d;
                }
                if (iM73868q == 1953655662) {
                    TextInformationFrame textInformationFrameM69711d2 = m69711d(iM73868q, "TRCK", parsableByteArray);
                    parsableByteArray.m73853U(iM73859f);
                    return textInformationFrameM69711d2;
                }
                if (iM73868q == 1953329263) {
                    Id3Frame id3FrameM69716i = m69716i(iM73868q, "TBPM", parsableByteArray, true, false);
                    parsableByteArray.m73853U(iM73859f);
                    return id3FrameM69716i;
                }
                if (iM73868q == 1668311404) {
                    Id3Frame id3FrameM69716i2 = m69716i(iM73868q, "TCMP", parsableByteArray, true, true);
                    parsableByteArray.m73853U(iM73859f);
                    return id3FrameM69716i2;
                }
                if (iM73868q == 1668249202) {
                    ApicFrame apicFrameM69709b = m69709b(parsableByteArray);
                    parsableByteArray.m73853U(iM73859f);
                    return apicFrameM69709b;
                }
                if (iM73868q == 1631670868) {
                    TextInformationFrame textInformationFrameM69715h10 = m69715h(iM73868q, "TPE2", parsableByteArray);
                    parsableByteArray.m73853U(iM73859f);
                    return textInformationFrameM69715h10;
                }
                if (iM73868q == 1936682605) {
                    TextInformationFrame textInformationFrameM69715h11 = m69715h(iM73868q, "TSOT", parsableByteArray);
                    parsableByteArray.m73853U(iM73859f);
                    return textInformationFrameM69715h11;
                }
                if (iM73868q == 1936679276) {
                    TextInformationFrame textInformationFrameM69715h12 = m69715h(iM73868q, "TSO2", parsableByteArray);
                    parsableByteArray.m73853U(iM73859f);
                    return textInformationFrameM69715h12;
                }
                if (iM73868q == 1936679282) {
                    TextInformationFrame textInformationFrameM69715h13 = m69715h(iM73868q, "TSOA", parsableByteArray);
                    parsableByteArray.m73853U(iM73859f);
                    return textInformationFrameM69715h13;
                }
                if (iM73868q == 1936679265) {
                    TextInformationFrame textInformationFrameM69715h14 = m69715h(iM73868q, "TSOP", parsableByteArray);
                    parsableByteArray.m73853U(iM73859f);
                    return textInformationFrameM69715h14;
                }
                if (iM73868q == 1936679791) {
                    TextInformationFrame textInformationFrameM69715h15 = m69715h(iM73868q, "TSOC", parsableByteArray);
                    parsableByteArray.m73853U(iM73859f);
                    return textInformationFrameM69715h15;
                }
                if (iM73868q == 1920233063) {
                    Id3Frame id3FrameM69716i3 = m69716i(iM73868q, "ITUNESADVISORY", parsableByteArray, false, false);
                    parsableByteArray.m73853U(iM73859f);
                    return id3FrameM69716i3;
                }
                if (iM73868q == 1885823344) {
                    Id3Frame id3FrameM69716i4 = m69716i(iM73868q, "ITUNESGAPLESS", parsableByteArray, false, true);
                    parsableByteArray.m73853U(iM73859f);
                    return id3FrameM69716i4;
                }
                if (iM73868q == 1936683886) {
                    TextInformationFrame textInformationFrameM69715h16 = m69715h(iM73868q, "TVSHOWSORT", parsableByteArray);
                    parsableByteArray.m73853U(iM73859f);
                    return textInformationFrameM69715h16;
                }
                if (iM73868q == 1953919848) {
                    TextInformationFrame textInformationFrameM69715h17 = m69715h(iM73868q, "TVSHOW", parsableByteArray);
                    parsableByteArray.m73853U(iM73859f);
                    return textInformationFrameM69715h17;
                }
                if (iM73868q == 757935405) {
                    Id3Frame id3FrameM69712e = m69712e(parsableByteArray, iM73859f);
                    parsableByteArray.m73853U(iM73859f);
                    return id3FrameM69712e;
                }
            }
            Log.m73735b("MetadataUtil", "Skipped unknown metadata entry: " + Atom.m69607a(iM73868q));
            parsableByteArray.m73853U(iM73859f);
            return null;
        } catch (Throwable th) {
            parsableByteArray.m73853U(iM73859f);
            throw th;
        }
    }

    /* JADX INFO: renamed from: d */
    private static TextInformationFrame m69711d(int i3, String str, ParsableByteArray parsableByteArray) {
        int iM73868q = parsableByteArray.m73868q();
        if (parsableByteArray.m73868q() == 1684108385 && iM73868q >= 22) {
            parsableByteArray.m73854V(10);
            int iM73846N = parsableByteArray.m73846N();
            if (iM73846N > 0) {
                String str2 = "" + iM73846N;
                int iM73846N2 = parsableByteArray.m73846N();
                if (iM73846N2 > 0) {
                    str2 = str2 + UnityAdsConstants.DefaultUrls.AD_ASSET_PATH + iM73846N2;
                }
                return new TextInformationFrame(str, null, ImmutableList.m80194A(str2));
            }
        }
        Log.m73742i("MetadataUtil", "Failed to parse index/count attribute: " + Atom.m69607a(i3));
        return null;
    }

    /* JADX INFO: renamed from: e */
    private static Id3Frame m69712e(ParsableByteArray parsableByteArray, int i3) {
        String strM73835C = null;
        String strM73835C2 = null;
        int i4 = -1;
        int i5 = -1;
        while (parsableByteArray.m73859f() < i3) {
            int iM73859f = parsableByteArray.m73859f();
            int iM73868q = parsableByteArray.m73868q();
            int iM73868q2 = parsableByteArray.m73868q();
            parsableByteArray.m73854V(4);
            if (iM73868q2 == 1835360622) {
                strM73835C = parsableByteArray.m73835C(iM73868q - 12);
            } else if (iM73868q2 == 1851878757) {
                strM73835C2 = parsableByteArray.m73835C(iM73868q - 12);
            } else {
                if (iM73868q2 == 1684108385) {
                    i4 = iM73859f;
                    i5 = iM73868q;
                }
                parsableByteArray.m73854V(iM73868q - 12);
            }
        }
        if (strM73835C == null || strM73835C2 == null || i4 == -1) {
            return null;
        }
        parsableByteArray.m73853U(i4);
        parsableByteArray.m73854V(16);
        return new InternalFrame(strM73835C, strM73835C2, parsableByteArray.m73835C(i5 - 16));
    }

    /* JADX INFO: renamed from: f */
    public static MdtaMetadataEntry m69713f(ParsableByteArray parsableByteArray, int i3, String str) {
        while (true) {
            int iM73859f = parsableByteArray.m73859f();
            if (iM73859f >= i3) {
                return null;
            }
            int iM73868q = parsableByteArray.m73868q();
            if (parsableByteArray.m73868q() == 1684108385) {
                int iM73868q2 = parsableByteArray.m73868q();
                int iM73868q3 = parsableByteArray.m73868q();
                int i4 = iM73868q - 16;
                byte[] bArr = new byte[i4];
                parsableByteArray.m73864l(bArr, 0, i4);
                return new MdtaMetadataEntry(str, bArr, iM73868q3, iM73868q2);
            }
            parsableByteArray.m73853U(iM73859f + iM73868q);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0011  */
    /* JADX INFO: renamed from: g */
    private static TextInformationFrame m69714g(ParsableByteArray parsableByteArray) {
        String str;
        int iM69717j = m69717j(parsableByteArray);
        if (iM69717j > 0) {
            String[] strArr = f75763a;
            if (iM69717j <= strArr.length) {
                str = strArr[iM69717j - 1];
            } else {
                str = null;
            }
        } else {
            str = null;
        }
        if (str != null) {
            return new TextInformationFrame("TCON", null, ImmutableList.m80194A(str));
        }
        Log.m73742i("MetadataUtil", "Failed to parse standard genre code");
        return null;
    }

    /* JADX INFO: renamed from: h */
    private static TextInformationFrame m69715h(int i3, String str, ParsableByteArray parsableByteArray) {
        int iM73868q = parsableByteArray.m73868q();
        if (parsableByteArray.m73868q() == 1684108385) {
            parsableByteArray.m73854V(8);
            return new TextInformationFrame(str, null, ImmutableList.m80194A(parsableByteArray.m73835C(iM73868q - 16)));
        }
        Log.m73742i("MetadataUtil", "Failed to parse text attribute: " + Atom.m69607a(i3));
        return null;
    }

    /* JADX INFO: renamed from: i */
    private static Id3Frame m69716i(int i3, String str, ParsableByteArray parsableByteArray, boolean z2, boolean z3) {
        int iM69717j = m69717j(parsableByteArray);
        if (z3) {
            iM69717j = Math.min(1, iM69717j);
        }
        if (iM69717j >= 0) {
            return z2 ? new TextInformationFrame(str, null, ImmutableList.m80194A(Integer.toString(iM69717j))) : new CommentFrame(C16907C.LANGUAGE_UNDETERMINED, str, Integer.toString(iM69717j));
        }
        Log.m73742i("MetadataUtil", "Failed to parse uint8 attribute: " + Atom.m69607a(i3));
        return null;
    }

    /* JADX INFO: renamed from: j */
    private static int m69717j(ParsableByteArray parsableByteArray) {
        parsableByteArray.m73854V(4);
        if (parsableByteArray.m73868q() == 1684108385) {
            parsableByteArray.m73854V(8);
            return parsableByteArray.m73840H();
        }
        Log.m73742i("MetadataUtil", "Failed to parse uint8 attribute value");
        return -1;
    }

    /* JADX INFO: renamed from: k */
    public static void m69718k(int i3, GaplessInfoHolder gaplessInfoHolder, Format.Builder builder) {
        if (i3 == 1 && gaplessInfoHolder.m69375a()) {
            builder.m67617P(gaplessInfoHolder.f75308a).m67618Q(gaplessInfoHolder.f75309b);
        }
    }

    /* JADX INFO: renamed from: l */
    public static void m69719l(int i3, Metadata metadata, Metadata metadata2, Format.Builder builder, Metadata... metadataArr) {
        Metadata metadata3 = new Metadata(new Metadata.Entry[0]);
        if (i3 != 1 || metadata == null) {
            metadata = metadata3;
        }
        if (metadata2 != null) {
            for (int i4 = 0; i4 < metadata2.m70272e(); i4++) {
                Metadata.Entry entryM70271d = metadata2.m70271d(i4);
                if (entryM70271d instanceof MdtaMetadataEntry) {
                    MdtaMetadataEntry mdtaMetadataEntry = (MdtaMetadataEntry) entryM70271d;
                    if (!mdtaMetadataEntry.f76636b.equals("com.android.capture.fps")) {
                        metadata = metadata.m70268a(mdtaMetadataEntry);
                    } else if (i3 == 2) {
                        metadata = metadata.m70268a(mdtaMetadataEntry);
                    }
                }
            }
        }
        for (Metadata metadata4 : metadataArr) {
            metadata = metadata.m70269b(metadata4);
        }
        if (metadata.m70272e() > 0) {
            builder.m67627Z(metadata);
        }
    }
}
