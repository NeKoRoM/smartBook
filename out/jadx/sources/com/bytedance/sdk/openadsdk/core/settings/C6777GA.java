package com.bytedance.sdk.openadsdk.core.settings;

import android.text.TextUtils;
import com.applovin.sdk.AppLovinMediationProvider;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.utils.VOe;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.source.chunk.ChunkedTrackBlacklistUtil;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.settings.GA */
/* JADX INFO: loaded from: classes11.dex */
public class C6777GA extends AbstractC6776EH {
    static final ArrayList<String> AlY = new ArrayList<>(Arrays.asList("ja", "en", "ko", "zh", "th", "vi", "id", "ru", "ar", "fr", DownloadCommon.DOWNLOAD_REPORT_DOWNLOAD_ERROR, "it", "es", "hi", "pt", "zh-Hant", "ms", "pl", "tr"));

    /* JADX INFO: renamed from: tN */
    public boolean f66962tN;

    /* JADX INFO: renamed from: wN */
    private Set<String> f66963wN;

    public C6777GA(AbstractC6776EH.YFl yFl) {
        super("tt_sdk_settings.prop", yFl);
        this.f66963wN = Collections.synchronizedSet(new HashSet());
    }

    public static Set<String> YFl(Set<String> set) {
        try {
            if (set == null) {
                return new HashSet();
            }
            HashSet hashSet = new HashSet();
            for (String str : set) {
                if (!TextUtils.isEmpty(str)) {
                    hashSet.add(str);
                }
            }
            return hashSet;
        } catch (Throwable unused) {
            return new HashSet();
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x025d  */
    /* JADX WARN: Code duplicated, block: B:103:0x0263  */
    /* JADX WARN: Code duplicated, block: B:110:0x027e  */
    /* JADX WARN: Code duplicated, block: B:113:0x028d  */
    /* JADX WARN: Code duplicated, block: B:114:0x0296  */
    /* JADX WARN: Code duplicated, block: B:117:0x029d  */
    /* JADX WARN: Code duplicated, block: B:120:0x02aa  */
    /* JADX WARN: Code duplicated, block: B:123:0x02b7  */
    /* JADX WARN: Code duplicated, block: B:124:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:127:0x02c7  */
    /* JADX WARN: Code duplicated, block: B:12:0x0071  */
    /* JADX WARN: Code duplicated, block: B:137:0x02ec A[Catch: all -> 0x02f8, LOOP:0: B:135:0x02e6->B:137:0x02ec, LOOP_END, TryCatch #0 {all -> 0x02f8, blocks: (B:130:0x02d4, B:132:0x02df, B:135:0x02e6, B:137:0x02ec, B:140:0x02fa), top: B:347:0x02d4 }] */
    /* JADX WARN: Code duplicated, block: B:13:0x0079  */
    /* JADX WARN: Code duplicated, block: B:145:0x0320  */
    /* JADX WARN: Code duplicated, block: B:148:0x0339  */
    /* JADX WARN: Code duplicated, block: B:150:0x0341  */
    /* JADX WARN: Code duplicated, block: B:151:0x0350  */
    /* JADX WARN: Code duplicated, block: B:154:0x035b  */
    /* JADX WARN: Code duplicated, block: B:157:0x036e  */
    /* JADX WARN: Code duplicated, block: B:160:0x0381  */
    /* JADX WARN: Code duplicated, block: B:163:0x0394  */
    /* JADX WARN: Code duplicated, block: B:166:0x03a7  */
    /* JADX WARN: Code duplicated, block: B:168:0x03b3  */
    /* JADX WARN: Code duplicated, block: B:16:0x008f  */
    /* JADX WARN: Code duplicated, block: B:170:0x03bb  */
    /* JADX WARN: Code duplicated, block: B:173:0x03c7  */
    /* JADX WARN: Code duplicated, block: B:176:0x03d6  */
    /* JADX WARN: Code duplicated, block: B:184:0x03f0  */
    /* JADX WARN: Code duplicated, block: B:192:0x040a  */
    /* JADX WARN: Code duplicated, block: B:196:0x0414  */
    /* JADX WARN: Code duplicated, block: B:200:0x0420  */
    /* JADX WARN: Code duplicated, block: B:203:0x0430  */
    /* JADX WARN: Code duplicated, block: B:205:0x0438  */
    /* JADX WARN: Code duplicated, block: B:208:0x0448  */
    /* JADX WARN: Code duplicated, block: B:20:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:211:0x045a  */
    /* JADX WARN: Code duplicated, block: B:214:0x046a  */
    /* JADX WARN: Code duplicated, block: B:217:0x047a  */
    /* JADX WARN: Code duplicated, block: B:220:0x048c  */
    /* JADX WARN: Code duplicated, block: B:223:0x049c  */
    /* JADX WARN: Code duplicated, block: B:226:0x04ac  */
    /* JADX WARN: Code duplicated, block: B:229:0x04c1  */
    /* JADX WARN: Code duplicated, block: B:232:0x04d6  */
    /* JADX WARN: Code duplicated, block: B:235:0x04ea  */
    /* JADX WARN: Code duplicated, block: B:238:0x04fd  */
    /* JADX WARN: Code duplicated, block: B:241:0x0511  */
    /* JADX WARN: Code duplicated, block: B:244:0x0526  */
    /* JADX WARN: Code duplicated, block: B:247:0x0536  */
    /* JADX WARN: Code duplicated, block: B:24:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:250:0x0547  */
    /* JADX WARN: Code duplicated, block: B:255:0x055f A[Catch: all -> 0x0579, TryCatch #1 {all -> 0x0579, blocks: (B:253:0x0559, B:255:0x055f, B:257:0x0567, B:259:0x0573, B:262:0x057c, B:264:0x0584, B:266:0x0590, B:267:0x0595, B:269:0x059d, B:270:0x05a8, B:272:0x05b0, B:273:0x05bb, B:275:0x05c3, B:276:0x05ce, B:278:0x05d6, B:279:0x05e2, B:281:0x05ea, B:282:0x05f6, B:284:0x05fe, B:287:0x060a, B:288:0x060f, B:290:0x0617, B:291:0x0623, B:293:0x062b, B:295:0x0637, B:296:0x063c, B:298:0x0644, B:299:0x0650, B:301:0x0658, B:302:0x0662, B:304:0x066a, B:305:0x0675, B:307:0x067d, B:308:0x0688, B:310:0x0690, B:311:0x069b, B:313:0x06a3, B:314:0x06ae, B:316:0x06b6, B:317:0x06c1, B:319:0x06c9, B:320:0x06d5, B:322:0x06dd, B:323:0x06e9, B:325:0x06f1, B:326:0x06fc, B:328:0x0704, B:329:0x0710, B:331:0x0718, B:332:0x0724, B:334:0x072c), top: B:349:0x0559 }] */
    /* JADX WARN: Code duplicated, block: B:257:0x0567 A[Catch: all -> 0x0579, TryCatch #1 {all -> 0x0579, blocks: (B:253:0x0559, B:255:0x055f, B:257:0x0567, B:259:0x0573, B:262:0x057c, B:264:0x0584, B:266:0x0590, B:267:0x0595, B:269:0x059d, B:270:0x05a8, B:272:0x05b0, B:273:0x05bb, B:275:0x05c3, B:276:0x05ce, B:278:0x05d6, B:279:0x05e2, B:281:0x05ea, B:282:0x05f6, B:284:0x05fe, B:287:0x060a, B:288:0x060f, B:290:0x0617, B:291:0x0623, B:293:0x062b, B:295:0x0637, B:296:0x063c, B:298:0x0644, B:299:0x0650, B:301:0x0658, B:302:0x0662, B:304:0x066a, B:305:0x0675, B:307:0x067d, B:308:0x0688, B:310:0x0690, B:311:0x069b, B:313:0x06a3, B:314:0x06ae, B:316:0x06b6, B:317:0x06c1, B:319:0x06c9, B:320:0x06d5, B:322:0x06dd, B:323:0x06e9, B:325:0x06f1, B:326:0x06fc, B:328:0x0704, B:329:0x0710, B:331:0x0718, B:332:0x0724, B:334:0x072c), top: B:349:0x0559 }] */
    /* JADX WARN: Code duplicated, block: B:259:0x0573 A[Catch: all -> 0x0579, TryCatch #1 {all -> 0x0579, blocks: (B:253:0x0559, B:255:0x055f, B:257:0x0567, B:259:0x0573, B:262:0x057c, B:264:0x0584, B:266:0x0590, B:267:0x0595, B:269:0x059d, B:270:0x05a8, B:272:0x05b0, B:273:0x05bb, B:275:0x05c3, B:276:0x05ce, B:278:0x05d6, B:279:0x05e2, B:281:0x05ea, B:282:0x05f6, B:284:0x05fe, B:287:0x060a, B:288:0x060f, B:290:0x0617, B:291:0x0623, B:293:0x062b, B:295:0x0637, B:296:0x063c, B:298:0x0644, B:299:0x0650, B:301:0x0658, B:302:0x0662, B:304:0x066a, B:305:0x0675, B:307:0x067d, B:308:0x0688, B:310:0x0690, B:311:0x069b, B:313:0x06a3, B:314:0x06ae, B:316:0x06b6, B:317:0x06c1, B:319:0x06c9, B:320:0x06d5, B:322:0x06dd, B:323:0x06e9, B:325:0x06f1, B:326:0x06fc, B:328:0x0704, B:329:0x0710, B:331:0x0718, B:332:0x0724, B:334:0x072c), top: B:349:0x0559 }] */
    /* JADX WARN: Code duplicated, block: B:264:0x0584 A[Catch: all -> 0x0579, TryCatch #1 {all -> 0x0579, blocks: (B:253:0x0559, B:255:0x055f, B:257:0x0567, B:259:0x0573, B:262:0x057c, B:264:0x0584, B:266:0x0590, B:267:0x0595, B:269:0x059d, B:270:0x05a8, B:272:0x05b0, B:273:0x05bb, B:275:0x05c3, B:276:0x05ce, B:278:0x05d6, B:279:0x05e2, B:281:0x05ea, B:282:0x05f6, B:284:0x05fe, B:287:0x060a, B:288:0x060f, B:290:0x0617, B:291:0x0623, B:293:0x062b, B:295:0x0637, B:296:0x063c, B:298:0x0644, B:299:0x0650, B:301:0x0658, B:302:0x0662, B:304:0x066a, B:305:0x0675, B:307:0x067d, B:308:0x0688, B:310:0x0690, B:311:0x069b, B:313:0x06a3, B:314:0x06ae, B:316:0x06b6, B:317:0x06c1, B:319:0x06c9, B:320:0x06d5, B:322:0x06dd, B:323:0x06e9, B:325:0x06f1, B:326:0x06fc, B:328:0x0704, B:329:0x0710, B:331:0x0718, B:332:0x0724, B:334:0x072c), top: B:349:0x0559 }] */
    /* JADX WARN: Code duplicated, block: B:266:0x0590 A[Catch: all -> 0x0579, TryCatch #1 {all -> 0x0579, blocks: (B:253:0x0559, B:255:0x055f, B:257:0x0567, B:259:0x0573, B:262:0x057c, B:264:0x0584, B:266:0x0590, B:267:0x0595, B:269:0x059d, B:270:0x05a8, B:272:0x05b0, B:273:0x05bb, B:275:0x05c3, B:276:0x05ce, B:278:0x05d6, B:279:0x05e2, B:281:0x05ea, B:282:0x05f6, B:284:0x05fe, B:287:0x060a, B:288:0x060f, B:290:0x0617, B:291:0x0623, B:293:0x062b, B:295:0x0637, B:296:0x063c, B:298:0x0644, B:299:0x0650, B:301:0x0658, B:302:0x0662, B:304:0x066a, B:305:0x0675, B:307:0x067d, B:308:0x0688, B:310:0x0690, B:311:0x069b, B:313:0x06a3, B:314:0x06ae, B:316:0x06b6, B:317:0x06c1, B:319:0x06c9, B:320:0x06d5, B:322:0x06dd, B:323:0x06e9, B:325:0x06f1, B:326:0x06fc, B:328:0x0704, B:329:0x0710, B:331:0x0718, B:332:0x0724, B:334:0x072c), top: B:349:0x0559 }] */
    /* JADX WARN: Code duplicated, block: B:269:0x059d A[Catch: all -> 0x0579, TryCatch #1 {all -> 0x0579, blocks: (B:253:0x0559, B:255:0x055f, B:257:0x0567, B:259:0x0573, B:262:0x057c, B:264:0x0584, B:266:0x0590, B:267:0x0595, B:269:0x059d, B:270:0x05a8, B:272:0x05b0, B:273:0x05bb, B:275:0x05c3, B:276:0x05ce, B:278:0x05d6, B:279:0x05e2, B:281:0x05ea, B:282:0x05f6, B:284:0x05fe, B:287:0x060a, B:288:0x060f, B:290:0x0617, B:291:0x0623, B:293:0x062b, B:295:0x0637, B:296:0x063c, B:298:0x0644, B:299:0x0650, B:301:0x0658, B:302:0x0662, B:304:0x066a, B:305:0x0675, B:307:0x067d, B:308:0x0688, B:310:0x0690, B:311:0x069b, B:313:0x06a3, B:314:0x06ae, B:316:0x06b6, B:317:0x06c1, B:319:0x06c9, B:320:0x06d5, B:322:0x06dd, B:323:0x06e9, B:325:0x06f1, B:326:0x06fc, B:328:0x0704, B:329:0x0710, B:331:0x0718, B:332:0x0724, B:334:0x072c), top: B:349:0x0559 }] */
    /* JADX WARN: Code duplicated, block: B:272:0x05b0 A[Catch: all -> 0x0579, TryCatch #1 {all -> 0x0579, blocks: (B:253:0x0559, B:255:0x055f, B:257:0x0567, B:259:0x0573, B:262:0x057c, B:264:0x0584, B:266:0x0590, B:267:0x0595, B:269:0x059d, B:270:0x05a8, B:272:0x05b0, B:273:0x05bb, B:275:0x05c3, B:276:0x05ce, B:278:0x05d6, B:279:0x05e2, B:281:0x05ea, B:282:0x05f6, B:284:0x05fe, B:287:0x060a, B:288:0x060f, B:290:0x0617, B:291:0x0623, B:293:0x062b, B:295:0x0637, B:296:0x063c, B:298:0x0644, B:299:0x0650, B:301:0x0658, B:302:0x0662, B:304:0x066a, B:305:0x0675, B:307:0x067d, B:308:0x0688, B:310:0x0690, B:311:0x069b, B:313:0x06a3, B:314:0x06ae, B:316:0x06b6, B:317:0x06c1, B:319:0x06c9, B:320:0x06d5, B:322:0x06dd, B:323:0x06e9, B:325:0x06f1, B:326:0x06fc, B:328:0x0704, B:329:0x0710, B:331:0x0718, B:332:0x0724, B:334:0x072c), top: B:349:0x0559 }] */
    /* JADX WARN: Code duplicated, block: B:275:0x05c3 A[Catch: all -> 0x0579, TryCatch #1 {all -> 0x0579, blocks: (B:253:0x0559, B:255:0x055f, B:257:0x0567, B:259:0x0573, B:262:0x057c, B:264:0x0584, B:266:0x0590, B:267:0x0595, B:269:0x059d, B:270:0x05a8, B:272:0x05b0, B:273:0x05bb, B:275:0x05c3, B:276:0x05ce, B:278:0x05d6, B:279:0x05e2, B:281:0x05ea, B:282:0x05f6, B:284:0x05fe, B:287:0x060a, B:288:0x060f, B:290:0x0617, B:291:0x0623, B:293:0x062b, B:295:0x0637, B:296:0x063c, B:298:0x0644, B:299:0x0650, B:301:0x0658, B:302:0x0662, B:304:0x066a, B:305:0x0675, B:307:0x067d, B:308:0x0688, B:310:0x0690, B:311:0x069b, B:313:0x06a3, B:314:0x06ae, B:316:0x06b6, B:317:0x06c1, B:319:0x06c9, B:320:0x06d5, B:322:0x06dd, B:323:0x06e9, B:325:0x06f1, B:326:0x06fc, B:328:0x0704, B:329:0x0710, B:331:0x0718, B:332:0x0724, B:334:0x072c), top: B:349:0x0559 }] */
    /* JADX WARN: Code duplicated, block: B:278:0x05d6 A[Catch: all -> 0x0579, TryCatch #1 {all -> 0x0579, blocks: (B:253:0x0559, B:255:0x055f, B:257:0x0567, B:259:0x0573, B:262:0x057c, B:264:0x0584, B:266:0x0590, B:267:0x0595, B:269:0x059d, B:270:0x05a8, B:272:0x05b0, B:273:0x05bb, B:275:0x05c3, B:276:0x05ce, B:278:0x05d6, B:279:0x05e2, B:281:0x05ea, B:282:0x05f6, B:284:0x05fe, B:287:0x060a, B:288:0x060f, B:290:0x0617, B:291:0x0623, B:293:0x062b, B:295:0x0637, B:296:0x063c, B:298:0x0644, B:299:0x0650, B:301:0x0658, B:302:0x0662, B:304:0x066a, B:305:0x0675, B:307:0x067d, B:308:0x0688, B:310:0x0690, B:311:0x069b, B:313:0x06a3, B:314:0x06ae, B:316:0x06b6, B:317:0x06c1, B:319:0x06c9, B:320:0x06d5, B:322:0x06dd, B:323:0x06e9, B:325:0x06f1, B:326:0x06fc, B:328:0x0704, B:329:0x0710, B:331:0x0718, B:332:0x0724, B:334:0x072c), top: B:349:0x0559 }] */
    /* JADX WARN: Code duplicated, block: B:27:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:281:0x05ea A[Catch: all -> 0x0579, TryCatch #1 {all -> 0x0579, blocks: (B:253:0x0559, B:255:0x055f, B:257:0x0567, B:259:0x0573, B:262:0x057c, B:264:0x0584, B:266:0x0590, B:267:0x0595, B:269:0x059d, B:270:0x05a8, B:272:0x05b0, B:273:0x05bb, B:275:0x05c3, B:276:0x05ce, B:278:0x05d6, B:279:0x05e2, B:281:0x05ea, B:282:0x05f6, B:284:0x05fe, B:287:0x060a, B:288:0x060f, B:290:0x0617, B:291:0x0623, B:293:0x062b, B:295:0x0637, B:296:0x063c, B:298:0x0644, B:299:0x0650, B:301:0x0658, B:302:0x0662, B:304:0x066a, B:305:0x0675, B:307:0x067d, B:308:0x0688, B:310:0x0690, B:311:0x069b, B:313:0x06a3, B:314:0x06ae, B:316:0x06b6, B:317:0x06c1, B:319:0x06c9, B:320:0x06d5, B:322:0x06dd, B:323:0x06e9, B:325:0x06f1, B:326:0x06fc, B:328:0x0704, B:329:0x0710, B:331:0x0718, B:332:0x0724, B:334:0x072c), top: B:349:0x0559 }] */
    /* JADX WARN: Code duplicated, block: B:290:0x0617 A[Catch: all -> 0x0579, TryCatch #1 {all -> 0x0579, blocks: (B:253:0x0559, B:255:0x055f, B:257:0x0567, B:259:0x0573, B:262:0x057c, B:264:0x0584, B:266:0x0590, B:267:0x0595, B:269:0x059d, B:270:0x05a8, B:272:0x05b0, B:273:0x05bb, B:275:0x05c3, B:276:0x05ce, B:278:0x05d6, B:279:0x05e2, B:281:0x05ea, B:282:0x05f6, B:284:0x05fe, B:287:0x060a, B:288:0x060f, B:290:0x0617, B:291:0x0623, B:293:0x062b, B:295:0x0637, B:296:0x063c, B:298:0x0644, B:299:0x0650, B:301:0x0658, B:302:0x0662, B:304:0x066a, B:305:0x0675, B:307:0x067d, B:308:0x0688, B:310:0x0690, B:311:0x069b, B:313:0x06a3, B:314:0x06ae, B:316:0x06b6, B:317:0x06c1, B:319:0x06c9, B:320:0x06d5, B:322:0x06dd, B:323:0x06e9, B:325:0x06f1, B:326:0x06fc, B:328:0x0704, B:329:0x0710, B:331:0x0718, B:332:0x0724, B:334:0x072c), top: B:349:0x0559 }] */
    /* JADX WARN: Code duplicated, block: B:293:0x062b A[Catch: all -> 0x0579, TryCatch #1 {all -> 0x0579, blocks: (B:253:0x0559, B:255:0x055f, B:257:0x0567, B:259:0x0573, B:262:0x057c, B:264:0x0584, B:266:0x0590, B:267:0x0595, B:269:0x059d, B:270:0x05a8, B:272:0x05b0, B:273:0x05bb, B:275:0x05c3, B:276:0x05ce, B:278:0x05d6, B:279:0x05e2, B:281:0x05ea, B:282:0x05f6, B:284:0x05fe, B:287:0x060a, B:288:0x060f, B:290:0x0617, B:291:0x0623, B:293:0x062b, B:295:0x0637, B:296:0x063c, B:298:0x0644, B:299:0x0650, B:301:0x0658, B:302:0x0662, B:304:0x066a, B:305:0x0675, B:307:0x067d, B:308:0x0688, B:310:0x0690, B:311:0x069b, B:313:0x06a3, B:314:0x06ae, B:316:0x06b6, B:317:0x06c1, B:319:0x06c9, B:320:0x06d5, B:322:0x06dd, B:323:0x06e9, B:325:0x06f1, B:326:0x06fc, B:328:0x0704, B:329:0x0710, B:331:0x0718, B:332:0x0724, B:334:0x072c), top: B:349:0x0559 }] */
    /* JADX WARN: Code duplicated, block: B:295:0x0637 A[Catch: all -> 0x0579, TryCatch #1 {all -> 0x0579, blocks: (B:253:0x0559, B:255:0x055f, B:257:0x0567, B:259:0x0573, B:262:0x057c, B:264:0x0584, B:266:0x0590, B:267:0x0595, B:269:0x059d, B:270:0x05a8, B:272:0x05b0, B:273:0x05bb, B:275:0x05c3, B:276:0x05ce, B:278:0x05d6, B:279:0x05e2, B:281:0x05ea, B:282:0x05f6, B:284:0x05fe, B:287:0x060a, B:288:0x060f, B:290:0x0617, B:291:0x0623, B:293:0x062b, B:295:0x0637, B:296:0x063c, B:298:0x0644, B:299:0x0650, B:301:0x0658, B:302:0x0662, B:304:0x066a, B:305:0x0675, B:307:0x067d, B:308:0x0688, B:310:0x0690, B:311:0x069b, B:313:0x06a3, B:314:0x06ae, B:316:0x06b6, B:317:0x06c1, B:319:0x06c9, B:320:0x06d5, B:322:0x06dd, B:323:0x06e9, B:325:0x06f1, B:326:0x06fc, B:328:0x0704, B:329:0x0710, B:331:0x0718, B:332:0x0724, B:334:0x072c), top: B:349:0x0559 }] */
    /* JADX WARN: Code duplicated, block: B:298:0x0644 A[Catch: all -> 0x0579, TryCatch #1 {all -> 0x0579, blocks: (B:253:0x0559, B:255:0x055f, B:257:0x0567, B:259:0x0573, B:262:0x057c, B:264:0x0584, B:266:0x0590, B:267:0x0595, B:269:0x059d, B:270:0x05a8, B:272:0x05b0, B:273:0x05bb, B:275:0x05c3, B:276:0x05ce, B:278:0x05d6, B:279:0x05e2, B:281:0x05ea, B:282:0x05f6, B:284:0x05fe, B:287:0x060a, B:288:0x060f, B:290:0x0617, B:291:0x0623, B:293:0x062b, B:295:0x0637, B:296:0x063c, B:298:0x0644, B:299:0x0650, B:301:0x0658, B:302:0x0662, B:304:0x066a, B:305:0x0675, B:307:0x067d, B:308:0x0688, B:310:0x0690, B:311:0x069b, B:313:0x06a3, B:314:0x06ae, B:316:0x06b6, B:317:0x06c1, B:319:0x06c9, B:320:0x06d5, B:322:0x06dd, B:323:0x06e9, B:325:0x06f1, B:326:0x06fc, B:328:0x0704, B:329:0x0710, B:331:0x0718, B:332:0x0724, B:334:0x072c), top: B:349:0x0559 }] */
    /* JADX WARN: Code duplicated, block: B:301:0x0658 A[Catch: all -> 0x0579, TryCatch #1 {all -> 0x0579, blocks: (B:253:0x0559, B:255:0x055f, B:257:0x0567, B:259:0x0573, B:262:0x057c, B:264:0x0584, B:266:0x0590, B:267:0x0595, B:269:0x059d, B:270:0x05a8, B:272:0x05b0, B:273:0x05bb, B:275:0x05c3, B:276:0x05ce, B:278:0x05d6, B:279:0x05e2, B:281:0x05ea, B:282:0x05f6, B:284:0x05fe, B:287:0x060a, B:288:0x060f, B:290:0x0617, B:291:0x0623, B:293:0x062b, B:295:0x0637, B:296:0x063c, B:298:0x0644, B:299:0x0650, B:301:0x0658, B:302:0x0662, B:304:0x066a, B:305:0x0675, B:307:0x067d, B:308:0x0688, B:310:0x0690, B:311:0x069b, B:313:0x06a3, B:314:0x06ae, B:316:0x06b6, B:317:0x06c1, B:319:0x06c9, B:320:0x06d5, B:322:0x06dd, B:323:0x06e9, B:325:0x06f1, B:326:0x06fc, B:328:0x0704, B:329:0x0710, B:331:0x0718, B:332:0x0724, B:334:0x072c), top: B:349:0x0559 }] */
    /* JADX WARN: Code duplicated, block: B:304:0x066a A[Catch: all -> 0x0579, TryCatch #1 {all -> 0x0579, blocks: (B:253:0x0559, B:255:0x055f, B:257:0x0567, B:259:0x0573, B:262:0x057c, B:264:0x0584, B:266:0x0590, B:267:0x0595, B:269:0x059d, B:270:0x05a8, B:272:0x05b0, B:273:0x05bb, B:275:0x05c3, B:276:0x05ce, B:278:0x05d6, B:279:0x05e2, B:281:0x05ea, B:282:0x05f6, B:284:0x05fe, B:287:0x060a, B:288:0x060f, B:290:0x0617, B:291:0x0623, B:293:0x062b, B:295:0x0637, B:296:0x063c, B:298:0x0644, B:299:0x0650, B:301:0x0658, B:302:0x0662, B:304:0x066a, B:305:0x0675, B:307:0x067d, B:308:0x0688, B:310:0x0690, B:311:0x069b, B:313:0x06a3, B:314:0x06ae, B:316:0x06b6, B:317:0x06c1, B:319:0x06c9, B:320:0x06d5, B:322:0x06dd, B:323:0x06e9, B:325:0x06f1, B:326:0x06fc, B:328:0x0704, B:329:0x0710, B:331:0x0718, B:332:0x0724, B:334:0x072c), top: B:349:0x0559 }] */
    /* JADX WARN: Code duplicated, block: B:307:0x067d A[Catch: all -> 0x0579, TryCatch #1 {all -> 0x0579, blocks: (B:253:0x0559, B:255:0x055f, B:257:0x0567, B:259:0x0573, B:262:0x057c, B:264:0x0584, B:266:0x0590, B:267:0x0595, B:269:0x059d, B:270:0x05a8, B:272:0x05b0, B:273:0x05bb, B:275:0x05c3, B:276:0x05ce, B:278:0x05d6, B:279:0x05e2, B:281:0x05ea, B:282:0x05f6, B:284:0x05fe, B:287:0x060a, B:288:0x060f, B:290:0x0617, B:291:0x0623, B:293:0x062b, B:295:0x0637, B:296:0x063c, B:298:0x0644, B:299:0x0650, B:301:0x0658, B:302:0x0662, B:304:0x066a, B:305:0x0675, B:307:0x067d, B:308:0x0688, B:310:0x0690, B:311:0x069b, B:313:0x06a3, B:314:0x06ae, B:316:0x06b6, B:317:0x06c1, B:319:0x06c9, B:320:0x06d5, B:322:0x06dd, B:323:0x06e9, B:325:0x06f1, B:326:0x06fc, B:328:0x0704, B:329:0x0710, B:331:0x0718, B:332:0x0724, B:334:0x072c), top: B:349:0x0559 }] */
    /* JADX WARN: Code duplicated, block: B:310:0x0690 A[Catch: all -> 0x0579, TryCatch #1 {all -> 0x0579, blocks: (B:253:0x0559, B:255:0x055f, B:257:0x0567, B:259:0x0573, B:262:0x057c, B:264:0x0584, B:266:0x0590, B:267:0x0595, B:269:0x059d, B:270:0x05a8, B:272:0x05b0, B:273:0x05bb, B:275:0x05c3, B:276:0x05ce, B:278:0x05d6, B:279:0x05e2, B:281:0x05ea, B:282:0x05f6, B:284:0x05fe, B:287:0x060a, B:288:0x060f, B:290:0x0617, B:291:0x0623, B:293:0x062b, B:295:0x0637, B:296:0x063c, B:298:0x0644, B:299:0x0650, B:301:0x0658, B:302:0x0662, B:304:0x066a, B:305:0x0675, B:307:0x067d, B:308:0x0688, B:310:0x0690, B:311:0x069b, B:313:0x06a3, B:314:0x06ae, B:316:0x06b6, B:317:0x06c1, B:319:0x06c9, B:320:0x06d5, B:322:0x06dd, B:323:0x06e9, B:325:0x06f1, B:326:0x06fc, B:328:0x0704, B:329:0x0710, B:331:0x0718, B:332:0x0724, B:334:0x072c), top: B:349:0x0559 }] */
    /* JADX WARN: Code duplicated, block: B:313:0x06a3 A[Catch: all -> 0x0579, TryCatch #1 {all -> 0x0579, blocks: (B:253:0x0559, B:255:0x055f, B:257:0x0567, B:259:0x0573, B:262:0x057c, B:264:0x0584, B:266:0x0590, B:267:0x0595, B:269:0x059d, B:270:0x05a8, B:272:0x05b0, B:273:0x05bb, B:275:0x05c3, B:276:0x05ce, B:278:0x05d6, B:279:0x05e2, B:281:0x05ea, B:282:0x05f6, B:284:0x05fe, B:287:0x060a, B:288:0x060f, B:290:0x0617, B:291:0x0623, B:293:0x062b, B:295:0x0637, B:296:0x063c, B:298:0x0644, B:299:0x0650, B:301:0x0658, B:302:0x0662, B:304:0x066a, B:305:0x0675, B:307:0x067d, B:308:0x0688, B:310:0x0690, B:311:0x069b, B:313:0x06a3, B:314:0x06ae, B:316:0x06b6, B:317:0x06c1, B:319:0x06c9, B:320:0x06d5, B:322:0x06dd, B:323:0x06e9, B:325:0x06f1, B:326:0x06fc, B:328:0x0704, B:329:0x0710, B:331:0x0718, B:332:0x0724, B:334:0x072c), top: B:349:0x0559 }] */
    /* JADX WARN: Code duplicated, block: B:316:0x06b6 A[Catch: all -> 0x0579, TryCatch #1 {all -> 0x0579, blocks: (B:253:0x0559, B:255:0x055f, B:257:0x0567, B:259:0x0573, B:262:0x057c, B:264:0x0584, B:266:0x0590, B:267:0x0595, B:269:0x059d, B:270:0x05a8, B:272:0x05b0, B:273:0x05bb, B:275:0x05c3, B:276:0x05ce, B:278:0x05d6, B:279:0x05e2, B:281:0x05ea, B:282:0x05f6, B:284:0x05fe, B:287:0x060a, B:288:0x060f, B:290:0x0617, B:291:0x0623, B:293:0x062b, B:295:0x0637, B:296:0x063c, B:298:0x0644, B:299:0x0650, B:301:0x0658, B:302:0x0662, B:304:0x066a, B:305:0x0675, B:307:0x067d, B:308:0x0688, B:310:0x0690, B:311:0x069b, B:313:0x06a3, B:314:0x06ae, B:316:0x06b6, B:317:0x06c1, B:319:0x06c9, B:320:0x06d5, B:322:0x06dd, B:323:0x06e9, B:325:0x06f1, B:326:0x06fc, B:328:0x0704, B:329:0x0710, B:331:0x0718, B:332:0x0724, B:334:0x072c), top: B:349:0x0559 }] */
    /* JADX WARN: Code duplicated, block: B:319:0x06c9 A[Catch: all -> 0x0579, TryCatch #1 {all -> 0x0579, blocks: (B:253:0x0559, B:255:0x055f, B:257:0x0567, B:259:0x0573, B:262:0x057c, B:264:0x0584, B:266:0x0590, B:267:0x0595, B:269:0x059d, B:270:0x05a8, B:272:0x05b0, B:273:0x05bb, B:275:0x05c3, B:276:0x05ce, B:278:0x05d6, B:279:0x05e2, B:281:0x05ea, B:282:0x05f6, B:284:0x05fe, B:287:0x060a, B:288:0x060f, B:290:0x0617, B:291:0x0623, B:293:0x062b, B:295:0x0637, B:296:0x063c, B:298:0x0644, B:299:0x0650, B:301:0x0658, B:302:0x0662, B:304:0x066a, B:305:0x0675, B:307:0x067d, B:308:0x0688, B:310:0x0690, B:311:0x069b, B:313:0x06a3, B:314:0x06ae, B:316:0x06b6, B:317:0x06c1, B:319:0x06c9, B:320:0x06d5, B:322:0x06dd, B:323:0x06e9, B:325:0x06f1, B:326:0x06fc, B:328:0x0704, B:329:0x0710, B:331:0x0718, B:332:0x0724, B:334:0x072c), top: B:349:0x0559 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:322:0x06dd A[Catch: all -> 0x0579, TryCatch #1 {all -> 0x0579, blocks: (B:253:0x0559, B:255:0x055f, B:257:0x0567, B:259:0x0573, B:262:0x057c, B:264:0x0584, B:266:0x0590, B:267:0x0595, B:269:0x059d, B:270:0x05a8, B:272:0x05b0, B:273:0x05bb, B:275:0x05c3, B:276:0x05ce, B:278:0x05d6, B:279:0x05e2, B:281:0x05ea, B:282:0x05f6, B:284:0x05fe, B:287:0x060a, B:288:0x060f, B:290:0x0617, B:291:0x0623, B:293:0x062b, B:295:0x0637, B:296:0x063c, B:298:0x0644, B:299:0x0650, B:301:0x0658, B:302:0x0662, B:304:0x066a, B:305:0x0675, B:307:0x067d, B:308:0x0688, B:310:0x0690, B:311:0x069b, B:313:0x06a3, B:314:0x06ae, B:316:0x06b6, B:317:0x06c1, B:319:0x06c9, B:320:0x06d5, B:322:0x06dd, B:323:0x06e9, B:325:0x06f1, B:326:0x06fc, B:328:0x0704, B:329:0x0710, B:331:0x0718, B:332:0x0724, B:334:0x072c), top: B:349:0x0559 }] */
    /* JADX WARN: Code duplicated, block: B:325:0x06f1 A[Catch: all -> 0x0579, TryCatch #1 {all -> 0x0579, blocks: (B:253:0x0559, B:255:0x055f, B:257:0x0567, B:259:0x0573, B:262:0x057c, B:264:0x0584, B:266:0x0590, B:267:0x0595, B:269:0x059d, B:270:0x05a8, B:272:0x05b0, B:273:0x05bb, B:275:0x05c3, B:276:0x05ce, B:278:0x05d6, B:279:0x05e2, B:281:0x05ea, B:282:0x05f6, B:284:0x05fe, B:287:0x060a, B:288:0x060f, B:290:0x0617, B:291:0x0623, B:293:0x062b, B:295:0x0637, B:296:0x063c, B:298:0x0644, B:299:0x0650, B:301:0x0658, B:302:0x0662, B:304:0x066a, B:305:0x0675, B:307:0x067d, B:308:0x0688, B:310:0x0690, B:311:0x069b, B:313:0x06a3, B:314:0x06ae, B:316:0x06b6, B:317:0x06c1, B:319:0x06c9, B:320:0x06d5, B:322:0x06dd, B:323:0x06e9, B:325:0x06f1, B:326:0x06fc, B:328:0x0704, B:329:0x0710, B:331:0x0718, B:332:0x0724, B:334:0x072c), top: B:349:0x0559 }] */
    /* JADX WARN: Code duplicated, block: B:328:0x0704 A[Catch: all -> 0x0579, TryCatch #1 {all -> 0x0579, blocks: (B:253:0x0559, B:255:0x055f, B:257:0x0567, B:259:0x0573, B:262:0x057c, B:264:0x0584, B:266:0x0590, B:267:0x0595, B:269:0x059d, B:270:0x05a8, B:272:0x05b0, B:273:0x05bb, B:275:0x05c3, B:276:0x05ce, B:278:0x05d6, B:279:0x05e2, B:281:0x05ea, B:282:0x05f6, B:284:0x05fe, B:287:0x060a, B:288:0x060f, B:290:0x0617, B:291:0x0623, B:293:0x062b, B:295:0x0637, B:296:0x063c, B:298:0x0644, B:299:0x0650, B:301:0x0658, B:302:0x0662, B:304:0x066a, B:305:0x0675, B:307:0x067d, B:308:0x0688, B:310:0x0690, B:311:0x069b, B:313:0x06a3, B:314:0x06ae, B:316:0x06b6, B:317:0x06c1, B:319:0x06c9, B:320:0x06d5, B:322:0x06dd, B:323:0x06e9, B:325:0x06f1, B:326:0x06fc, B:328:0x0704, B:329:0x0710, B:331:0x0718, B:332:0x0724, B:334:0x072c), top: B:349:0x0559 }] */
    /* JADX WARN: Code duplicated, block: B:331:0x0718 A[Catch: all -> 0x0579, TryCatch #1 {all -> 0x0579, blocks: (B:253:0x0559, B:255:0x055f, B:257:0x0567, B:259:0x0573, B:262:0x057c, B:264:0x0584, B:266:0x0590, B:267:0x0595, B:269:0x059d, B:270:0x05a8, B:272:0x05b0, B:273:0x05bb, B:275:0x05c3, B:276:0x05ce, B:278:0x05d6, B:279:0x05e2, B:281:0x05ea, B:282:0x05f6, B:284:0x05fe, B:287:0x060a, B:288:0x060f, B:290:0x0617, B:291:0x0623, B:293:0x062b, B:295:0x0637, B:296:0x063c, B:298:0x0644, B:299:0x0650, B:301:0x0658, B:302:0x0662, B:304:0x066a, B:305:0x0675, B:307:0x067d, B:308:0x0688, B:310:0x0690, B:311:0x069b, B:313:0x06a3, B:314:0x06ae, B:316:0x06b6, B:317:0x06c1, B:319:0x06c9, B:320:0x06d5, B:322:0x06dd, B:323:0x06e9, B:325:0x06f1, B:326:0x06fc, B:328:0x0704, B:329:0x0710, B:331:0x0718, B:332:0x0724, B:334:0x072c), top: B:349:0x0559 }] */
    /* JADX WARN: Code duplicated, block: B:334:0x072c A[Catch: all -> 0x0579, TRY_LEAVE, TryCatch #1 {all -> 0x0579, blocks: (B:253:0x0559, B:255:0x055f, B:257:0x0567, B:259:0x0573, B:262:0x057c, B:264:0x0584, B:266:0x0590, B:267:0x0595, B:269:0x059d, B:270:0x05a8, B:272:0x05b0, B:273:0x05bb, B:275:0x05c3, B:276:0x05ce, B:278:0x05d6, B:279:0x05e2, B:281:0x05ea, B:282:0x05f6, B:284:0x05fe, B:287:0x060a, B:288:0x060f, B:290:0x0617, B:291:0x0623, B:293:0x062b, B:295:0x0637, B:296:0x063c, B:298:0x0644, B:299:0x0650, B:301:0x0658, B:302:0x0662, B:304:0x066a, B:305:0x0675, B:307:0x067d, B:308:0x0688, B:310:0x0690, B:311:0x069b, B:313:0x06a3, B:314:0x06ae, B:316:0x06b6, B:317:0x06c1, B:319:0x06c9, B:320:0x06d5, B:322:0x06dd, B:323:0x06e9, B:325:0x06f1, B:326:0x06fc, B:328:0x0704, B:329:0x0710, B:331:0x0718, B:332:0x0724, B:334:0x072c), top: B:349:0x0559 }] */
    /* JADX WARN: Code duplicated, block: B:344:0x0781  */
    /* JADX WARN: Code duplicated, block: B:347:0x02d4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:349:0x0559 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:35:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:37:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:38:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:41:0x0104  */
    /* JADX WARN: Code duplicated, block: B:42:0x010c  */
    /* JADX WARN: Code duplicated, block: B:45:0x0116  */
    /* JADX WARN: Code duplicated, block: B:48:0x0126  */
    /* JADX WARN: Code duplicated, block: B:50:0x012e  */
    /* JADX WARN: Code duplicated, block: B:53:0x0141  */
    /* JADX WARN: Code duplicated, block: B:54:0x014d  */
    /* JADX WARN: Code duplicated, block: B:62:0x0176  */
    /* JADX WARN: Code duplicated, block: B:65:0x0185  */
    /* JADX WARN: Code duplicated, block: B:68:0x0198  */
    /* JADX WARN: Code duplicated, block: B:71:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:74:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:77:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:80:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:83:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:86:0x0200  */
    /* JADX WARN: Code duplicated, block: B:89:0x021d  */
    /* JADX WARN: Code duplicated, block: B:92:0x022d  */
    /* JADX WARN: Code duplicated, block: B:95:0x023f  */
    /* JADX WARN: Code duplicated, block: B:98:0x024c  */
    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC6799wN
    public void YFl(JSONObject jSONObject) throws Throwable {
        String str;
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        JSONObject jSONObjectOptJSONObject3;
        JSONObject jSONObjectOptJSONObject4;
        String str2;
        JSONObject jSONObjectOptJSONObject5;
        String str3;
        JSONObject jSONObjectOptJSONObject6;
        JSONObject jSONObjectOptJSONObject7;
        String strOptString;
        int iOptInt;
        String strOptString2;
        String strOptString3;
        String str4;
        String str5;
        String str6;
        int iOptInt2;
        int iOptInt3;
        int iOptInt4;
        int i3;
        String strOptString4;
        boolean z2;
        boolean z3;
        JSONArray jSONArrayOptJSONArray;
        int i4;
        String strOptString5;
        int iOptInt5;
        long jOptLong;
        String str7 = "read_video_from_cache";
        InterfaceC6799wN.YFl YFl = YFl();
        JSONObject jSONObjectMo59682wN = rkt.JwO().mo59682wN();
        JSONObject jSONObjectOptJSONObject8 = jSONObject.optJSONObject("digest");
        try {
            if (jSONObjectOptJSONObject8 != null && jSONObjectMo59682wN != null) {
                str = "video_cache_config";
                boolean z4 = jSONObjectOptJSONObject8.toString().equals(jSONObjectMo59682wN.toString());
                this.f66962tN = z4;
                if (jSONObjectOptJSONObject8 != null) {
                    YFl.YFl("digest", jSONObjectOptJSONObject8.toString());
                } else {
                    YFl.YFl("digest");
                }
                YFl.YFl("data_time", jSONObject.optLong("data_time"));
                if (jSONObject.has("req_inter_min")) {
                    jOptLong = jSONObject.optLong("req_inter_min", 10L) * ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS;
                    if (jOptLong >= 0 || jOptLong > 86400000) {
                        jOptLong = TTAdConstant.AD_MAX_EVENT_TIME;
                    }
                    YFl.YFl("req_inter_min", jOptLong);
                }
                if (jSONObject.has("lp_new_style")) {
                    YFl.YFl("landingpage_new_style", jSONObject.optInt("lp_new_style", Integer.MAX_VALUE));
                }
                if (jSONObject.has("blank_detect_rate")) {
                    iOptInt5 = jSONObject.optInt("blank_detect_rate", 30);
                    if (iOptInt5 >= 0 || iOptInt5 > 100) {
                        iOptInt5 = 30;
                    }
                    YFl.YFl("blank_detect_rate", iOptInt5);
                }
                jSONObjectOptJSONObject = jSONObject.optJSONObject("feq_policy");
                if (jSONObjectOptJSONObject != null) {
                    if (jSONObjectOptJSONObject.has(IronSourceConstants.EVENTS_DURATION)) {
                        YFl.YFl(IronSourceConstants.EVENTS_DURATION, jSONObjectOptJSONObject.optLong(IronSourceConstants.EVENTS_DURATION) * 1000);
                    }
                    if (jSONObjectOptJSONObject.has(AppLovinMediationProvider.MAX)) {
                        YFl.YFl(AppLovinMediationProvider.MAX, jSONObjectOptJSONObject.optInt(AppLovinMediationProvider.MAX));
                    }
                } else {
                    str7 = "read_video_from_cache";
                }
                if (jSONObject.has("vbtt")) {
                    YFl.YFl("vbtt", jSONObject.optInt("vbtt", 5));
                }
                jSONObjectOptJSONObject2 = jSONObject.optJSONObject("abtest");
                if (jSONObjectOptJSONObject2 != null) {
                    if (jSONObjectOptJSONObject2.has("version")) {
                        YFl.YFl("ab_test_version", jSONObjectOptJSONObject2.optString("version"));
                    }
                    if (jSONObjectOptJSONObject2.has("param")) {
                        YFl.YFl("ab_test_param", jSONObjectOptJSONObject2.optString("param"));
                    }
                } else {
                    rkt.JwO().DSW();
                }
                jSONObjectOptJSONObject3 = jSONObject.optJSONObject("log_rate_conf");
                if (jSONObjectOptJSONObject3 != null && jSONObjectOptJSONObject3.has("global_rate")) {
                    YFl.YFl("global_rate", (float) jSONObjectOptJSONObject3.optDouble("global_rate", 1.0d));
                }
                if (jSONObject.has("pyload_h5")) {
                    YFl.YFl("pyload_h5", jSONObject.optString("pyload_h5"));
                }
                if (jSONObject.has("pure_pyload_h5")) {
                    YFl.YFl("playableLoadH5Url", jSONObject.optString("pure_pyload_h5"));
                }
                if (jSONObject.has("ads_url")) {
                    YFl.YFl("ads_url", jSONObject.optString("ads_url"));
                }
                if (jSONObject.has("app_log_url")) {
                    YFl.YFl("app_log_url", jSONObject.optString("app_log_url"));
                }
                if (jSONObject.has("coppa")) {
                    int iOptInt6 = jSONObject.optInt("coppa", -99);
                    com.bytedance.sdk.openadsdk.core.NjR.m58904Sg().AlY(iOptInt6);
                    YFl.YFl("coppa", iOptInt6);
                }
                if (jSONObject.has(CampaignEx.JSON_KEY_PRIVACY_URL)) {
                    YFl.YFl("policy_url", jSONObject.optString(CampaignEx.JSON_KEY_PRIVACY_URL));
                }
                if (jSONObject.has("consent_url")) {
                    YFl.YFl("consent_url", jSONObject.optString("consent_url"));
                }
                if (jSONObject.has("ivrv_downward")) {
                    YFl.YFl("ivrv_downward", jSONObject.optInt("ivrv_downward", 0));
                }
                if (jSONObject.has("dc")) {
                    YFl.YFl("dc", jSONObject.optString("dc"));
                }
                rkt.JwO().YFl(jSONObject, YFl);
                rkt.JwO().mo59640Sg(jSONObject, YFl);
                if (jSONObject.has("if_both_open")) {
                    YFl.YFl("if_both_open", jSONObject.optInt("if_both_open", 0));
                }
                if (jSONObject.has("support_tnc")) {
                    YFl.YFl("support_tnc", jSONObject.optInt("support_tnc", 1));
                }
                if (jSONObject.has("insert_js_config")) {
                    YFl.YFl("insert_js_config", jSONObject.optString("insert_js_config", ""));
                }
                if (jSONObject.has("max_tpl_cnts")) {
                    YFl.YFl("max_tpl_cnts", jSONObject.optInt("max_tpl_cnts", 100));
                }
                jSONObjectOptJSONObject4 = jSONObject.optJSONObject("app_common_config");
                if (jSONObjectOptJSONObject4 != null) {
                    if (jSONObjectOptJSONObject4.has("force_language")) {
                        strOptString5 = jSONObjectOptJSONObject4.optString("force_language");
                        if (!TextUtils.isEmpty(strOptString5) && AlY.contains(strOptString5)) {
                            YFl.YFl("force_language", strOptString5);
                        }
                    }
                    if (jSONObjectOptJSONObject4.has("fetch_tpl_timeout_ctrl")) {
                        YFl.YFl("fetch_tpl_timeout_ctrl", jSONObjectOptJSONObject4.optInt("fetch_tpl_timeout_ctrl", 3000));
                    }
                    if (jSONObjectOptJSONObject4.has("fetch_tpl_second")) {
                        z2 = false;
                        YFl.YFl("fetch_tpl_second", jSONObjectOptJSONObject4.optInt("fetch_tpl_second", 0));
                    } else {
                        z2 = false;
                    }
                    if (jSONObjectOptJSONObject4.has("support_gzip")) {
                        YFl.YFl("support_gzip", jSONObjectOptJSONObject4.optBoolean("support_gzip", z2));
                    }
                    if (jSONObjectOptJSONObject4.has("aes_key")) {
                        YFl.YFl("aes_key", jSONObjectOptJSONObject4.optString("aes_key"));
                    }
                    if (jSONObjectOptJSONObject4.has("support_rtl")) {
                        z3 = false;
                        YFl.YFl("support_rtl", jSONObjectOptJSONObject4.optBoolean("support_rtl", false));
                    } else {
                        z3 = false;
                    }
                    if (jSONObjectOptJSONObject4.has("ad_revenue_enable")) {
                        YFl.YFl("ad_revenue_enable", jSONObjectOptJSONObject4.optBoolean("ad_revenue_enable", z3));
                    }
                    if (jSONObjectOptJSONObject4.has("gecko_hosts")) {
                        try {
                            this.f66963wN.clear();
                            jSONArrayOptJSONArray = jSONObjectOptJSONObject4.optJSONArray("gecko_hosts");
                            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() != 0) {
                                for (i4 = 0; i4 < jSONArrayOptJSONArray.length(); i4++) {
                                    this.f66963wN.add(jSONArrayOptJSONArray.getString(i4));
                                }
                            }
                            this.f66963wN = YFl(this.f66963wN);
                            YFl.YFl("gecko_hosts", jSONArrayOptJSONArray.toString());
                        } catch (Throwable th) {
                            com.bytedance.sdk.component.utils.YoT.m57490Sg("GeckoLog: settings json error ".concat(String.valueOf(th)));
                        }
                    }
                }
                str2 = str7;
                if (jSONObject.has(str2)) {
                    YFl.YFl(str2, jSONObject.optInt(str2, 1));
                }
                C6797tN.YFl(jSONObject.optJSONArray("ad_slot_conf_list"));
                jSONObjectOptJSONObject5 = jSONObject.optJSONObject("privacy");
                if (jSONObjectOptJSONObject5 != null) {
                    if (jSONObjectOptJSONObject5.has("ad_enable")) {
                        i3 = Integer.MAX_VALUE;
                        YFl.YFl("privacy_ad_enable", jSONObjectOptJSONObject5.optInt("ad_enable", Integer.MAX_VALUE));
                    } else {
                        i3 = Integer.MAX_VALUE;
                    }
                    if (jSONObjectOptJSONObject5.has("personalized_ad")) {
                        YFl.YFl("privacy_personalized_ad", jSONObjectOptJSONObject5.optInt("personalized_ad", i3));
                    }
                    if (jSONObjectOptJSONObject5.has("sladar_enable")) {
                        YFl.YFl("privacy_sladar_enable", jSONObjectOptJSONObject5.optInt("sladar_enable", i3));
                    }
                    if (jSONObjectOptJSONObject5.has("app_log_enable")) {
                        YFl.YFl("privacy_app_log_enable", jSONObjectOptJSONObject5.optInt("app_log_enable", i3));
                    }
                    if (jSONObjectOptJSONObject5.has("debug_unlock")) {
                        YFl.YFl("privacy_debug_unlock", jSONObjectOptJSONObject5.optInt("debug_unlock", i3));
                    }
                    if (jSONObjectOptJSONObject5.has("fields_allowed")) {
                        strOptString4 = jSONObjectOptJSONObject5.optString("fields_allowed", "");
                        if (TextUtils.isEmpty(strOptString4)) {
                            YFl.YFl("privacy_fields_allowed");
                        } else {
                            YFl.YFl("privacy_fields_allowed", strOptString4);
                        }
                    }
                }
                str3 = str;
                if (jSONObject.has(str3)) {
                    YFl.YFl(str3, jSONObject.optString(str3));
                }
                if (jSONObject.has("loaded_recall_time")) {
                    iOptInt4 = jSONObject.optInt("loaded_recall_time", 0);
                    if (iOptInt4 != 0 && iOptInt4 != 1) {
                        iOptInt4 = 0;
                    }
                    YFl.YFl("loadedCallbackOpportunity", iOptInt4);
                }
                if (jSONObject.has("load_strategy")) {
                    iOptInt3 = jSONObject.optInt("load_strategy", 0);
                    if (iOptInt3 != 0 && iOptInt3 != 1) {
                        iOptInt3 = 0;
                    }
                    YFl.YFl("load_callback_strategy", iOptInt3);
                }
                if (jSONObject.has("splash_video_load_strategy")) {
                    iOptInt2 = jSONObject.optInt("splash_video_load_strategy", 0);
                    if (iOptInt2 >= 0 || iOptInt2 > 3) {
                        iOptInt2 = 0;
                    }
                    YFl.YFl("splash_video_load_strategy", iOptInt2);
                }
                if (jSONObject.has("allow_blind_mode_request_ad")) {
                    YFl.YFl("allow_blind_mode_request_ad", jSONObject.optBoolean("allow_blind_mode_request_ad", false));
                }
                jSONObjectOptJSONObject6 = jSONObject.optJSONObject("bus_con");
                if (jSONObjectOptJSONObject6 != null) {
                    if (jSONObjectOptJSONObject6.has("bus_con_send_log_type")) {
                        YFl.YFl("bus_con_send_log_type", jSONObjectOptJSONObject6.optInt("bus_con_send_log_type", 1));
                    }
                    if (jSONObjectOptJSONObject6.has("bus_con_sec_type")) {
                        YFl.YFl("bus_con_sec_type", jSONObjectOptJSONObject6.optInt("bus_con_sec_type", Integer.MAX_VALUE));
                    }
                    if (jSONObjectOptJSONObject6.has("bus_con_dislike_report_raw")) {
                        YFl.YFl("bus_con_dislike_report_raw", jSONObjectOptJSONObject6.optBoolean("bus_con_dislike_report_raw", false));
                    }
                    if (jSONObjectOptJSONObject6.has("bus_con_adshow_check_enable")) {
                        YFl.YFl("bus_con_adshow_check_enable", jSONObjectOptJSONObject6.optBoolean("bus_con_adshow_check_enable", true));
                    }
                    if (jSONObjectOptJSONObject6.has("bus_con_tnc_interval")) {
                        YFl.YFl("bus_con_tnc_interval", jSONObjectOptJSONObject6.optLong("bus_con_tnc_interval", TTAdConstant.AD_MAX_EVENT_TIME));
                    }
                    if (jSONObjectOptJSONObject6.has("bus_con_token_thread_count")) {
                        YFl.YFl("bus_con_token_thread_count", jSONObjectOptJSONObject6.optInt("bus_con_token_thread_count", 4));
                    }
                    if (jSONObjectOptJSONObject6.has("bus_con_video_keep_screen_on")) {
                        YFl.YFl("bus_con_video_keep_screen_on", jSONObjectOptJSONObject6.optInt("bus_con_video_keep_screen_on", 1));
                    }
                    if (jSONObjectOptJSONObject6.has("bus_con_auto_click_delay")) {
                        YFl.YFl("bus_con_auto_click_delay", jSONObjectOptJSONObject6.optInt("bus_con_auto_click_delay", 3000));
                    }
                    if (jSONObjectOptJSONObject6.has("bus_con_express_host")) {
                        YFl.YFl("bus_con_express_host", jSONObjectOptJSONObject6.optString("bus_con_express_host", "https://sf16-static.i18n-pglstatp.com/obj/ad-pattern-sg/"));
                    }
                    if (jSONObjectOptJSONObject6.has("bus_con_rewardedfull_link")) {
                        YFl.YFl("bus_con_rewardedfull_link", jSONObjectOptJSONObject6.optInt("bus_con_rewardedfull_link", 0));
                    }
                    if (jSONObjectOptJSONObject6.has("bus_con_check_clz")) {
                        YFl.YFl("bus_con_check_clz", jSONObjectOptJSONObject6.optString("bus_con_check_clz", ""));
                    }
                    if (jSONObjectOptJSONObject6.has("bus_con_url_check")) {
                        YFl.YFl("bus_con_url_check", jSONObjectOptJSONObject6.optInt("bus_con_url_check", 1));
                    }
                    if (jSONObjectOptJSONObject6.has("bus_con_behavior_count")) {
                        YFl.YFl("bus_con_behavior_count", jSONObjectOptJSONObject6.optInt("bus_con_behavior_count", 300));
                    }
                    str4 = rkt.YFl;
                    if (jSONObjectOptJSONObject6.has(str4)) {
                        YFl.YFl(str4, jSONObjectOptJSONObject6.optBoolean(str4, false));
                    }
                    str5 = rkt.f67002Sg;
                    if (jSONObjectOptJSONObject6.has(str5)) {
                        YFl.YFl(str5, jSONObjectOptJSONObject6.optInt(str5, 10000));
                    }
                    str6 = rkt.f67005tN;
                    if (jSONObjectOptJSONObject6.has(str6)) {
                        YFl.YFl(str6, (float) jSONObjectOptJSONObject6.optDouble(str6, 1.0d));
                    }
                }
                if (jSONObject.has("perf_con")) {
                    try {
                        jSONObjectOptJSONObject7 = jSONObject.optJSONObject("perf_con");
                        if (jSONObjectOptJSONObject7 != null) {
                            if (jSONObjectOptJSONObject7.has("perf_con_stats_rate")) {
                                strOptString3 = jSONObjectOptJSONObject7.optString("perf_con_stats_rate");
                                if (!TextUtils.isEmpty(strOptString3)) {
                                    YFl.YFl("perf_con_stats_rate", strOptString3);
                                }
                            }
                            if (jSONObjectOptJSONObject7.has("perf_con_applog_send")) {
                                strOptString2 = jSONObjectOptJSONObject7.optString("perf_con_applog_send");
                                if (!TextUtils.isEmpty(strOptString2)) {
                                    YFl.YFl("perf_con_applog_send", strOptString2);
                                }
                            }
                            if (jSONObjectOptJSONObject7.has("perf_con_apm_native")) {
                                YFl.YFl("perf_con_apm_native", jSONObjectOptJSONObject7.optInt("perf_con_apm_native"));
                            }
                            if (jSONObjectOptJSONObject7.has("perf_con_webview_preload_cache")) {
                                YFl.YFl("perf_con_webview_preload_cache", jSONObjectOptJSONObject7.optInt("perf_con_webview_preload_cache"));
                            }
                            if (jSONObjectOptJSONObject7.has("perf_con_webview_preload_cache_v3")) {
                                YFl.YFl("perf_con_webview_preload_cache_v3", jSONObjectOptJSONObject7.optInt("perf_con_webview_preload_cache_v3"));
                            }
                            if (jSONObjectOptJSONObject7.has("perf_con_webview_cache_count")) {
                                YFl.YFl("perf_con_webview_cache_count", jSONObjectOptJSONObject7.optInt("perf_con_webview_cache_count", 0));
                            }
                            if (jSONObjectOptJSONObject7.has("perf_con_webview_cache_count_v3")) {
                                YFl.YFl("perf_con_webview_cache_count_v3", jSONObjectOptJSONObject7.optInt("perf_con_webview_cache_count_v3", 0));
                            }
                            if (jSONObjectOptJSONObject7.has("perf_con_thread_stack_size") && (iOptInt = jSONObjectOptJSONObject7.optInt("perf_con_thread_stack_size")) >= -524288 && iOptInt <= 0) {
                                YFl.YFl("perf_con_thread_stack_size", iOptInt);
                            }
                            if (jSONObjectOptJSONObject7.has("perf_con_use_new_thread_pool")) {
                                YFl.YFl("perf_con_use_new_thread_pool", jSONObjectOptJSONObject7.optInt("perf_con_use_new_thread_pool", 0));
                            }
                            if (jSONObjectOptJSONObject7.has("perf_con_thread_pool_config")) {
                                strOptString = jSONObjectOptJSONObject7.optString("perf_con_thread_pool_config");
                                if (!TextUtils.isEmpty(strOptString)) {
                                    YFl.YFl("perf_con_thread_pool_config", strOptString);
                                }
                            }
                            if (jSONObjectOptJSONObject7.has("perf_con_is_new_net_thread")) {
                                YFl.YFl("perf_con_is_new_net_thread", jSONObjectOptJSONObject7.optInt("perf_con_is_new_net_thread", 0));
                            }
                            if (jSONObjectOptJSONObject7.has("perf_con_use_prop")) {
                                VOe.YFl(jSONObjectOptJSONObject7.optInt("perf_con_use_prop", 1));
                            }
                            if (jSONObjectOptJSONObject7.has("perf_con_adlog_expire_time")) {
                                YFl.YFl("perf_con_adlog_expire_time", jSONObjectOptJSONObject7.optLong("perf_con_adlog_expire_time"));
                            }
                            if (jSONObjectOptJSONObject7.has("perf_con_adlog_turn_off_retry_ad")) {
                                YFl.YFl("perf_con_adlog_turn_off_retry_ad", jSONObjectOptJSONObject7.optLong("perf_con_adlog_turn_off_retry_ad"));
                            }
                            if (jSONObjectOptJSONObject7.has("perf_con_adlog_turn_off_retry_stats")) {
                                YFl.YFl("perf_con_adlog_turn_off_retry_stats", jSONObjectOptJSONObject7.optLong("perf_con_adlog_turn_off_retry_stats"));
                            }
                            if (jSONObjectOptJSONObject7.has("perf_con_applog_rate")) {
                                YFl.YFl("perf_con_applog_rate", jSONObjectOptJSONObject7.optString("perf_con_applog_rate"));
                            }
                            if (jSONObjectOptJSONObject7.has("perf_con_track_url_strategy")) {
                                YFl.YFl("perf_con_track_url_strategy", jSONObjectOptJSONObject7.optString("perf_con_track_url_strategy"));
                            }
                            if (jSONObjectOptJSONObject7.has("perf_con_drawable_code")) {
                                YFl.YFl("perf_con_drawable_code", jSONObjectOptJSONObject7.optInt("perf_con_drawable_code", 0));
                            }
                            if (jSONObjectOptJSONObject7.has("perf_con_close_button_delay_check_time")) {
                                YFl.YFl("perf_con_close_button_delay_check_time", jSONObjectOptJSONObject7.optInt("perf_con_close_button_delay_check_time", -1));
                            }
                            if (jSONObjectOptJSONObject7.has("perf_con_drop2rt_skip_label_list")) {
                                YFl.YFl("perf_con_drop2rt_skip_label_list", jSONObjectOptJSONObject7.optString("perf_con_drop2rt_skip_label_list"));
                            }
                            if (jSONObjectOptJSONObject7.has("perf_con_crypt_V4_get_ad")) {
                                YFl.YFl("perf_con_crypt_V4_get_ad", jSONObjectOptJSONObject7.optBoolean("perf_con_crypt_V4_get_ad", false));
                            }
                            if (jSONObjectOptJSONObject7.has("perf_con_crypt_V4_applog")) {
                                YFl.YFl("perf_con_crypt_V4_applog", jSONObjectOptJSONObject7.optBoolean("perf_con_crypt_V4_applog", false));
                            }
                            if (jSONObjectOptJSONObject7.has("perf_con_crypt_V4")) {
                                YFl.YFl("perf_con_crypt_V4", jSONObjectOptJSONObject7.optBoolean("perf_con_crypt_V4", false));
                            }
                        }
                    } catch (Throwable th2) {
                        com.bytedance.sdk.component.utils.YoT.YFl("SettingsDefaultRepository", th2.getMessage());
                    }
                }
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("app_common_config", jSONObjectOptJSONObject4);
                jSONObject2.put("perf_con", jSONObject.optJSONObject("perf_con"));
                jSONObject2.put("bus_con", jSONObject.optJSONObject("bus_con"));
                YFl.YFl("core_settings", jSONObject2.toString());
                if (jSONObject.has("dual_event_url")) {
                    YFl.YFl("dual_event_url", jSONObject.optString("dual_event_url"));
                }
                YFl.YFl();
                rkt.JwO().Cfr();
                AlY();
            }
            str = "video_cache_config";
            jSONObject2.put("app_common_config", jSONObjectOptJSONObject4);
            jSONObject2.put("perf_con", jSONObject.optJSONObject("perf_con"));
            jSONObject2.put("bus_con", jSONObject.optJSONObject("bus_con"));
        } catch (JSONException e3) {
            com.bytedance.sdk.component.utils.YoT.YFl("SettingsDefaultRepository", "coreSettingJson", e3.getMessage());
        }
        this.f66962tN = z4;
        if (jSONObjectOptJSONObject8 != null) {
            YFl.YFl("digest", jSONObjectOptJSONObject8.toString());
        } else {
            YFl.YFl("digest");
        }
        YFl.YFl("data_time", jSONObject.optLong("data_time"));
        if (jSONObject.has("req_inter_min")) {
            jOptLong = jSONObject.optLong("req_inter_min", 10L) * ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS;
            if (jOptLong >= 0) {
                jOptLong = TTAdConstant.AD_MAX_EVENT_TIME;
            } else {
                jOptLong = TTAdConstant.AD_MAX_EVENT_TIME;
            }
            YFl.YFl("req_inter_min", jOptLong);
        }
        if (jSONObject.has("lp_new_style")) {
            YFl.YFl("landingpage_new_style", jSONObject.optInt("lp_new_style", Integer.MAX_VALUE));
        }
        if (jSONObject.has("blank_detect_rate")) {
            iOptInt5 = jSONObject.optInt("blank_detect_rate", 30);
            if (iOptInt5 >= 0) {
                iOptInt5 = 30;
            } else {
                iOptInt5 = 30;
            }
            YFl.YFl("blank_detect_rate", iOptInt5);
        }
        jSONObjectOptJSONObject = jSONObject.optJSONObject("feq_policy");
        if (jSONObjectOptJSONObject != null) {
            if (jSONObjectOptJSONObject.has(IronSourceConstants.EVENTS_DURATION)) {
                YFl.YFl(IronSourceConstants.EVENTS_DURATION, jSONObjectOptJSONObject.optLong(IronSourceConstants.EVENTS_DURATION) * 1000);
            }
            if (jSONObjectOptJSONObject.has(AppLovinMediationProvider.MAX)) {
                YFl.YFl(AppLovinMediationProvider.MAX, jSONObjectOptJSONObject.optInt(AppLovinMediationProvider.MAX));
            }
        } else {
            str7 = "read_video_from_cache";
        }
        if (jSONObject.has("vbtt")) {
            YFl.YFl("vbtt", jSONObject.optInt("vbtt", 5));
        }
        jSONObjectOptJSONObject2 = jSONObject.optJSONObject("abtest");
        if (jSONObjectOptJSONObject2 != null) {
            if (jSONObjectOptJSONObject2.has("version")) {
                YFl.YFl("ab_test_version", jSONObjectOptJSONObject2.optString("version"));
            }
            if (jSONObjectOptJSONObject2.has("param")) {
                YFl.YFl("ab_test_param", jSONObjectOptJSONObject2.optString("param"));
            }
        } else {
            rkt.JwO().DSW();
        }
        jSONObjectOptJSONObject3 = jSONObject.optJSONObject("log_rate_conf");
        if (jSONObjectOptJSONObject3 != null) {
            YFl.YFl("global_rate", (float) jSONObjectOptJSONObject3.optDouble("global_rate", 1.0d));
        }
        if (jSONObject.has("pyload_h5")) {
            YFl.YFl("pyload_h5", jSONObject.optString("pyload_h5"));
        }
        if (jSONObject.has("pure_pyload_h5")) {
            YFl.YFl("playableLoadH5Url", jSONObject.optString("pure_pyload_h5"));
        }
        if (jSONObject.has("ads_url")) {
            YFl.YFl("ads_url", jSONObject.optString("ads_url"));
        }
        if (jSONObject.has("app_log_url")) {
            YFl.YFl("app_log_url", jSONObject.optString("app_log_url"));
        }
        if (jSONObject.has("coppa")) {
            int iOptInt7 = jSONObject.optInt("coppa", -99);
            com.bytedance.sdk.openadsdk.core.NjR.m58904Sg().AlY(iOptInt7);
            YFl.YFl("coppa", iOptInt7);
        }
        if (jSONObject.has(CampaignEx.JSON_KEY_PRIVACY_URL)) {
            YFl.YFl("policy_url", jSONObject.optString(CampaignEx.JSON_KEY_PRIVACY_URL));
        }
        if (jSONObject.has("consent_url")) {
            YFl.YFl("consent_url", jSONObject.optString("consent_url"));
        }
        if (jSONObject.has("ivrv_downward")) {
            YFl.YFl("ivrv_downward", jSONObject.optInt("ivrv_downward", 0));
        }
        if (jSONObject.has("dc")) {
            YFl.YFl("dc", jSONObject.optString("dc"));
        }
        rkt.JwO().YFl(jSONObject, YFl);
        rkt.JwO().mo59640Sg(jSONObject, YFl);
        if (jSONObject.has("if_both_open")) {
            YFl.YFl("if_both_open", jSONObject.optInt("if_both_open", 0));
        }
        if (jSONObject.has("support_tnc")) {
            YFl.YFl("support_tnc", jSONObject.optInt("support_tnc", 1));
        }
        if (jSONObject.has("insert_js_config")) {
            YFl.YFl("insert_js_config", jSONObject.optString("insert_js_config", ""));
        }
        if (jSONObject.has("max_tpl_cnts")) {
            YFl.YFl("max_tpl_cnts", jSONObject.optInt("max_tpl_cnts", 100));
        }
        jSONObjectOptJSONObject4 = jSONObject.optJSONObject("app_common_config");
        if (jSONObjectOptJSONObject4 != null) {
            if (jSONObjectOptJSONObject4.has("force_language")) {
                strOptString5 = jSONObjectOptJSONObject4.optString("force_language");
                if (!TextUtils.isEmpty(strOptString5)) {
                    YFl.YFl("force_language", strOptString5);
                }
            }
            if (jSONObjectOptJSONObject4.has("fetch_tpl_timeout_ctrl")) {
                YFl.YFl("fetch_tpl_timeout_ctrl", jSONObjectOptJSONObject4.optInt("fetch_tpl_timeout_ctrl", 3000));
            }
            if (jSONObjectOptJSONObject4.has("fetch_tpl_second")) {
                z2 = false;
                YFl.YFl("fetch_tpl_second", jSONObjectOptJSONObject4.optInt("fetch_tpl_second", 0));
            } else {
                z2 = false;
            }
            if (jSONObjectOptJSONObject4.has("support_gzip")) {
                YFl.YFl("support_gzip", jSONObjectOptJSONObject4.optBoolean("support_gzip", z2));
            }
            if (jSONObjectOptJSONObject4.has("aes_key")) {
                YFl.YFl("aes_key", jSONObjectOptJSONObject4.optString("aes_key"));
            }
            if (jSONObjectOptJSONObject4.has("support_rtl")) {
                z3 = false;
                YFl.YFl("support_rtl", jSONObjectOptJSONObject4.optBoolean("support_rtl", false));
            } else {
                z3 = false;
            }
            if (jSONObjectOptJSONObject4.has("ad_revenue_enable")) {
                YFl.YFl("ad_revenue_enable", jSONObjectOptJSONObject4.optBoolean("ad_revenue_enable", z3));
            }
            if (jSONObjectOptJSONObject4.has("gecko_hosts")) {
                this.f66963wN.clear();
                jSONArrayOptJSONArray = jSONObjectOptJSONObject4.optJSONArray("gecko_hosts");
                if (jSONArrayOptJSONArray != null) {
                    while (i4 < jSONArrayOptJSONArray.length()) {
                        this.f66963wN.add(jSONArrayOptJSONArray.getString(i4));
                    }
                }
                this.f66963wN = YFl(this.f66963wN);
                YFl.YFl("gecko_hosts", jSONArrayOptJSONArray.toString());
            }
        }
        str2 = str7;
        if (jSONObject.has(str2)) {
            YFl.YFl(str2, jSONObject.optInt(str2, 1));
        }
        C6797tN.YFl(jSONObject.optJSONArray("ad_slot_conf_list"));
        jSONObjectOptJSONObject5 = jSONObject.optJSONObject("privacy");
        if (jSONObjectOptJSONObject5 != null) {
            if (jSONObjectOptJSONObject5.has("ad_enable")) {
                i3 = Integer.MAX_VALUE;
                YFl.YFl("privacy_ad_enable", jSONObjectOptJSONObject5.optInt("ad_enable", Integer.MAX_VALUE));
            } else {
                i3 = Integer.MAX_VALUE;
            }
            if (jSONObjectOptJSONObject5.has("personalized_ad")) {
                YFl.YFl("privacy_personalized_ad", jSONObjectOptJSONObject5.optInt("personalized_ad", i3));
            }
            if (jSONObjectOptJSONObject5.has("sladar_enable")) {
                YFl.YFl("privacy_sladar_enable", jSONObjectOptJSONObject5.optInt("sladar_enable", i3));
            }
            if (jSONObjectOptJSONObject5.has("app_log_enable")) {
                YFl.YFl("privacy_app_log_enable", jSONObjectOptJSONObject5.optInt("app_log_enable", i3));
            }
            if (jSONObjectOptJSONObject5.has("debug_unlock")) {
                YFl.YFl("privacy_debug_unlock", jSONObjectOptJSONObject5.optInt("debug_unlock", i3));
            }
            if (jSONObjectOptJSONObject5.has("fields_allowed")) {
                strOptString4 = jSONObjectOptJSONObject5.optString("fields_allowed", "");
                if (TextUtils.isEmpty(strOptString4)) {
                    YFl.YFl("privacy_fields_allowed", strOptString4);
                } else {
                    YFl.YFl("privacy_fields_allowed");
                }
            }
        }
        str3 = str;
        if (jSONObject.has(str3)) {
            YFl.YFl(str3, jSONObject.optString(str3));
        }
        if (jSONObject.has("loaded_recall_time")) {
            iOptInt4 = jSONObject.optInt("loaded_recall_time", 0);
            if (iOptInt4 != 0) {
                iOptInt4 = 0;
            }
            YFl.YFl("loadedCallbackOpportunity", iOptInt4);
        }
        if (jSONObject.has("load_strategy")) {
            iOptInt3 = jSONObject.optInt("load_strategy", 0);
            if (iOptInt3 != 0) {
                iOptInt3 = 0;
            }
            YFl.YFl("load_callback_strategy", iOptInt3);
        }
        if (jSONObject.has("splash_video_load_strategy")) {
            iOptInt2 = jSONObject.optInt("splash_video_load_strategy", 0);
            if (iOptInt2 >= 0) {
                iOptInt2 = 0;
            } else {
                iOptInt2 = 0;
            }
            YFl.YFl("splash_video_load_strategy", iOptInt2);
        }
        if (jSONObject.has("allow_blind_mode_request_ad")) {
            YFl.YFl("allow_blind_mode_request_ad", jSONObject.optBoolean("allow_blind_mode_request_ad", false));
        }
        jSONObjectOptJSONObject6 = jSONObject.optJSONObject("bus_con");
        if (jSONObjectOptJSONObject6 != null) {
            if (jSONObjectOptJSONObject6.has("bus_con_send_log_type")) {
                YFl.YFl("bus_con_send_log_type", jSONObjectOptJSONObject6.optInt("bus_con_send_log_type", 1));
            }
            if (jSONObjectOptJSONObject6.has("bus_con_sec_type")) {
                YFl.YFl("bus_con_sec_type", jSONObjectOptJSONObject6.optInt("bus_con_sec_type", Integer.MAX_VALUE));
            }
            if (jSONObjectOptJSONObject6.has("bus_con_dislike_report_raw")) {
                YFl.YFl("bus_con_dislike_report_raw", jSONObjectOptJSONObject6.optBoolean("bus_con_dislike_report_raw", false));
            }
            if (jSONObjectOptJSONObject6.has("bus_con_adshow_check_enable")) {
                YFl.YFl("bus_con_adshow_check_enable", jSONObjectOptJSONObject6.optBoolean("bus_con_adshow_check_enable", true));
            }
            if (jSONObjectOptJSONObject6.has("bus_con_tnc_interval")) {
                YFl.YFl("bus_con_tnc_interval", jSONObjectOptJSONObject6.optLong("bus_con_tnc_interval", TTAdConstant.AD_MAX_EVENT_TIME));
            }
            if (jSONObjectOptJSONObject6.has("bus_con_token_thread_count")) {
                YFl.YFl("bus_con_token_thread_count", jSONObjectOptJSONObject6.optInt("bus_con_token_thread_count", 4));
            }
            if (jSONObjectOptJSONObject6.has("bus_con_video_keep_screen_on")) {
                YFl.YFl("bus_con_video_keep_screen_on", jSONObjectOptJSONObject6.optInt("bus_con_video_keep_screen_on", 1));
            }
            if (jSONObjectOptJSONObject6.has("bus_con_auto_click_delay")) {
                YFl.YFl("bus_con_auto_click_delay", jSONObjectOptJSONObject6.optInt("bus_con_auto_click_delay", 3000));
            }
            if (jSONObjectOptJSONObject6.has("bus_con_express_host")) {
                YFl.YFl("bus_con_express_host", jSONObjectOptJSONObject6.optString("bus_con_express_host", "https://sf16-static.i18n-pglstatp.com/obj/ad-pattern-sg/"));
            }
            if (jSONObjectOptJSONObject6.has("bus_con_rewardedfull_link")) {
                YFl.YFl("bus_con_rewardedfull_link", jSONObjectOptJSONObject6.optInt("bus_con_rewardedfull_link", 0));
            }
            if (jSONObjectOptJSONObject6.has("bus_con_check_clz")) {
                YFl.YFl("bus_con_check_clz", jSONObjectOptJSONObject6.optString("bus_con_check_clz", ""));
            }
            if (jSONObjectOptJSONObject6.has("bus_con_url_check")) {
                YFl.YFl("bus_con_url_check", jSONObjectOptJSONObject6.optInt("bus_con_url_check", 1));
            }
            if (jSONObjectOptJSONObject6.has("bus_con_behavior_count")) {
                YFl.YFl("bus_con_behavior_count", jSONObjectOptJSONObject6.optInt("bus_con_behavior_count", 300));
            }
            str4 = rkt.YFl;
            if (jSONObjectOptJSONObject6.has(str4)) {
                YFl.YFl(str4, jSONObjectOptJSONObject6.optBoolean(str4, false));
            }
            str5 = rkt.f67002Sg;
            if (jSONObjectOptJSONObject6.has(str5)) {
                YFl.YFl(str5, jSONObjectOptJSONObject6.optInt(str5, 10000));
            }
            str6 = rkt.f67005tN;
            if (jSONObjectOptJSONObject6.has(str6)) {
                YFl.YFl(str6, (float) jSONObjectOptJSONObject6.optDouble(str6, 1.0d));
            }
        }
        if (jSONObject.has("perf_con")) {
            jSONObjectOptJSONObject7 = jSONObject.optJSONObject("perf_con");
            if (jSONObjectOptJSONObject7 != null) {
                if (jSONObjectOptJSONObject7.has("perf_con_stats_rate")) {
                    strOptString3 = jSONObjectOptJSONObject7.optString("perf_con_stats_rate");
                    if (!TextUtils.isEmpty(strOptString3)) {
                        YFl.YFl("perf_con_stats_rate", strOptString3);
                    }
                }
                if (jSONObjectOptJSONObject7.has("perf_con_applog_send")) {
                    strOptString2 = jSONObjectOptJSONObject7.optString("perf_con_applog_send");
                    if (!TextUtils.isEmpty(strOptString2)) {
                        YFl.YFl("perf_con_applog_send", strOptString2);
                    }
                }
                if (jSONObjectOptJSONObject7.has("perf_con_apm_native")) {
                    YFl.YFl("perf_con_apm_native", jSONObjectOptJSONObject7.optInt("perf_con_apm_native"));
                }
                if (jSONObjectOptJSONObject7.has("perf_con_webview_preload_cache")) {
                    YFl.YFl("perf_con_webview_preload_cache", jSONObjectOptJSONObject7.optInt("perf_con_webview_preload_cache"));
                }
                if (jSONObjectOptJSONObject7.has("perf_con_webview_preload_cache_v3")) {
                    YFl.YFl("perf_con_webview_preload_cache_v3", jSONObjectOptJSONObject7.optInt("perf_con_webview_preload_cache_v3"));
                }
                if (jSONObjectOptJSONObject7.has("perf_con_webview_cache_count")) {
                    YFl.YFl("perf_con_webview_cache_count", jSONObjectOptJSONObject7.optInt("perf_con_webview_cache_count", 0));
                }
                if (jSONObjectOptJSONObject7.has("perf_con_webview_cache_count_v3")) {
                    YFl.YFl("perf_con_webview_cache_count_v3", jSONObjectOptJSONObject7.optInt("perf_con_webview_cache_count_v3", 0));
                }
                if (jSONObjectOptJSONObject7.has("perf_con_thread_stack_size")) {
                    YFl.YFl("perf_con_thread_stack_size", iOptInt);
                }
                if (jSONObjectOptJSONObject7.has("perf_con_use_new_thread_pool")) {
                    YFl.YFl("perf_con_use_new_thread_pool", jSONObjectOptJSONObject7.optInt("perf_con_use_new_thread_pool", 0));
                }
                if (jSONObjectOptJSONObject7.has("perf_con_thread_pool_config")) {
                    strOptString = jSONObjectOptJSONObject7.optString("perf_con_thread_pool_config");
                    if (!TextUtils.isEmpty(strOptString)) {
                        YFl.YFl("perf_con_thread_pool_config", strOptString);
                    }
                }
                if (jSONObjectOptJSONObject7.has("perf_con_is_new_net_thread")) {
                    YFl.YFl("perf_con_is_new_net_thread", jSONObjectOptJSONObject7.optInt("perf_con_is_new_net_thread", 0));
                }
                if (jSONObjectOptJSONObject7.has("perf_con_use_prop")) {
                    VOe.YFl(jSONObjectOptJSONObject7.optInt("perf_con_use_prop", 1));
                }
                if (jSONObjectOptJSONObject7.has("perf_con_adlog_expire_time")) {
                    YFl.YFl("perf_con_adlog_expire_time", jSONObjectOptJSONObject7.optLong("perf_con_adlog_expire_time"));
                }
                if (jSONObjectOptJSONObject7.has("perf_con_adlog_turn_off_retry_ad")) {
                    YFl.YFl("perf_con_adlog_turn_off_retry_ad", jSONObjectOptJSONObject7.optLong("perf_con_adlog_turn_off_retry_ad"));
                }
                if (jSONObjectOptJSONObject7.has("perf_con_adlog_turn_off_retry_stats")) {
                    YFl.YFl("perf_con_adlog_turn_off_retry_stats", jSONObjectOptJSONObject7.optLong("perf_con_adlog_turn_off_retry_stats"));
                }
                if (jSONObjectOptJSONObject7.has("perf_con_applog_rate")) {
                    YFl.YFl("perf_con_applog_rate", jSONObjectOptJSONObject7.optString("perf_con_applog_rate"));
                }
                if (jSONObjectOptJSONObject7.has("perf_con_track_url_strategy")) {
                    YFl.YFl("perf_con_track_url_strategy", jSONObjectOptJSONObject7.optString("perf_con_track_url_strategy"));
                }
                if (jSONObjectOptJSONObject7.has("perf_con_drawable_code")) {
                    YFl.YFl("perf_con_drawable_code", jSONObjectOptJSONObject7.optInt("perf_con_drawable_code", 0));
                }
                if (jSONObjectOptJSONObject7.has("perf_con_close_button_delay_check_time")) {
                    YFl.YFl("perf_con_close_button_delay_check_time", jSONObjectOptJSONObject7.optInt("perf_con_close_button_delay_check_time", -1));
                }
                if (jSONObjectOptJSONObject7.has("perf_con_drop2rt_skip_label_list")) {
                    YFl.YFl("perf_con_drop2rt_skip_label_list", jSONObjectOptJSONObject7.optString("perf_con_drop2rt_skip_label_list"));
                }
                if (jSONObjectOptJSONObject7.has("perf_con_crypt_V4_get_ad")) {
                    YFl.YFl("perf_con_crypt_V4_get_ad", jSONObjectOptJSONObject7.optBoolean("perf_con_crypt_V4_get_ad", false));
                }
                if (jSONObjectOptJSONObject7.has("perf_con_crypt_V4_applog")) {
                    YFl.YFl("perf_con_crypt_V4_applog", jSONObjectOptJSONObject7.optBoolean("perf_con_crypt_V4_applog", false));
                }
                if (jSONObjectOptJSONObject7.has("perf_con_crypt_V4")) {
                    YFl.YFl("perf_con_crypt_V4", jSONObjectOptJSONObject7.optBoolean("perf_con_crypt_V4", false));
                }
            }
        }
        JSONObject jSONObject3 = new JSONObject();
        YFl.YFl("core_settings", jSONObject3.toString());
        if (jSONObject.has("dual_event_url")) {
            YFl.YFl("dual_event_url", jSONObject.optString("dual_event_url"));
        }
        YFl.YFl();
        rkt.JwO().Cfr();
        AlY();
    }
}
