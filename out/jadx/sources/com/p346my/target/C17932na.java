package com.p346my.target;

import android.text.TextUtils;
import android.util.Xml;
import androidx.core.app.NotificationCompat;
import androidx.core.util.Consumer;
import com.json.C13467f5;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.source.chunk.ChunkedTrackBlacklistUtil;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.p346my.target.common.models.AudioData;
import com.p346my.target.common.models.VideoData;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import org.json.JSONException;
import org.json.JSONObject;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: renamed from: com.my.target.na */
/* JADX INFO: loaded from: classes2.dex */
public final class C17932na {

    /* JADX INFO: renamed from: l */
    public static final String[] f128647l = {MimeTypes.VIDEO_MP4, "application/vnd.apple.mpegurl", "application/x-mpegurl"};

    /* JADX INFO: renamed from: m */
    public static final String[] f128648m = {"AdVerifications", "linkTxt"};

    /* JADX INFO: renamed from: a */
    public final C17853j f128649a;

    /* JADX INFO: renamed from: b */
    public final C18018s f128650b;

    /* JADX INFO: renamed from: c */
    public final ArrayList f128651c = new ArrayList();

    /* JADX INFO: renamed from: d */
    public final ArrayList f128652d = new ArrayList();

    /* JADX INFO: renamed from: e */
    public final ArrayList f128653e = new ArrayList();

    /* JADX INFO: renamed from: f */
    public final ArrayList f128654f = new ArrayList();

    /* JADX INFO: renamed from: g */
    public final ArrayList f128655g = new ArrayList();

    /* JADX INFO: renamed from: h */
    public boolean f128656h;

    /* JADX INFO: renamed from: i */
    public String f128657i;

    /* JADX INFO: renamed from: j */
    public C18018s f128658j;

    /* JADX INFO: renamed from: k */
    public C17976p7 f128659k;

    /* JADX INFO: renamed from: com.my.target.na$a */
    /* JADX INFO: loaded from: classes12.dex */
    public class a {

        /* JADX INFO: renamed from: a */
        public final String f128660a;

        /* JADX INFO: renamed from: b */
        public C17732c f128661b;

        /* JADX INFO: renamed from: c */
        public String f128662c;

        /* JADX INFO: renamed from: d */
        public String f128663d;

        public a(String str) {
            this.f128660a = str;
        }

        /* JADX INFO: renamed from: a */
        public void m117470a(String str) {
            String str2;
            C17932na c17932na;
            String str3;
            String str4;
            if (TextUtils.isEmpty(str)) {
                c17932na = C17932na.this;
                str3 = this.f128660a;
                str2 = "Bad value";
                str4 = "VAST adChoices declared but it's content is empty";
            } else {
                str2 = "Json error";
                if (this.f128661b == null) {
                    try {
                        this.f128661b = C17915ma.m117348a().m117349a(new JSONObject(str));
                        AbstractC17864ja.m117087a("VastParser: Parsed adChoices for creative (id = " + this.f128660a + ")");
                        return;
                    } catch (JSONException e3) {
                        C17932na.this.m117440a(this.f128660a, "Json error", "VAST adChoices json error: " + e3.getMessage());
                        this.f128661b = null;
                        return;
                    }
                }
                c17932na = C17932na.this;
                str3 = this.f128660a;
                str4 = "VAST duplicate adChoices for creativeId = " + this.f128660a;
            }
            c17932na.m117440a(str3, str2, str4);
        }

        /* JADX INFO: renamed from: b */
        public void m117471b(String str) {
            if (TextUtils.isEmpty(str)) {
                C17932na.this.m117440a(this.f128660a, "Bad value", "VAST adDisclaimer declared but it's content is empty");
                return;
            }
            if (this.f128662c == null) {
                this.f128662c = str;
                return;
            }
            C17932na.this.m117440a(this.f128660a, "Json error", "VAST duplicate adDisclaimer for creativeId = " + this.f128660a);
        }

        /* JADX INFO: renamed from: c */
        public void m117472c(String str) {
            if (TextUtils.isEmpty(str)) {
                C17932na.this.m117440a(this.f128660a, "Bad value", "VAST ageRestrictions declared but it's content is empty");
                return;
            }
            if (this.f128663d == null) {
                this.f128663d = str;
                return;
            }
            C17932na.this.m117440a(this.f128660a, "Json error", "VAST duplicate ageRestrictions for creativeId = " + this.f128660a);
        }
    }

    public C17932na(C17853j c17853j, C18018s c18018s) {
        this.f128649a = c17853j;
        this.f128650b = c18018s;
        this.f128659k = c18018s.m117861v();
    }

    /* JADX INFO: renamed from: a */
    public static C17932na m117425a(C17853j c17853j, C18018s c18018s) {
        return new C17932na(c17853j, c18018s);
    }

    /* JADX INFO: renamed from: a */
    public static String m117426a(String str) {
        return str.replaceAll("&amp;", C14170v8.i.f104244c).replaceAll("&lt;", "<").replaceAll("&gt;", ">").trim();
    }

    /* JADX INFO: renamed from: a */
    public static String m117427a(String str, XmlPullParser xmlPullParser) {
        return xmlPullParser.getAttributeValue(null, str);
    }

