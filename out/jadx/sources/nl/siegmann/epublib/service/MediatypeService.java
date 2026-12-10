package nl.siegmann.epublib.service;

import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import nl.siegmann.epublib.domain.MediaType;
import nl.siegmann.epublib.util.StringUtil;

/* JADX INFO: loaded from: classes14.dex */
public class MediatypeService {

    /* JADX INFO: renamed from: a */
    public static final MediaType f184276a;

    /* JADX INFO: renamed from: b */
    public static final MediaType f184277b;

    /* JADX INFO: renamed from: c */
    public static final MediaType f184278c;

    /* JADX INFO: renamed from: d */
    public static final MediaType f184279d;

    /* JADX INFO: renamed from: e */
    public static final MediaType f184280e;

    /* JADX INFO: renamed from: f */
    public static final MediaType f184281f;

    /* JADX INFO: renamed from: g */
    public static final MediaType f184282g;

    /* JADX INFO: renamed from: h */
    public static final MediaType f184283h;

    /* JADX INFO: renamed from: i */
    public static final MediaType f184284i;

    /* JADX INFO: renamed from: j */
    public static final MediaType f184285j;

    /* JADX INFO: renamed from: k */
    public static final MediaType f184286k;

    /* JADX INFO: renamed from: l */
    public static final MediaType f184287l;

    /* JADX INFO: renamed from: m */
    public static final MediaType f184288m;

    /* JADX INFO: renamed from: n */
    public static final MediaType f184289n;

    /* JADX INFO: renamed from: o */
    public static final MediaType f184290o;

    /* JADX INFO: renamed from: p */
    public static final MediaType f184291p;

    /* JADX INFO: renamed from: q */
    public static final MediaType f184292q;

    /* JADX INFO: renamed from: r */
    public static final MediaType f184293r;

    /* JADX INFO: renamed from: s */
    public static MediaType[] f184294s;

    /* JADX INFO: renamed from: t */
    public static Map f184295t;

    static {
        MediaType mediaType = new MediaType("application/xhtml+xml", ".xhtml", new String[]{".htm", ".html", ".xhtml"});
        f184276a = mediaType;
        MediaType mediaType2 = new MediaType("application/epub+zip", ".epub");
        f184277b = mediaType2;
        MediaType mediaType3 = new MediaType("application/x-dtbncx+xml", ".ncx");
        f184278c = mediaType3;
        MediaType mediaType4 = new MediaType("text/javascript", ".js");
        f184279d = mediaType4;
        MediaType mediaType5 = new MediaType("text/css", ".css");
        f184280e = mediaType5;
        MediaType mediaType6 = new MediaType("image/jpeg", ".jpg", new String[]{".jpg", ".jpeg"});
        f184281f = mediaType6;
        MediaType mediaType7 = new MediaType("image/png", ".png");
        f184282g = mediaType7;
        MediaType mediaType8 = new MediaType("image/gif", ".gif");
        f184283h = mediaType8;
        MediaType mediaType9 = new MediaType("image/svg+xml", ".svg");
        f184284i = mediaType9;
        MediaType mediaType10 = new MediaType("application/x-truetype-font", ".ttf");
        f184285j = mediaType10;
        MediaType mediaType11 = new MediaType("application/vnd.ms-opentype", ".otf");
        f184286k = mediaType11;
        MediaType mediaType12 = new MediaType("application/font-woff", ".woff");
        f184287l = mediaType12;
        MediaType mediaType13 = new MediaType(MimeTypes.AUDIO_MPEG, ".mp3");
        f184288m = mediaType13;
        MediaType mediaType14 = new MediaType("audio/ogg", ".ogg");
        f184289n = mediaType14;
        MediaType mediaType15 = new MediaType(MimeTypes.VIDEO_MP4, ".mp4");
        f184290o = mediaType15;
        MediaType mediaType16 = new MediaType("application/smil+xml", ".smil");
        f184291p = mediaType16;
        MediaType mediaType17 = new MediaType("application/adobe-page-template+xml", ".xpgt");
        f184292q = mediaType17;
        MediaType mediaType18 = new MediaType("application/pls+xml", ".pls");
        f184293r = mediaType18;
        int i3 = 0;
        f184294s = new MediaType[]{mediaType, mediaType2, mediaType6, mediaType7, mediaType8, mediaType5, mediaType9, mediaType10, mediaType3, mediaType17, mediaType11, mediaType12, mediaType16, mediaType18, mediaType4, mediaType13, mediaType15, mediaType14};
        f184295t = new HashMap();
        while (true) {
            MediaType[] mediaTypeArr = f184294s;
            if (i3 >= mediaTypeArr.length) {
                return;
            }
            f184295t.put(mediaTypeArr[i3].getName(), f184294s[i3]);
            i3++;
        }
    }

    /* JADX INFO: renamed from: a */
    public static MediaType m161884a(String str) {
        for (MediaType mediaType : f184295t.values()) {
            Iterator it = mediaType.m161773b().iterator();
            while (it.hasNext()) {
                if (StringUtil.m161899d(str, (String) it.next())) {
                    return mediaType;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static MediaType m161885b(String str) {
        return (MediaType) f184295t.get(str);
    }

    /* JADX INFO: renamed from: c */
    public static boolean m161886c(MediaType mediaType) {
        return mediaType == f184281f || mediaType == f184282g || mediaType == f184283h;
    }
}