    /* JADX INFO: renamed from: f */
    public static int m117428f(XmlPullParser xmlPullParser) {
        try {
            return xmlPullParser.getEventType();
        } catch (Throwable th) {
            AbstractC17864ja.m117087a("VastParser: Error - " + th.getMessage());
            return Integer.MIN_VALUE;
        }
    }

    /* JADX INFO: renamed from: i */
    public static int m117429i(XmlPullParser xmlPullParser) {
        try {
            return xmlPullParser.next();
        } catch (Throwable th) {
            AbstractC17864ja.m117087a("VastParser: Error - " + th.getMessage());
            return Integer.MIN_VALUE;
        }
    }

    /* JADX INFO: renamed from: j */
    public static int m117430j(XmlPullParser xmlPullParser) {
        try {
            return xmlPullParser.nextTag();
        } catch (Throwable th) {
            AbstractC17864ja.m117087a("VastParser: Error - " + th.getMessage());
            return Integer.MIN_VALUE;
        }
    }

    /* JADX INFO: renamed from: k */
    public static String m117431k(XmlPullParser xmlPullParser) {
        String text;
        if (m117429i(xmlPullParser) == 4) {
            text = xmlPullParser.getText();
            m117430j(xmlPullParser);
        } else {
            AbstractC17864ja.m117087a("VastParser: No text - " + xmlPullParser.getName());
            text = "";
        }
        return text.trim();
    }

    /* JADX INFO: renamed from: l */
    public static void m117432l(XmlPullParser xmlPullParser) {
        if (m117428f(xmlPullParser) != 2) {
            return;
        }
        int i3 = 1;
        while (i3 != 0) {
            int iM117429i = m117429i(xmlPullParser);
            if (iM117429i == 2) {
                i3++;
            } else if (iM117429i == 3) {
                i3--;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m117433a() {
        ArrayList arrayListM117859t = this.f128650b.m117859t();
        if (arrayListM117859t != null) {
            this.f128651c.addAll(arrayListM117859t);
        }
        ArrayList arrayListM117854o = this.f128650b.m117854o();
        if (arrayListM117854o != null) {
            this.f128654f.addAll(arrayListM117854o);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m117434a(float f3, String str, AbstractC17715b abstractC17715b) {
        C17724b8 c17724b8M116511a = C17724b8.m116511a(str);
        if (abstractC17715b == null || abstractC17715b.getDuration() <= 0.0f) {
            c17724b8M116511a.m116512a(f3);
            this.f128653e.add(c17724b8M116511a);
        } else {
            c17724b8M116511a.m116513b(abstractC17715b.getDuration() * (f3 / 100.0f));
            abstractC17715b.getStatHolder().m116685a(c17724b8M116511a);
        }
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void m117437a(AbstractC17715b abstractC17715b, a aVar) {
        C17732c c17732c = aVar.f128661b;
        if (c17732c != null) {
            abstractC17715b.setAdChoices(c17732c);
        }
        String str = aVar.f128662c;
        if (str != null) {
            abstractC17715b.setDisclaimer(str);
        }
        String str2 = aVar.f128663d;
        if (str2 != null) {
            abstractC17715b.setAgeRestrictions(str2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0064  */
    /* JADX INFO: renamed from: a */
    public void m117436a(C17757d5 c17757d5, String str) {
        float fM117451b;
        if (str == null) {
            fM117451b = -1.0f;
        } else if (str.contains("%")) {
            int i3 = Integer.parseInt(str.substring(0, str.length() - 1));
            AbstractC17864ja.m117087a("VastParser: Linear skipoffset is " + str + " [%]");
            fM117451b = (c17757d5.getDuration() / 100.0f) * ((float) i3);
        } else if (str.contains(StringUtils.PROCESS_POSTFIX_DELIMITER)) {
            try {
                fM117451b = m117451b(str);
            } catch (Throwable unused) {
                m117440a(c17757d5.getId(), "Bad value", "Failed to convert ISO time skipoffset string " + str);
                fM117451b = -1.0f;
            }
        } else {
            fM117451b = -1.0f;
        }
        if (fM117451b > 0.0f) {
            c17757d5.setAllowCloseDelay(fM117451b);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m117438a(String str, String str2, AbstractC17715b abstractC17715b) {
        float fM117451b;
        try {
            fM117451b = m117451b(str);
        } catch (Throwable unused) {
            fM117451b = -1.0f;
        }
        if (fM117451b < 0.0f) {
            AbstractC17864ja.m117087a("VastParser: Unable to parse progress stat with value " + str);
            return;
        }
        C17724b8 c17724b8M116511a = C17724b8.m116511a(str2);
        c17724b8M116511a.m116513b(fM117451b);
        if (abstractC17715b != null) {
            abstractC17715b.getStatHolder().m116685a(c17724b8M116511a);
        } else {
            this.f128652d.add(c17724b8M116511a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0045  */
    /* JADX WARN: Code duplicated, block: B:23:0x0049  */
    /* JADX INFO: renamed from: a */
    public final void m117439a(String str, String str2, AbstractC17715b abstractC17715b, boolean z2) {
        String str3;
        float f3;
        if (!"start".equalsIgnoreCase(str)) {
            if ("firstQuartile".equalsIgnoreCase(str)) {
                f3 = 25.0f;
            } else if (CampaignEx.JSON_NATIVE_VIDEO_MIDPOINT.equalsIgnoreCase(str)) {
                f3 = 50.0f;
            } else if ("thirdQuartile".equalsIgnoreCase(str)) {
                f3 = 75.0f;
            } else if (CampaignEx.JSON_NATIVE_VIDEO_COMPLETE.equalsIgnoreCase(str)) {
                f3 = 100.0f;
            } else if ("creativeView".equalsIgnoreCase(str)) {
                if (z2) {
                    str3 = C13467f5.f100134u;
                } else {
                    str3 = "playbackStarted";
                }
            } else if (CampaignEx.JSON_NATIVE_VIDEO_MUTE.equalsIgnoreCase(str)) {
                str3 = "volumeOff";
            } else if (CampaignEx.JSON_NATIVE_VIDEO_UNMUTE.equalsIgnoreCase(str)) {
                str3 = "volumeOn";
            } else if (CampaignEx.JSON_NATIVE_VIDEO_PAUSE.equalsIgnoreCase(str)) {
                str3 = "playbackPaused";
            } else if (CampaignEx.JSON_NATIVE_VIDEO_RESUME.equalsIgnoreCase(str)) {
                str3 = "playbackResumed";
            } else if ("fullscreen".equalsIgnoreCase(str)) {
                str3 = "fullscreenOn";
            } else if ("exitFullscreen".equalsIgnoreCase(str)) {
                str3 = "fullscreenOff";
            } else if ("skip".equalsIgnoreCase(str)) {
                str3 = "closedByUser";
            } else if ("error".equalsIgnoreCase(str)) {
                str3 = "error";
            } else if ("ClickTracking".equalsIgnoreCase(str)) {
                str3 = "click";
            } else {
                if (!CampaignEx.JSON_NATIVE_VIDEO_CLOSE.equalsIgnoreCase(str) && !"closeLinear".equalsIgnoreCase(str)) {
                    return;
                }
                str3 = "closedByUser";
            }
            m117434a(f3, str2, abstractC17715b);
            return;
        }
        if (z2) {
            str3 = C13467f5.f100134u;
        } else {
            str3 = "playbackStarted";
        }
        m117453b(str3, str2, abstractC17715b);
    }

    /* JADX INFO: renamed from: a */
    public void m117440a(String str, String str2, String str3) {
        AbstractC17864ja.m117088b("VastParser: Error " + str2 + " with banner id " + str + " - " + str3);
    }

    /* JADX INFO: renamed from: a */
    public final void m117441a(XmlPullParser xmlPullParser) {
        while (m117430j(xmlPullParser) == 2) {
            if (m117428f(xmlPullParser) == 2) {
                String name = xmlPullParser.getName();
                if ("Wrapper".equals(name)) {
                    this.f128656h = true;
                    AbstractC17864ja.m117087a("VastParser: VAST file contains wrapped ad information");
                    int iM117797B = this.f128650b.m117797B();
                    if (iM117797B < 5) {
                        m117442a(xmlPullParser, iM117797B);
                    } else {
                        AbstractC17864ja.m117087a("VastParser: Got VAST wrapper, but max redirects limit exceeded");
                        m117432l(xmlPullParser);
                    }
                } else if ("InLine".equals(name)) {
                    this.f128656h = false;
                    AbstractC17864ja.m117087a("VastParser: VAST file contains inline ad information.");
                    m117467h(xmlPullParser);
                } else {
                    m117432l(xmlPullParser);
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m117442a(XmlPullParser xmlPullParser, int i3) {
        String strM117431k = null;
        while (m117430j(xmlPullParser) == 2) {
            if (m117428f(xmlPullParser) == 2) {
                String name = xmlPullParser.getName();
                if ("Impression".equals(name)) {
                    m117466g(xmlPullParser);
                } else if ("Creatives".equals(name)) {
                    m117459c(xmlPullParser);
                } else if ("Extensions".equals(name)) {
                    m117464e(xmlPullParser);
                } else if ("VASTAdTagURI".equals(name)) {
                    strM117431k = m117431k(xmlPullParser);
                } else if ("AdVerifications".equals(name)) {
                    m117454b(xmlPullParser);
                } else {
                    m117432l(xmlPullParser);
                }
            }
        }
        if (strM117431k == null) {
            AbstractC17864ja.m117087a("VastParser: Got VAST wrapper, but no vastAdTagUri");
            return;
        }
        String strM117855p = this.f128650b.m117855p();
        C18018s c18018sM117795b = C18018s.m117795b(strM117431k);
        this.f128658j = c18018sM117795b;
        c18018sM117795b.m117834e(i3 + 1);
        this.f128658j.m117827c(this.f128651c);
        this.f128658j.m117810a(this.f128659k);
        C18018s c18018s = this.f128658j;
        if (TextUtils.isEmpty(strM117855p)) {
            strM117855p = this.f128657i;
        }
        c18018s.m117832d(strM117855p);
        this.f128658j.m117820b(this.f128654f);
        this.f128658j.m117819b(this.f128650b.m117829d());
        this.f128658j.m117825c(this.f128650b.m117837f());
        this.f128658j.m117835e(this.f128650b.m117842h());
        this.f128658j.m117839f(this.f128650b.m117844i());
        this.f128658j.m117841g(this.f128650b.m117846j());
        this.f128658j.m117847j(this.f128650b.m117856q());
        this.f128658j.m117851l(this.f128650b.m117863x());
        this.f128658j.m117806a(this.f128650b.m117833e());
        this.f128658j.m117831d(this.f128650b.m117840g());
        this.f128658j.m117808a(this.f128650b.m117804a());
        this.f128658j.m117826c(this.f128650b.m117815b());
        C17762da c17762daM117852m = this.f128658j.m117852m();
        c17762daM117852m.m116688a((List) this.f128652d);
        c17762daM117852m.m116687a(this.f128653e);
        c17762daM117852m.m116686a(this.f128650b.m117852m(), -1.0f);
        this.f128650b.m117811a(this.f128658j);
    }

    /* JADX INFO: renamed from: a */
    public final void m117443a(XmlPullParser xmlPullParser, AbstractC17715b abstractC17715b, boolean z2) {
        while (m117430j(xmlPullParser) == 2) {
            if (m117428f(xmlPullParser) == 2) {
                if ("Tracking".equals(xmlPullParser.getName())) {
                    String strM117427a = m117427a(NotificationCompat.CATEGORY_EVENT, xmlPullParser);
                    String strM117427a2 = m117427a("offset", xmlPullParser);
                    if (strM117427a != null) {
                        if (!NotificationCompat.CATEGORY_PROGRESS.equals(strM117427a) || TextUtils.isEmpty(strM117427a2)) {
                            m117439a(strM117427a, m117431k(xmlPullParser), abstractC17715b, z2);
                        } else if (strM117427a2.endsWith("%")) {
                            try {
                                m117434a(Integer.parseInt(strM117427a2.replace("%", "")), m117431k(xmlPullParser), abstractC17715b);
                            } catch (Throwable unused) {
                                AbstractC17864ja.m117087a("VastParser: Unable to parse progress stat with value " + strM117427a2);
                            }
                        } else {
                            m117438a(strM117427a2, m117431k(xmlPullParser), abstractC17715b);
                        }
                    }
                    AbstractC17864ja.m117087a("VastParser: Added VAST tracking \"" + strM117427a + "\"");
                } else {
                    m117432l(xmlPullParser);
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m117444a(XmlPullParser xmlPullParser, C17757d5 c17757d5) {
        AudioData audioDataNewAudioData;
        int i3;
        while (m117430j(xmlPullParser) == 2) {
            if (m117428f(xmlPullParser) == 2) {
                if ("MediaFile".equals(xmlPullParser.getName())) {
                    String strM117427a = m117427a("type", xmlPullParser);
                    String strM117427a2 = m117427a("bitrate", xmlPullParser);
                    String strM117426a = m117426a(m117431k(xmlPullParser));
                    if (TextUtils.isEmpty(strM117427a) || TextUtils.isEmpty(strM117426a) || !strM117427a.toLowerCase(Locale.ROOT).trim().startsWith("audio")) {
                        audioDataNewAudioData = null;
                    } else {
                        if (strM117427a2 != null) {
                            try {
                                i3 = Integer.parseInt(strM117427a2);
                            } catch (Throwable unused) {
                                i3 = 0;
                            }
                        } else {
                            i3 = 0;
                        }
                        audioDataNewAudioData = AudioData.newAudioData(strM117426a);
                        audioDataNewAudioData.setBitrate(i3);
                    }
                    if (audioDataNewAudioData == null) {
                        AbstractC17864ja.m117087a("VastParser: Skipping unsupported VAST file (mimetype=" + strM117427a + ",url=" + strM117426a);
                    } else {
                        c17757d5.setMediaData(audioDataNewAudioData);
                    }
                } else {
                    m117432l(xmlPullParser);
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m117445a(XmlPullParser xmlPullParser, C17757d5 c17757d5, String str) {
        while (m117430j(xmlPullParser) == 2) {
            String name = xmlPullParser.getName();
            if (m117428f(xmlPullParser) == 2) {
                if ("Duration".equals(name)) {
                    if (c17757d5 == null) {
                        continue;
                    } else if (!m117456b(xmlPullParser, c17757d5)) {
                        return;
                    } else {
                        m117436a(c17757d5, str);
                    }
                } else if ("TrackingEvents".equals(name)) {
                    m117443a(xmlPullParser, (AbstractC17715b) c17757d5, false);
                } else if ("MediaFiles".equals(name)) {
                    if (c17757d5 == null) {
                        continue;
                    } else {
                        m117460c(xmlPullParser, c17757d5);
                        if (c17757d5.getMediaData() == null) {
                            AbstractC17864ja.m117087a("VastParser: Unable to find valid mediafile!");
                            return;
                        }
                    }
                } else if ("VideoClicks".equals(name)) {
                    m117463d(xmlPullParser, c17757d5);
                } else {
                    m117432l(xmlPullParser);
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m117446a(XmlPullParser xmlPullParser, a aVar) {
        while (m117430j(xmlPullParser) == 2) {
            if (m117428f(xmlPullParser) == 2) {
                if ("CreativeExtension".equals(xmlPullParser.getName())) {
                    m117448a(xmlPullParser, m117427a("type", xmlPullParser), aVar);
                } else {
                    m117432l(xmlPullParser);
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m117447a(XmlPullParser xmlPullParser, String str) {
        String id;
        String str2;
        final a aVar = new a(str);
        boolean z2 = false;
        int size = 0;
        while (m117430j(xmlPullParser) == 2) {
            if (m117428f(xmlPullParser) == 2) {
                String name = xmlPullParser.getName();
                if ("CreativeExtensions".equals(name)) {
                    m117446a(xmlPullParser, aVar);
                } else {
                    C17757d5 c17757d5NewBanner = null;
                    String str3 = null;
                    if ("Linear".equals(name)) {
                        if (!this.f128656h) {
                            c17757d5NewBanner = C17757d5.newBanner();
                            c17757d5NewBanner.setId(str != null ? str : "");
                        }
                        m117445a(xmlPullParser, c17757d5NewBanner, m117427a("skipoffset", xmlPullParser));
                        if (c17757d5NewBanner != null) {
                            if (c17757d5NewBanner.getDuration() <= 0.0f) {
                                id = c17757d5NewBanner.getId();
                                str2 = "VAST has no valid Duration";
                            } else if (c17757d5NewBanner.getMediaData() != null) {
                                this.f128655g.add(c17757d5NewBanner);
                                z2 = true;
                            } else {
                                id = c17757d5NewBanner.getId();
                                str2 = "VAST has no valid mediaData";
                            }
                            m117440a(id, "Required field", str2);
                        }
                    } else if (name == null || !name.equals("CompanionAds")) {
                        m117432l(xmlPullParser);
                    } else {
                        String strM117427a = m117427a("required", xmlPullParser);
                        if (strM117427a == null || "all".equals(strM117427a) || "any".equals(strM117427a) || "none".equals(strM117427a)) {
                            str3 = strM117427a;
                        } else {
                            m117440a(str, "Bad value", "Wrong companion required attribute:" + strM117427a);
                        }
                        int size2 = this.f128654f.size();
                        m117455b(xmlPullParser, str, str3);
                        size = this.f128654f.size() - size2;
                        AbstractC17864ja.m117087a("VastParser: parsed " + size + " companion banners");
                    }
                }
            }
        }
        m117450a(z2, size, new Consumer() { // from class: com.my.target.fd
            @Override // androidx.core.util.Consumer
            public final void accept(Object obj) {
                this.f128113b.m117437a(aVar, (AbstractC17715b) obj);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public final void m117448a(XmlPullParser xmlPullParser, String str, a aVar) {
        if ("adChoices".equals(str)) {
            AbstractC17864ja.m117087a("VastParser: Found adChoices for creative (id = " + aVar.f128660a + ")");
            aVar.m117470a(m117426a(m117431k(xmlPullParser)));
            return;
        }
        if ("adDisclaimer".equals(str)) {
            AbstractC17864ja.m117087a("VastParser: Found adDisclaimer for creative (id = " + aVar.f128660a + ")");
            aVar.m117471b(m117431k(xmlPullParser));
            return;
        }
        if (!"adAgeRestriction".equals(str)) {
            m117432l(xmlPullParser);
            return;
        }
        AbstractC17864ja.m117087a("VastParser: Found adAgeRestrictions for creative (id = " + aVar.f128660a + ")");
        aVar.m117472c(m117431k(xmlPullParser));
    }

    /* JADX INFO: renamed from: a */
    public final void m117449a(XmlPullParser xmlPullParser, String str, String str2) {
        if (m117428f(xmlPullParser) != 2) {
            return;
        }
        String name = xmlPullParser.getName();
        if (name == null || !name.equals("Companion")) {
            m117432l(xmlPullParser);
            return;
        }
        String strM117427a = m117427a("width", xmlPullParser);
        String strM117427a2 = m117427a("height", xmlPullParser);
        String strM117427a3 = m117427a("id", xmlPullParser);
        C17770e1 c17770e1NewBanner = C17770e1.newBanner();
        if (strM117427a3 == null) {
            strM117427a3 = "";
        }
        c17770e1NewBanner.setId(strM117427a3);
        try {
            c17770e1NewBanner.setWidth(Integer.parseInt(strM117427a));
            c17770e1NewBanner.setHeight(Integer.parseInt(strM117427a2));
        } catch (Throwable unused) {
            m117440a(str, "Bad value", "Unable  to convert required companion attributes, width = " + strM117427a + " height = " + strM117427a2);
        }
        c17770e1NewBanner.setRequired(str2);
        String strM117427a4 = m117427a("assetWidth", xmlPullParser);
        String strM117427a5 = m117427a("assetHeight", xmlPullParser);
        try {
            if (!TextUtils.isEmpty(strM117427a4)) {
                c17770e1NewBanner.setAssetWidth(Integer.parseInt(strM117427a4));
            }
            if (!TextUtils.isEmpty(strM117427a5)) {
                c17770e1NewBanner.setAssetHeight(Integer.parseInt(strM117427a5));
            }
        } catch (Throwable th) {
            AbstractC17864ja.m117087a("VastParser: Wrong VAST asset dimensions - " + th.getMessage());
        }
        String strM117427a6 = m117427a("expandedWidth", xmlPullParser);
        String strM117427a7 = m117427a("expandedHeight", xmlPullParser);
        try {
            if (!TextUtils.isEmpty(strM117427a6)) {
                c17770e1NewBanner.setExpandedWidth(Integer.parseInt(strM117427a6));
            }
            if (!TextUtils.isEmpty(strM117427a7)) {
                c17770e1NewBanner.setExpandedHeight(Integer.parseInt(strM117427a7));
            }
        } catch (Throwable th2) {
            AbstractC17864ja.m117087a("VastParser: Wrong VAST expanded dimensions " + th2.getMessage());
        }
        c17770e1NewBanner.setAdSlotID(m117427a("adSlotID", xmlPullParser));
        c17770e1NewBanner.setApiFramework(m117427a("apiFramework", xmlPullParser));
        this.f128654f.add(c17770e1NewBanner);
        while (m117430j(xmlPullParser) == 2) {
            String name2 = xmlPullParser.getName();
            if ("StaticResource".equals(name2)) {
                c17770e1NewBanner.setStaticResource(C17898la.m117273a(m117431k(xmlPullParser)));
            } else if ("HTMLResource".equals(name2)) {
                c17770e1NewBanner.setHtmlResource(C17898la.m117273a(m117431k(xmlPullParser)));
            } else if ("IFrameResource".equals(name2)) {
                c17770e1NewBanner.setIframeResource(C17898la.m117273a(m117431k(xmlPullParser)));
            } else if ("CompanionClickThrough".equals(name2)) {
                String strM117431k = m117431k(xmlPullParser);
                if (!TextUtils.isEmpty(strM117431k)) {
                    c17770e1NewBanner.setTrackingLink(m117426a(strM117431k));
                }
            } else if ("CompanionClickTracking".equals(name2)) {
                String strM117431k2 = m117431k(xmlPullParser);
                if (!TextUtils.isEmpty(strM117431k2)) {
                    c17770e1NewBanner.getStatHolder().m116685a(C17743ca.m116620a("click", strM117431k2));
                }
            } else if ("TrackingEvents".equals(name2)) {
                m117443a(xmlPullParser, (AbstractC17715b) c17770e1NewBanner, true);
            } else {
                m117432l(xmlPullParser);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m117450a(boolean z2, int i3, Consumer consumer) {
        if (z2) {
            ArrayList arrayList = this.f128655g;
            consumer.accept((C17757d5) arrayList.get(arrayList.size() - 1));
        } else {
            for (int size = this.f128654f.size() - i3; size < this.f128654f.size(); size++) {
                consumer.accept((C17770e1) this.f128654f.get(size));
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public float m117451b(String str) {
        long j3;
        try {
            if (str.contains(".")) {
                int iIndexOf = str.indexOf(".");
                j3 = Long.parseLong(str.substring(iIndexOf + 1));
                if (j3 > 1000) {
                    return -1.0f;
                }
                str = str.substring(0, iIndexOf);
            } else {
                j3 = 0;
            }
            String[] strArrSplit = str.split(StringUtils.PROCESS_POSTFIX_DELIMITER, 3);
            long j4 = Integer.parseInt(strArrSplit[0]);
            long j5 = Integer.parseInt(strArrSplit[1]);
            long j6 = Integer.parseInt(strArrSplit[2]);
            if (j4 >= 24 || j5 >= 60 || j6 >= 60) {
                return -1.0f;
            }
            Long.signum(j6);
            return (((j3 + (j6 * 1000)) + (j5 * ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS)) + (j4 * 3600000)) / 1000.0f;
        } catch (Throwable unused) {
            return -1.0f;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m117452b() {
        for (int i3 = 0; i3 < this.f128655g.size(); i3++) {
            C17757d5 c17757d5 = (C17757d5) this.f128655g.get(i3);
            C17762da statHolder = c17757d5.getStatHolder();
            statHolder.m116686a(this.f128650b.m117852m(), c17757d5.getDuration());
            String strM117855p = this.f128650b.m117855p();
            if (TextUtils.isEmpty(strM117855p)) {
                strM117855p = this.f128657i;
            }
            c17757d5.setCtaText(strM117855p);
            for (C17724b8 c17724b8 : this.f128653e) {
                m117434a(c17724b8.m116514d(), c17724b8.m116623b(), c17757d5);
            }
            statHolder.m116688a((List) this.f128652d);
            Iterator it = this.f128654f.iterator();
            while (it.hasNext()) {
                c17757d5.addCompanion((C17770e1) it.next());
            }
            if (i3 == 0) {
                statHolder.m116688a((List) this.f128651c);
            }
            c17757d5.setOmData(this.f128659k);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m117453b(String str, String str2, AbstractC17715b abstractC17715b) {
        if (abstractC17715b == null) {
            this.f128652d.add(C17743ca.m116620a(str, str2));
        } else {
            abstractC17715b.getStatHolder().m116685a(C17743ca.m116620a(str, str2));
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m117454b(XmlPullParser xmlPullParser) {
        while (m117430j(xmlPullParser) == 2) {
            if (m117428f(xmlPullParser) == 2) {
                if ("Verification".equals(xmlPullParser.getName())) {
                    m117469n(xmlPullParser);
                } else {
                    m117432l(xmlPullParser);
                }
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m117455b(XmlPullParser xmlPullParser, String str, String str2) {
        while (m117430j(xmlPullParser) == 2) {
            m117449a(xmlPullParser, str, str2);
        }
    }

    /* JADX INFO: renamed from: b */
    public final boolean m117456b(XmlPullParser xmlPullParser, C17757d5 c17757d5) {
        float fM117451b;
        try {
            fM117451b = m117451b(m117431k(xmlPullParser));
        } catch (Throwable unused) {
            fM117451b = 0.0f;
        }
        if (fM117451b <= 0.0f) {
            return false;
        }
        c17757d5.setDuration(fM117451b);
        return true;
    }

    /* JADX INFO: renamed from: c */
    public ArrayList m117457c() {
        return this.f128655g;
    }

    /* JADX INFO: renamed from: c */
    public void m117458c(String str) {
        XmlPullParser xmlPullParserNewPullParser = Xml.newPullParser();
        try {
            xmlPullParserNewPullParser.setFeature("http://xmlpull.org/v1/doc/features.html#process-namespaces", false);
            xmlPullParserNewPullParser.setInput(new StringReader(str));
            m117433a();
            for (int iM117428f = m117428f(xmlPullParserNewPullParser); iM117428f != 1 && iM117428f != Integer.MIN_VALUE; iM117428f = m117429i(xmlPullParserNewPullParser)) {
                if (iM117428f == 2 && "VAST".equalsIgnoreCase(xmlPullParserNewPullParser.getName())) {
                    m117468m(xmlPullParserNewPullParser);
                }
            }
        } catch (Throwable th) {
            AbstractC17864ja.m117087a("VastParser: Unable to parse VAST - " + th.getMessage());
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m117459c(XmlPullParser xmlPullParser) {
        while (m117430j(xmlPullParser) == 2) {
            if (m117428f(xmlPullParser) == 2) {
                if ("Creative".equals(xmlPullParser.getName())) {
                    m117447a(xmlPullParser, m117427a("id", xmlPullParser));
                } else {
                    m117432l(xmlPullParser);
                }
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m117460c(XmlPullParser xmlPullParser, C17757d5 c17757d5) {
        if ("instreamads".equals(this.f128649a.getFormat()) || "fullscreen".equals(this.f128649a.getFormat()) || "rewarded".equals(this.f128649a.getFormat())) {
            m117465e(xmlPullParser, c17757d5);
        } else if ("instreamaudioads".equals(this.f128649a.getFormat())) {
            m117444a(xmlPullParser, c17757d5);
        }
    }

    /* JADX INFO: renamed from: d */
    public C18018s m117461d() {
        return this.f128658j;
    }

    /* JADX INFO: renamed from: d */
    public final void m117462d(XmlPullParser xmlPullParser) {
        String strM117427a = m117427a("type", xmlPullParser);
        if (strM117427a == null || Arrays.binarySearch(f128648m, strM117427a) < 0) {
            m117432l(xmlPullParser);
            return;
        }
        if (!"linkTxt".equals(strM117427a)) {
            while (m117430j(xmlPullParser) == 2) {
                if (m117428f(xmlPullParser) == 2) {
                    if ("AdVerifications".equals(xmlPullParser.getName())) {
                        m117454b(xmlPullParser);
                    } else {
                        m117432l(xmlPullParser);
                    }
                }
            }
            return;
        }
        String strM117431k = m117431k(xmlPullParser);
        this.f128657i = C17898la.m117273a(strM117431k);
        AbstractC17864ja.m117087a("VastParser: VAST linkTxt raw text: " + strM117431k);
        m117432l(xmlPullParser);
    }

    /* JADX INFO: renamed from: d */
    public final void m117463d(XmlPullParser xmlPullParser, C17757d5 c17757d5) {
        while (m117430j(xmlPullParser) == 2) {
            if (m117428f(xmlPullParser) == 2) {
                String name = xmlPullParser.getName();
                if ("ClickThrough".equals(name)) {
                    if (c17757d5 != null) {
                        String strM117431k = m117431k(xmlPullParser);
                        if (!TextUtils.isEmpty(strM117431k)) {
                            c17757d5.setTrackingLink(m117426a(strM117431k));
                        }
                    }
                } else if ("ClickTracking".equals(name)) {
                    String strM117431k2 = m117431k(xmlPullParser);
                    if (!TextUtils.isEmpty(strM117431k2)) {
                        this.f128652d.add(C17743ca.m116620a("click", strM117431k2));
                    }
                } else {
                    m117432l(xmlPullParser);
                }
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m117464e(XmlPullParser xmlPullParser) {
        while (m117430j(xmlPullParser) == 2) {
            if (m117428f(xmlPullParser) == 2) {
                if ("Extension".equals(xmlPullParser.getName())) {
                    m117462d(xmlPullParser);
                } else {
                    m117432l(xmlPullParser);
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0087 A[EDGE_INSN: B:37:0x0087->B:38:0x0088 BREAK  A[LOOP:1: B:15:0x0050->B:36:0x0084]] */
    /* JADX WARN: Code duplicated, block: B:53:0x00b8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:54:0x008a A[SYNTHETIC] */
    /* JADX INFO: renamed from: e */
    public final void m117465e(XmlPullParser xmlPullParser, C17757d5 c17757d5) {
        VideoData videoDataNewVideoData;
        int i3;
        int i4;
        ArrayList arrayList = new ArrayList();
        while (m117430j(xmlPullParser) == 2) {
            if (m117428f(xmlPullParser) == 2) {
                if ("MediaFile".equals(xmlPullParser.getName())) {
                    String strM117427a = m117427a("type", xmlPullParser);
                    String strM117427a2 = m117427a("bitrate", xmlPullParser);
                    String strM117427a3 = m117427a("width", xmlPullParser);
                    String strM117427a4 = m117427a("height", xmlPullParser);
                    String strM117426a = m117426a(m117431k(xmlPullParser));
                    if (!TextUtils.isEmpty(strM117427a) && !TextUtils.isEmpty(strM117426a)) {
                        String[] strArr = f128647l;
                        int length = strArr.length;
                        int i5 = 0;
                        int i6 = 0;
                        while (true) {
                            if (i6 < length) {
                                if (strArr[i6].equals(strM117427a)) {
                                    if (strM117427a3 != null) {
                                        try {
                                            i3 = Integer.parseInt(strM117427a3);
                                        } catch (Throwable unused) {
                                            i3 = 0;
                                            i4 = 0;
                                            if (i3 > 0) {
                                                videoDataNewVideoData = null;
                                                break;
                                            } else {
                                                videoDataNewVideoData = null;
                                                break;
                                            }
                                            if (videoDataNewVideoData == null) {
                                                AbstractC17864ja.m117087a("VastParser: Skipping unsupported VAST file (mimeType=" + strM117427a + ",width=" + strM117427a3 + ",height=" + strM117427a4 + ",url=" + strM117426a);
                                            } else {
                                                arrayList.add(videoDataNewVideoData);
                                            }
                                        }
                                    } else {
                                        i3 = 0;
                                    }
                                    if (strM117427a4 != null) {
                                        try {
                                            i4 = Integer.parseInt(strM117427a4);
                                        } catch (Throwable unused2) {
                                            i4 = 0;
                                        }
                                    } else {
                                        i4 = 0;
                                    }
                                    if (strM117427a2 != null) {
                                        try {
                                            i5 = Integer.parseInt(strM117427a2);
                                        } catch (Throwable unused3) {
                                        }
                                    }
                                    if (i3 > 0 && i4 > 0) {
                                        videoDataNewVideoData = VideoData.newVideoData(strM117426a, i3, i4);
                                        videoDataNewVideoData.setBitrate(i5);
                                        break;
                                    }
                                    break;
                                }
                                i6++;
                            }
                            videoDataNewVideoData = null;
                            break;
                        }
                    } else {
                        videoDataNewVideoData = null;
                        break;
                    }
                    if (videoDataNewVideoData == null) {
                        AbstractC17864ja.m117087a("VastParser: Skipping unsupported VAST file (mimeType=" + strM117427a + ",width=" + strM117427a3 + ",height=" + strM117427a4 + ",url=" + strM117426a);
                    } else {
                        arrayList.add(videoDataNewVideoData);
                    }
                } else {
                    m117432l(xmlPullParser);
                }
            }
        }
        c17757d5.setMediaData(VideoData.chooseBest(arrayList, this.f128649a.getVideoQuality()));
    }

    /* JADX INFO: renamed from: g */
    public final void m117466g(XmlPullParser xmlPullParser) {
        String strM117431k = m117431k(xmlPullParser);
        if (TextUtils.isEmpty(strM117431k)) {
            return;
        }
        this.f128651c.add(C17743ca.m116620a("playbackStarted", strM117431k));
        AbstractC17864ja.m117087a("VastParser: Impression tracker url for wrapper - " + strM117431k);
    }

    /* JADX INFO: renamed from: h */
    public final void m117467h(XmlPullParser xmlPullParser) {
        while (m117430j(xmlPullParser) == 2) {
            if (m117428f(xmlPullParser) == 2) {
                String name = xmlPullParser.getName();
                if ("Impression".equals(name)) {
                    m117466g(xmlPullParser);
                } else if ("Creatives".equals(name)) {
                    m117459c(xmlPullParser);
                } else if ("Extensions".equals(name)) {
                    m117464e(xmlPullParser);
                } else if ("AdVerifications".equals(name)) {
                    m117454b(xmlPullParser);
                } else {
                    m117432l(xmlPullParser);
                }
            }
        }
        m117452b();
    }

    /* JADX INFO: renamed from: m */
    public final void m117468m(XmlPullParser xmlPullParser) {
        while (m117430j(xmlPullParser) == 2) {
            if (m117428f(xmlPullParser) == 2 && "Ad".equals(xmlPullParser.getName())) {
                m117441a(xmlPullParser);
            }
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m117469n(XmlPullParser xmlPullParser) {
        String strM117427a = m117427a("vendor", xmlPullParser);
        String strM117431k = null;
        String strM117431k2 = null;
        while (m117430j(xmlPullParser) == 2) {
            if (m117428f(xmlPullParser) == 2) {
                String name = xmlPullParser.getName();
                if ("JavaScriptResource".equals(name)) {
                    strM117431k = m117431k(xmlPullParser);
                } else if ("VerificationParameters".equals(name)) {
                    strM117431k2 = m117431k(xmlPullParser);
                } else {
                    m117432l(xmlPullParser);
                }
            }
        }
        if (strM117431k == null) {
            return;
        }
        if (this.f128659k == null) {
            this.f128659k = C17976p7.m117604a(null, null);
        }
        this.f128659k.f128815c.add((TextUtils.isEmpty(strM117427a) || TextUtils.isEmpty(strM117431k2)) ? C17962oa.m117561a(strM117431k) : C17962oa.m117562a(strM117431k, strM117427a, strM117431k2));
    }
}
