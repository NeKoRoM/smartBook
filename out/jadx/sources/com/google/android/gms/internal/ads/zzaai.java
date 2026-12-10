package com.google.android.gms.internal.ads;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Point;
import android.media.MediaCodecInfo;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.os.Trace;
import android.util.Pair;
import android.view.Surface;
import androidx.annotation.CallSuper;
import androidx.annotation.Nullable;
import com.applovin.exoplayer2.common.base.Ascii;
import com.google.android.gms.common.Scopes;
import com.google.android.gms.drive.MetadataChangeSet;
import com.google.android.gms.fido.u2f.api.common.RegisterRequest;
import com.google.android.gms.games.GamesStatusCodes;
import com.google.api.Service;
import com.google.protobuf.DescriptorProtos;
import com.json.C13864o6;
import com.json.InterfaceC13347c3;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.TsExtractor;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import io.appmetrica.analytics.BuildConfig;
import io.appmetrica.analytics.impl.C24020c9;
import java.nio.ByteBuffer;
import java.util.List;
import okhttp3.internal.p420ws.WebSocketProtocol;
import okio.Utf8;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

/* JADX INFO: loaded from: classes9.dex */
public final class zzaai extends zzsy implements zzaao {
    private static final int[] zzb = {1920, 1600, 1440, 1280, 960, 854, 640, 540, 480};
    private static boolean zzc;
    private static boolean zzd;
    private long zzA;
    private int zzB;
    private long zzC;
    private zzci zzD;

    @Nullable
    private zzci zzE;
    private int zzF;
    private int zzG;

    @Nullable
    private zzaam zzH;
    private long zzI;
    private long zzJ;
    private boolean zzK;
    private final Context zze;
    private final boolean zzf;
    private final zzabf zzg;
    private final boolean zzh;
    private final zzaap zzi;
    private final zzaan zzj;
    private zzaah zzk;
    private boolean zzl;
    private boolean zzm;
    private zzabl zzn;
    private boolean zzo;
    private List zzp;

    @Nullable
    private Surface zzq;

    @Nullable
    private zzaal zzr;
    private zzee zzs;
    private boolean zzt;
    private int zzu;
    private int zzv;
    private long zzw;
    private int zzx;
    private int zzy;
    private int zzz;

    public zzaai(Context context, zzsl zzslVar, zzta zztaVar, long j3, boolean z2, @Nullable Handler handler, @Nullable zzabg zzabgVar, int i3, float f3) {
        super(2, zzslVar, zztaVar, false, 30.0f);
        Context applicationContext = context.getApplicationContext();
        this.zze = applicationContext;
        this.zzn = null;
        this.zzg = new zzabf(handler, zzabgVar);
        this.zzf = true;
        this.zzi = new zzaap(applicationContext, this, 0L);
        this.zzj = new zzaan();
        this.zzh = "NVIDIA".equals(zzen.zzc);
        this.zzs = zzee.zza;
        this.zzu = 1;
        this.zzv = 0;
        this.zzD = zzci.zza;
        this.zzG = 0;
        this.zzE = null;
        this.zzF = -1000;
        this.zzI = C16907C.TIME_UNSET;
        this.zzJ = C16907C.TIME_UNSET;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:101:0x0147  */
    /* JADX WARN: Code duplicated, block: B:102:0x014b  */
    /* JADX WARN: Code duplicated, block: B:104:0x0153  */
    /* JADX WARN: Code duplicated, block: B:105:0x0157  */
    /* JADX WARN: Code duplicated, block: B:107:0x015f  */
    /* JADX WARN: Code duplicated, block: B:108:0x0163  */
    /* JADX WARN: Code duplicated, block: B:110:0x016b  */
    /* JADX WARN: Code duplicated, block: B:111:0x016f  */
    /* JADX WARN: Code duplicated, block: B:113:0x0177  */
    /* JADX WARN: Code duplicated, block: B:114:0x017b  */
    /* JADX WARN: Code duplicated, block: B:116:0x0183  */
    /* JADX WARN: Code duplicated, block: B:117:0x0187  */
    /* JADX WARN: Code duplicated, block: B:119:0x018f  */
    /* JADX WARN: Code duplicated, block: B:120:0x0193  */
    /* JADX WARN: Code duplicated, block: B:122:0x019b  */
    /* JADX WARN: Code duplicated, block: B:123:0x019f  */
    /* JADX WARN: Code duplicated, block: B:125:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:126:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:128:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:129:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:131:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:132:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:134:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:135:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:137:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:138:0x01db  */
    /* JADX WARN: Code duplicated, block: B:140:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:141:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:143:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:144:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:146:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:147:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:149:0x0207  */
    /* JADX WARN: Code duplicated, block: B:150:0x020b  */
    /* JADX WARN: Code duplicated, block: B:152:0x0213  */
    /* JADX WARN: Code duplicated, block: B:153:0x0217  */
    /* JADX WARN: Code duplicated, block: B:155:0x021f  */
    /* JADX WARN: Code duplicated, block: B:156:0x0223  */
    /* JADX WARN: Code duplicated, block: B:158:0x022b  */
    /* JADX WARN: Code duplicated, block: B:159:0x022f  */
    /* JADX WARN: Code duplicated, block: B:161:0x0237  */
    /* JADX WARN: Code duplicated, block: B:162:0x023b  */
    /* JADX WARN: Code duplicated, block: B:164:0x0243  */
    /* JADX WARN: Code duplicated, block: B:165:0x0247  */
    /* JADX WARN: Code duplicated, block: B:167:0x024f  */
    /* JADX WARN: Code duplicated, block: B:168:0x0253  */
    /* JADX WARN: Code duplicated, block: B:170:0x025b  */
    /* JADX WARN: Code duplicated, block: B:171:0x025f  */
    /* JADX WARN: Code duplicated, block: B:173:0x0267  */
    /* JADX WARN: Code duplicated, block: B:174:0x026b  */
    /* JADX WARN: Code duplicated, block: B:176:0x0273  */
    /* JADX WARN: Code duplicated, block: B:177:0x0277  */
    /* JADX WARN: Code duplicated, block: B:179:0x027f  */
    /* JADX WARN: Code duplicated, block: B:180:0x0283  */
    /* JADX WARN: Code duplicated, block: B:182:0x028b  */
    /* JADX WARN: Code duplicated, block: B:183:0x028f  */
    /* JADX WARN: Code duplicated, block: B:185:0x0297  */
    /* JADX WARN: Code duplicated, block: B:186:0x029b  */
    /* JADX WARN: Code duplicated, block: B:188:0x02a3  */
    /* JADX WARN: Code duplicated, block: B:189:0x02a7  */
    /* JADX WARN: Code duplicated, block: B:191:0x02af  */
    /* JADX WARN: Code duplicated, block: B:192:0x02b3  */
    /* JADX WARN: Code duplicated, block: B:194:0x02bb  */
    /* JADX WARN: Code duplicated, block: B:195:0x02bf  */
    /* JADX WARN: Code duplicated, block: B:197:0x02c7  */
    /* JADX WARN: Code duplicated, block: B:198:0x02cb  */
    /* JADX WARN: Code duplicated, block: B:200:0x02d3  */
    /* JADX WARN: Code duplicated, block: B:201:0x02d7  */
    /* JADX WARN: Code duplicated, block: B:203:0x02df  */
    /* JADX WARN: Code duplicated, block: B:204:0x02e3  */
    /* JADX WARN: Code duplicated, block: B:206:0x02eb  */
    /* JADX WARN: Code duplicated, block: B:207:0x02ef  */
    /* JADX WARN: Code duplicated, block: B:209:0x02f7  */
    /* JADX WARN: Code duplicated, block: B:210:0x02fb  */
    /* JADX WARN: Code duplicated, block: B:212:0x0303  */
    /* JADX WARN: Code duplicated, block: B:213:0x0307  */
    /* JADX WARN: Code duplicated, block: B:215:0x030f  */
    /* JADX WARN: Code duplicated, block: B:216:0x0313  */
    /* JADX WARN: Code duplicated, block: B:218:0x031b  */
    /* JADX WARN: Code duplicated, block: B:219:0x031f  */
    /* JADX WARN: Code duplicated, block: B:221:0x0327  */
    /* JADX WARN: Code duplicated, block: B:222:0x032b  */
    /* JADX WARN: Code duplicated, block: B:224:0x0333  */
    /* JADX WARN: Code duplicated, block: B:225:0x0337  */
    /* JADX WARN: Code duplicated, block: B:227:0x033f  */
    /* JADX WARN: Code duplicated, block: B:228:0x0343  */
    /* JADX WARN: Code duplicated, block: B:230:0x034b  */
    /* JADX WARN: Code duplicated, block: B:231:0x034f  */
    /* JADX WARN: Code duplicated, block: B:233:0x0357  */
    /* JADX WARN: Code duplicated, block: B:234:0x035b  */
    /* JADX WARN: Code duplicated, block: B:236:0x0363  */
    /* JADX WARN: Code duplicated, block: B:237:0x0367  */
    /* JADX WARN: Code duplicated, block: B:239:0x036f  */
    /* JADX WARN: Code duplicated, block: B:240:0x0373  */
    /* JADX WARN: Code duplicated, block: B:242:0x037b  */
    /* JADX WARN: Code duplicated, block: B:243:0x037f  */
    /* JADX WARN: Code duplicated, block: B:245:0x0387  */
    /* JADX WARN: Code duplicated, block: B:246:0x038b  */
    /* JADX WARN: Code duplicated, block: B:248:0x0393  */
    /* JADX WARN: Code duplicated, block: B:249:0x0397  */
    /* JADX WARN: Code duplicated, block: B:251:0x039f  */
    /* JADX WARN: Code duplicated, block: B:252:0x03a3  */
    /* JADX WARN: Code duplicated, block: B:254:0x03ab  */
    /* JADX WARN: Code duplicated, block: B:255:0x03af  */
    /* JADX WARN: Code duplicated, block: B:257:0x03b7  */
    /* JADX WARN: Code duplicated, block: B:258:0x03ba  */
    /* JADX WARN: Code duplicated, block: B:260:0x03c2  */
    /* JADX WARN: Code duplicated, block: B:261:0x03c6  */
    /* JADX WARN: Code duplicated, block: B:263:0x03ce  */
    /* JADX WARN: Code duplicated, block: B:264:0x03d1  */
    /* JADX WARN: Code duplicated, block: B:266:0x03d9  */
    /* JADX WARN: Code duplicated, block: B:267:0x03dc  */
    /* JADX WARN: Code duplicated, block: B:269:0x03e4  */
    /* JADX WARN: Code duplicated, block: B:270:0x03e8  */
    /* JADX WARN: Code duplicated, block: B:272:0x03f0  */
    /* JADX WARN: Code duplicated, block: B:273:0x03f4  */
    /* JADX WARN: Code duplicated, block: B:275:0x03fc  */
    /* JADX WARN: Code duplicated, block: B:276:0x0400  */
    /* JADX WARN: Code duplicated, block: B:278:0x0408  */
    /* JADX WARN: Code duplicated, block: B:279:0x040c  */
    /* JADX WARN: Code duplicated, block: B:281:0x0414  */
    /* JADX WARN: Code duplicated, block: B:282:0x0418  */
    /* JADX WARN: Code duplicated, block: B:284:0x0420  */
    /* JADX WARN: Code duplicated, block: B:285:0x0424  */
    /* JADX WARN: Code duplicated, block: B:287:0x042c  */
    /* JADX WARN: Code duplicated, block: B:288:0x0430  */
    /* JADX WARN: Code duplicated, block: B:290:0x0438  */
    /* JADX WARN: Code duplicated, block: B:291:0x043c  */
    /* JADX WARN: Code duplicated, block: B:293:0x0444  */
    /* JADX WARN: Code duplicated, block: B:294:0x0448  */
    /* JADX WARN: Code duplicated, block: B:296:0x0450  */
    /* JADX WARN: Code duplicated, block: B:297:0x0454  */
    /* JADX WARN: Code duplicated, block: B:299:0x045c  */
    /* JADX WARN: Code duplicated, block: B:300:0x0460  */
    /* JADX WARN: Code duplicated, block: B:302:0x0468  */
    /* JADX WARN: Code duplicated, block: B:303:0x046c  */
    /* JADX WARN: Code duplicated, block: B:305:0x0474  */
    /* JADX WARN: Code duplicated, block: B:306:0x0478  */
    /* JADX WARN: Code duplicated, block: B:308:0x0480  */
    /* JADX WARN: Code duplicated, block: B:309:0x0484  */
    /* JADX WARN: Code duplicated, block: B:311:0x048c  */
    /* JADX WARN: Code duplicated, block: B:312:0x0490  */
    /* JADX WARN: Code duplicated, block: B:314:0x0498  */
    /* JADX WARN: Code duplicated, block: B:315:0x049b  */
    /* JADX WARN: Code duplicated, block: B:317:0x04a3  */
    /* JADX WARN: Code duplicated, block: B:318:0x04a6  */
    /* JADX WARN: Code duplicated, block: B:320:0x04ae  */
    /* JADX WARN: Code duplicated, block: B:321:0x04b1  */
    /* JADX WARN: Code duplicated, block: B:323:0x04b9  */
    /* JADX WARN: Code duplicated, block: B:324:0x04bd  */
    /* JADX WARN: Code duplicated, block: B:327:0x04c7  */
    /* JADX WARN: Code duplicated, block: B:329:0x04cf  */
    /* JADX WARN: Code duplicated, block: B:330:0x04d3  */
    /* JADX WARN: Code duplicated, block: B:332:0x04db  */
    /* JADX WARN: Code duplicated, block: B:333:0x04df  */
    /* JADX WARN: Code duplicated, block: B:335:0x04e7  */
    /* JADX WARN: Code duplicated, block: B:336:0x04eb  */
    /* JADX WARN: Code duplicated, block: B:338:0x04f3  */
    /* JADX WARN: Code duplicated, block: B:339:0x04f7  */
    /* JADX WARN: Code duplicated, block: B:341:0x04ff  */
    /* JADX WARN: Code duplicated, block: B:342:0x0503  */
    /* JADX WARN: Code duplicated, block: B:344:0x050b  */
    /* JADX WARN: Code duplicated, block: B:345:0x050f  */
    /* JADX WARN: Code duplicated, block: B:347:0x0517  */
    /* JADX WARN: Code duplicated, block: B:348:0x051b  */
    /* JADX WARN: Code duplicated, block: B:350:0x0523  */
    /* JADX WARN: Code duplicated, block: B:351:0x0527  */
    /* JADX WARN: Code duplicated, block: B:353:0x052f  */
    /* JADX WARN: Code duplicated, block: B:354:0x0533  */
    /* JADX WARN: Code duplicated, block: B:356:0x053b  */
    /* JADX WARN: Code duplicated, block: B:357:0x053f  */
    /* JADX WARN: Code duplicated, block: B:359:0x0547  */
    /* JADX WARN: Code duplicated, block: B:360:0x054b  */
    /* JADX WARN: Code duplicated, block: B:362:0x0553  */
    /* JADX WARN: Code duplicated, block: B:363:0x0557  */
    /* JADX WARN: Code duplicated, block: B:365:0x055f  */
    /* JADX WARN: Code duplicated, block: B:366:0x0563  */
    /* JADX WARN: Code duplicated, block: B:368:0x056b  */
    /* JADX WARN: Code duplicated, block: B:369:0x056f  */
    /* JADX WARN: Code duplicated, block: B:371:0x0577  */
    /* JADX WARN: Code duplicated, block: B:372:0x057b  */
    /* JADX WARN: Code duplicated, block: B:374:0x0583  */
    /* JADX WARN: Code duplicated, block: B:375:0x0587  */
    /* JADX WARN: Code duplicated, block: B:377:0x058f  */
    /* JADX WARN: Code duplicated, block: B:378:0x0593  */
    /* JADX WARN: Code duplicated, block: B:380:0x059b  */
    /* JADX WARN: Code duplicated, block: B:381:0x059f  */
    /* JADX WARN: Code duplicated, block: B:383:0x05a7  */
    /* JADX WARN: Code duplicated, block: B:384:0x05ab  */
    /* JADX WARN: Code duplicated, block: B:386:0x05b3  */
    /* JADX WARN: Code duplicated, block: B:387:0x05b7  */
    /* JADX WARN: Code duplicated, block: B:389:0x05bf  */
    /* JADX WARN: Code duplicated, block: B:38:0x007b  */
    /* JADX WARN: Code duplicated, block: B:390:0x05c3  */
    /* JADX WARN: Code duplicated, block: B:392:0x05cb  */
    /* JADX WARN: Code duplicated, block: B:393:0x05cf  */
    /* JADX WARN: Code duplicated, block: B:395:0x05d7  */
    /* JADX WARN: Code duplicated, block: B:396:0x05db  */
    /* JADX WARN: Code duplicated, block: B:398:0x05e3  */
    /* JADX WARN: Code duplicated, block: B:399:0x05e7  */
    /* JADX WARN: Code duplicated, block: B:401:0x05ef  */
    /* JADX WARN: Code duplicated, block: B:402:0x05f3  */
    /* JADX WARN: Code duplicated, block: B:404:0x05fb  */
    /* JADX WARN: Code duplicated, block: B:405:0x05ff  */
    /* JADX WARN: Code duplicated, block: B:407:0x0607  */
    /* JADX WARN: Code duplicated, block: B:408:0x060b  */
    /* JADX WARN: Code duplicated, block: B:410:0x0613  */
    /* JADX WARN: Code duplicated, block: B:411:0x0617  */
    /* JADX WARN: Code duplicated, block: B:413:0x061f  */
    /* JADX WARN: Code duplicated, block: B:414:0x0623  */
    /* JADX WARN: Code duplicated, block: B:416:0x062b  */
    /* JADX WARN: Code duplicated, block: B:417:0x062f  */
    /* JADX WARN: Code duplicated, block: B:419:0x0637  */
    /* JADX WARN: Code duplicated, block: B:41:0x0080 A[FALL_THROUGH] */
    /* JADX WARN: Code duplicated, block: B:420:0x063b  */
    /* JADX WARN: Code duplicated, block: B:422:0x0643  */
    /* JADX WARN: Code duplicated, block: B:423:0x0647  */
    /* JADX WARN: Code duplicated, block: B:425:0x064f  */
    /* JADX WARN: Code duplicated, block: B:426:0x0653  */
    /* JADX WARN: Code duplicated, block: B:428:0x065b  */
    /* JADX WARN: Code duplicated, block: B:429:0x065e  */
    /* JADX WARN: Code duplicated, block: B:431:0x0666  */
    /* JADX WARN: Code duplicated, block: B:432:0x0669  */
    /* JADX WARN: Code duplicated, block: B:434:0x0671  */
    /* JADX WARN: Code duplicated, block: B:435:0x0675  */
    /* JADX WARN: Code duplicated, block: B:437:0x067d  */
    /* JADX WARN: Code duplicated, block: B:438:0x0681  */
    /* JADX WARN: Code duplicated, block: B:440:0x0689  */
    /* JADX WARN: Code duplicated, block: B:441:0x068d  */
    /* JADX WARN: Code duplicated, block: B:443:0x0695  */
    /* JADX WARN: Code duplicated, block: B:444:0x0699  */
    /* JADX WARN: Code duplicated, block: B:446:0x06a1  */
    /* JADX WARN: Code duplicated, block: B:447:0x06a5  */
    /* JADX WARN: Code duplicated, block: B:449:0x06ad  */
    /* JADX WARN: Code duplicated, block: B:44:0x0086  */
    /* JADX WARN: Code duplicated, block: B:450:0x06b1  */
    /* JADX WARN: Code duplicated, block: B:452:0x06b9  */
    /* JADX WARN: Code duplicated, block: B:453:0x06bd  */
    /* JADX WARN: Code duplicated, block: B:455:0x06c5  */
    /* JADX WARN: Code duplicated, block: B:456:0x06c9  */
    /* JADX WARN: Code duplicated, block: B:458:0x06d1  */
    /* JADX WARN: Code duplicated, block: B:459:0x06d5  */
    /* JADX WARN: Code duplicated, block: B:461:0x06dd  */
    /* JADX WARN: Code duplicated, block: B:462:0x06e1  */
    /* JADX WARN: Code duplicated, block: B:464:0x06e9  */
    /* JADX WARN: Code duplicated, block: B:465:0x06ed  */
    /* JADX WARN: Code duplicated, block: B:467:0x06f5  */
    /* JADX WARN: Code duplicated, block: B:468:0x06f9  */
    /* JADX WARN: Code duplicated, block: B:470:0x0701  */
    /* JADX WARN: Code duplicated, block: B:471:0x0705  */
    /* JADX WARN: Code duplicated, block: B:473:0x070d  */
    /* JADX WARN: Code duplicated, block: B:474:0x0711  */
    /* JADX WARN: Code duplicated, block: B:476:0x0719  */
    /* JADX WARN: Code duplicated, block: B:477:0x071d  */
    /* JADX WARN: Code duplicated, block: B:479:0x0725  */
    /* JADX WARN: Code duplicated, block: B:480:0x0729  */
    /* JADX WARN: Code duplicated, block: B:482:0x0731  */
    /* JADX WARN: Code duplicated, block: B:483:0x0734  */
    /* JADX WARN: Code duplicated, block: B:485:0x073c  */
    /* JADX WARN: Code duplicated, block: B:486:0x073f  */
    /* JADX WARN: Code duplicated, block: B:488:0x0747  */
    /* JADX WARN: Code duplicated, block: B:489:0x074a  */
    /* JADX WARN: Code duplicated, block: B:491:0x0752  */
    /* JADX WARN: Code duplicated, block: B:492:0x0755  */
    /* JADX WARN: Code duplicated, block: B:494:0x075d  */
    /* JADX WARN: Code duplicated, block: B:495:0x0760  */
    /* JADX WARN: Code duplicated, block: B:497:0x0768  */
    /* JADX WARN: Code duplicated, block: B:498:0x076b  */
    /* JADX WARN: Code duplicated, block: B:49:0x0095 A[Catch: all -> 0x0083, TRY_LEAVE, TryCatch #0 {, blocks: (B:7:0x000f, B:9:0x0013, B:11:0x0021, B:516:0x07a4, B:46:0x008a, B:49:0x0095, B:84:0x0104, B:509:0x0790, B:517:0x07a8), top: B:522:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:500:0x0773  */
    /* JADX WARN: Code duplicated, block: B:501:0x0776  */
    /* JADX WARN: Code duplicated, block: B:503:0x077e  */
    /* JADX WARN: Code duplicated, block: B:504:0x0781  */
    /* JADX WARN: Code duplicated, block: B:506:0x0789  */
    /* JADX WARN: Code duplicated, block: B:507:0x078c  */
    /* JADX WARN: Code duplicated, block: B:509:0x0790 A[Catch: all -> 0x0083, TRY_ENTER, TRY_LEAVE, TryCatch #0 {, blocks: (B:7:0x000f, B:9:0x0013, B:11:0x0021, B:516:0x07a4, B:46:0x008a, B:49:0x0095, B:84:0x0104, B:509:0x0790, B:517:0x07a8), top: B:522:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:513:0x079a  */
    /* JADX WARN: Code duplicated, block: B:53:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:55:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:56:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:58:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:59:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:61:0x00be  */
    /* JADX WARN: Code duplicated, block: B:62:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:64:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:65:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:67:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:68:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:70:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:71:0x00de  */
    /* JADX WARN: Code duplicated, block: B:73:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:74:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:76:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:77:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:79:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:80:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:82:0x0100  */
    /* JADX WARN: Code duplicated, block: B:84:0x0104 A[Catch: all -> 0x0083, TRY_ENTER, TRY_LEAVE, TryCatch #0 {, blocks: (B:7:0x000f, B:9:0x0013, B:11:0x0021, B:516:0x07a4, B:46:0x008a, B:49:0x0095, B:84:0x0104, B:509:0x0790, B:517:0x07a8), top: B:522:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:87:0x010f  */
    /* JADX WARN: Code duplicated, block: B:89:0x0117  */
    /* JADX WARN: Code duplicated, block: B:90:0x011b  */
    /* JADX WARN: Code duplicated, block: B:92:0x0123  */
    /* JADX WARN: Code duplicated, block: B:93:0x0127  */
    /* JADX WARN: Code duplicated, block: B:95:0x012f  */
    /* JADX WARN: Code duplicated, block: B:96:0x0133  */
    /* JADX WARN: Code duplicated, block: B:98:0x013b  */
    /* JADX WARN: Code duplicated, block: B:99:0x013f  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    protected static final boolean zzaU(String str) {
        String str2;
        byte b3;
        String str3;
        byte b4;
        boolean z2 = false;
        if (str.startsWith("OMX.google")) {
            return false;
        }
        synchronized (zzaai.class) {
            if (!zzc) {
                int i3 = zzen.zza;
                byte b5 = Ascii.f52483FS;
                if (i3 <= 28) {
                    String str4 = zzen.zzb;
                    switch (str4.hashCode()) {
                        case -1339091551:
                            if (!str4.equals("dangal")) {
                                b4 = -1;
                            } else {
                                b4 = 1;
                            }
                            break;
                        case -1220081023:
                            if (!str4.equals("dangalFHD")) {
                                b4 = -1;
                            } else {
                                b4 = 3;
                            }
                            break;
                        case -1220066608:
                            if (!str4.equals("dangalUHD")) {
                                b4 = -1;
                            } else {
                                b4 = 2;
                            }
                            break;
                        case -1012436106:
                            if (!str4.equals("oneday")) {
                                b4 = -1;
                            } else {
                                b4 = 7;
                            }
                            break;
                        case -760312546:
                            if (!str4.equals("aquaman")) {
                                b4 = -1;
                            } else {
                                b4 = 0;
                            }
                            break;
                        case -64886864:
                            if (!str4.equals("magnolia")) {
                                b4 = -1;
                            } else {
                                b4 = 4;
                            }
                            break;
                        case 3415681:
                            if (!str4.equals("once")) {
                                b4 = -1;
                            } else {
                                b4 = 6;
                            }
                            break;
                        case 825323514:
                            if (!str4.equals("machuca")) {
                                b4 = -1;
                            } else {
                                b4 = 5;
                            }
                            break;
                        default:
                            b4 = -1;
                            break;
                    }
                    switch (b4) {
                        default:
                            if (i3 <= 27 || !"HWEML".equals(zzen.zzb)) {
                                str2 = zzen.zzd;
                                switch (str2.hashCode()) {
                                    case -349662828:
                                        if (!str2.equals("AFTJMST12")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 6;
                                        }
                                        break;
                                    case -321033677:
                                        if (!str2.equals("AFTKMST12")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 7;
                                        }
                                        break;
                                    case 2006354:
                                        if (!str2.equals("AFTA")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 0;
                                        }
                                        break;
                                    case 2006367:
                                        if (!str2.equals("AFTN")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 1;
                                        }
                                        break;
                                    case 2006371:
                                        if (!str2.equals("AFTR")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 2;
                                        }
                                        break;
                                    case 1785421873:
                                        if (!str2.equals("AFTEU011")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 3;
                                        }
                                        break;
                                    case 1785421876:
                                        if (!str2.equals("AFTEU014")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 4;
                                        }
                                        break;
                                    case 1798172390:
                                        if (!str2.equals("AFTSO001")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 8;
                                        }
                                        break;
                                    case 2119412532:
                                        if (!str2.equals("AFTEUFF014")) {
                                            b3 = -1;
                                        } else {
                                            b3 = 5;
                                        }
                                        break;
                                    default:
                                        b3 = -1;
                                        break;
                                }
                                switch (b3) {
                                    default:
                                        if (i3 <= 26) {
                                            str3 = zzen.zzb;
                                            switch (str3.hashCode()) {
                                                case -2144781245:
                                                    if (!str3.equals("GIONEE_SWW1609")) {
                                                        b5 = -1;
                                                    } else {
                                                        b5 = 54;
                                                    }
                                                    break;
                                                case -2144781185:
                                                    if (!str3.equals("GIONEE_SWW1627")) {
                                                        b5 = -1;
                                                    } else {
                                                        b5 = 55;
                                                    }
                                                    break;
                                                case -2144781160:
                                                    if (!str3.equals("GIONEE_SWW1631")) {
                                                        b5 = -1;
                                                    } else {
                                                        b5 = 56;
                                                    }
                                                    break;
                                                case -2097309513:
                                                    if (!str3.equals("K50a40")) {
                                                        b5 = -1;
                                                    } else {
                                                        b5 = 74;
                                                    }
                                                    break;
                                                case -2022874474:
                                                    if (!str3.equals("CP8676_I02")) {
                                                        b5 = -1;
                                                    } else {
                                                        b5 = Ascii.SYN;
                                                    }
                                                    break;
                                                case -1978993182:
                                                    if (!str3.equals("NX541J")) {
                                                        b5 = -1;
                                                    } else {
                                                        b5 = 89;
                                                    }
                                                    break;
                                                case -1978990237:
                                                    if (!str3.equals("NX573J")) {
                                                        b5 = -1;
                                                    } else {
                                                        b5 = 90;
                                                    }
                                                    break;
                                                case -1936688988:
                                                    if (!str3.equals("PGN528")) {
                                                        b5 = -1;
                                                    } else {
                                                        b5 = 101;
                                                    }
                                                    break;
                                                case -1936688066:
                                                    if (!str3.equals("PGN610")) {
                                                        b5 = -1;
                                                    } else {
                                                        b5 = 102;
                                                    }
                                                    break;
                                                case -1936688065:
                                                    if (!str3.equals("PGN611")) {
                                                        b5 = -1;
                                                    } else {
                                                        b5 = 103;
                                                    }
                                                    break;
                                                case -1931988508:
                                                    if (!str3.equals("AquaPowerM")) {
                                                        b5 = -1;
                                                    } else {
                                                        b5 = Ascii.f52480CR;
                                                    }
                                                    break;
                                                case -1885099851:
                                                    if (!str3.equals("RAIJIN")) {
                                                        b5 = -1;
                                                    } else {
                                                        b5 = 116;
                                                    }
                                                    break;
                                                case -1696512866:
                                                    if (!str3.equals("XT1663")) {
                                                        b5 = -1;
                                                    } else {
                                                        b5 = 137;
                                                    }
                                                    break;
                                                case -1680025915:
                                                    if (!str3.equals("ComioS1")) {
                                                        b5 = -1;
                                                    } else {
                                                        b5 = Ascii.NAK;
                                                    }
                                                    break;
                                                case -1615810839:
                                                    if (!str3.equals("Phantom6")) {
                                                        b5 = -1;
                                                    } else {
                                                        b5 = 104;
                                                    }
                                                    break;
                                                case -1600724499:
                                                    if (!str3.equals("pacificrim")) {
                                                        b5 = -1;
                                                    } else {
                                                        b5 = 95;
                                                    }
                                                    break;
                                                case -1554255044:
                                                    if (!str3.equals("vernee_M5")) {
                                                        b5 = -1;
                                                    } else {
                                                        b5 = 130;
                                                    }
                                                    break;
                                                case -1481772737:
                                                    if (!str3.equals("panell_dl")) {
                                                        b5 = -1;
                                                    } else {
                                                        b5 = 97;
                                                    }
                                                    break;
                                                case -1481772730:
                                                    if (!str3.equals("panell_ds")) {
                                                        b5 = -1;
                                                    } else {
                                                        b5 = 98;
                                                    }
                                                    break;
                                                case -1481772729:
                                                    if (!str3.equals("panell_dt")) {
                                                        b5 = -1;
                                                    } else {
                                                        b5 = 99;
                                                    }
                                                    break;
                                                case -1320080169:
                                                    if (!str3.equals("GiONEE_GBL7319")) {
                                                        b5 = -1;
                                                    } else {
                                                        b5 = 52;
                                                    }
                                                    break;
                                                case -1217592143:
                                                    if (!str3.equals("BRAVIA_ATV2")) {
                                                        b5 = -1;
                                                    } else {
                                                        b5 = Ascii.DC2;
                                                    }
                                                    break;
                                                case -1180384755:
                                                    if (!str3.equals("iris60")) {
                                                        b5 = -1;
                                                    } else {
                                                        b5 = 70;
                                                    }
                                                    break;
                                                case -1139198265:
                                                    if (!str3.equals("Slate_Pro")) {
                                                        b5 = -1;
                                                    } else {
                                                        b5 = 118;
                                                    }
                                                    break;
                                                case -1052835013:
                                                    if (!str3.equals("namath")) {
                                                        b5 = -1;
                                                    } else {
                                                        b5 = 87;
                                                    }
                                                    break;
                                                case -993250464:
                                                    if (!str3.equals("A10-70F")) {
                                                        b5 = -1;
                                                    } else {
                                                        b5 = 5;
                                                    }
                                                    break;
                                                case -993250458:
                                                    if (!str3.equals("A10-70L")) {
                                                        b5 = -1;
                                                    } else {
                                                        b5 = 6;
                                                    }
                                                    break;
                                                case -965403638:
                                                    if (!str3.equals("s905x018")) {
                                                        b5 = -1;
                                                    } else {
                                                        b5 = 120;
                                                    }
                                                    break;
                                                case -958336948:
                                                    if (!str3.equals("ELUGA_Ray_X")) {
                                                        b5 = -1;
                                                    } else {
                                                        b5 = 34;
                                                    }
                                                    break;
                                                case -879245230:
                                                    if (!str3.equals("tcl_eu")) {
                                                        b5 = -1;
                                                    } else {
                                                        b5 = 126;
                                                    }
                                                    break;
                                                case -842500323:
                                                    if (!str3.equals("nicklaus_f")) {
                                                        b5 = -1;
                                                    } else {
                                                        b5 = 88;
                                                    }
                                                    break;
                                                case -821392978:
                                                    if (!str3.equals("A7000-a")) {
                                                        b5 = -1;
                                                    } else {
                                                        b5 = 9;
                                                    }
                                                    break;
                                                case -797483286:
                                                    if (!str3.equals("SVP-DTV15")) {
                                                        b5 = -1;
                                                    } else {
                                                        b5 = 119;
                                                    }
                                                    break;
                                                case -794946968:
                                                    if (!str3.equals("watson")) {
                                                        b5 = -1;
                                                    } else {
                                                        b5 = 131;
                                                    }
                                                    break;
                                                case -788334647:
                                                    if (!str3.equals("whyred")) {
                                                        b5 = -1;
                                                    } else {
                                                        b5 = 132;
                                                    }
                                                    break;
                                                case -782144577:
                                                    if (!str3.equals("OnePlus5T")) {
                                                        b5 = -1;
                                                    } else {
                                                        b5 = 91;
                                                    }
                                                    break;
                                                case -575125681:
                                                    if (!str3.equals("GiONEE_CBL7513")) {
                                                        b5 = -1;
                                                    } else {
                                                        b5 = 51;
                                                    }
                                                    break;
                                                case -521118391:
                                                    if (!str3.equals("GIONEE_GBL7360")) {
                                                        b5 = -1;
                                                    } else {
                                                        b5 = 53;
                                                    }
                                                    break;
                                                case -430914369:
                                                    if (!str3.equals("Pixi4-7_3G")) {
                                                        b5 = -1;
                                                    } else {
                                                        b5 = 105;
                                                    }
                                                    break;
                                                case -290434366:
                                                    if (!str3.equals("taido_row")) {
                                                        b5 = -1;
                                                    } else {
                                                        b5 = 121;
                                                    }
                                                    break;
                                                case -282781963:
                                                    if (!str3.equals("BLACK-1X")) {
                                                        b5 = -1;
                                                    } else {
                                                        b5 = 17;
                                                    }
                                                    break;
                                                case -277133239:
                                                    if (!str3.equals("Z12_PRO")) {
                                                        b5 = -1;
                                                    } else {
                                                        b5 = 138;
                                                    }
                                                    break;
                                                case -173639913:
                                                    if (!str3.equals("ELUGA_A3_Pro")) {
                                                        b5 = -1;
                                                    } else {
                                                        b5 = Ascii.f52492US;
                                                    }
                                                    break;
                                                case -56598463:
                                                    if (!str3.equals("woods_fn")) {
                                                        b5 = -1;
                                                    } else {
                                                        b5 = 134;
                                                    }
                                                    break;
                                                case 2126:
                                                    if (!str3.equals("C1")) {
                                                        b5 = -1;
                                                    } else {
                                                        b5 = Ascii.DC4;
                                                    }
                                                    break;
                                                case 2564:
                                                    if (!str3.equals("Q5")) {
                                                        b5 = -1;
                                                    } else {
                                                        b5 = 113;
                                                    }
                                                    break;
                                                case 2715:
                                                    if (!str3.equals("V1")) {
                                                        b5 = -1;
                                                    } else {
                                                        b5 = Ascii.DEL;
                                                    }
                                                    break;
                                                case 2719:
                                                    if (!str3.equals("V5")) {
                                                        b5 = -1;
                                                    } else {
                                                        b5 = 129;
                                                    }
                                                    break;
                                                case 3091:
                                                    if (!str3.equals("b5")) {
                                                        b5 = -1;
                                                    } else {
                                                        b5 = Ascii.DLE;
                                                    }
                                                    break;
                                                case 3483:
                                                    if (!str3.equals("mh")) {
                                                        b5 = -1;
                                                    } else {
                                                        b5 = 84;
                                                    }
                                                    break;
                                                case 73405:
                                                    if (!str3.equals("JGZ")) {
                                                        b5 = -1;
                                                    } else {
                                                        b5 = 73;
                                                    }
                                                    break;
                                                case 75537:
                                                    if (!str3.equals("M04")) {
                                                        b5 = -1;
                                                    } else {
                                                        b5 = 79;
                                                    }
                                                    break;
                                                case 75739:
                                                    if (!str3.equals("M5c")) {
                                                        b5 = -1;
                                                    } else {
                                                        b5 = 80;
                                                    }
                                                    break;
                                                case 76779:
                                                    if (!str3.equals("MX6")) {
                                                        b5 = -1;
                                                    } else {
                                                        b5 = 86;
                                                    }
                                                    break;
                                                case 78669:
                                                    if (!str3.equals("P85")) {
                                                        b5 = -1;
                                                    } else {
                                                        b5 = 94;
                                                    }
                                                    break;
                                                case 79305:
                                                    if (!str3.equals("PLE")) {
                                                        b5 = -1;
                                                    } else {
                                                        b5 = 107;
                                                    }
                                                    break;
                                                case 80618:
                                                    if (!str3.equals("QX1")) {
                                                        b5 = -1;
                                                    } else {
                                                        b5 = 115;
                                                    }
                                                    break;
                                                case 88274:
                                                    if (!str3.equals("Z80")) {
                                                        b5 = -1;
                                                    } else {
                                                        b5 = 139;
                                                    }
                                                    break;
                                                case 98846:
                                                    if (!str3.equals("cv1")) {
                                                        b5 = -1;
                                                    } else {
                                                        b5 = Ascii.SUB;
                                                    }
                                                    break;
                                                case 98848:
                                                    if (!str3.equals("cv3")) {
                                                        b5 = -1;
                                                    } else {
                                                        b5 = Ascii.ESC;
                                                    }
                                                    break;
                                                case 99329:
                                                    if (!str3.equals("deb")) {
                                                        b5 = -1;
                                                    }
                                                    break;
                                                case 101481:
                                                    if (!str3.equals("flo")) {
                                                        b5 = -1;
                                                    } else {
                                                        b5 = 49;
                                                    }
                                                    break;
                                                case 1513190:
                                                    if (!str3.equals("1601")) {
                                                        b5 = -1;
                                                    } else {
                                                        b5 = 0;
                                                    }
                                                    break;
                                                case 1514184:
                                                    if (!str3.equals("1713")) {
                                                        b5 = -1;
                                                    } else {
                                                        b5 = 1;
                                                    }
                                                    break;
                                                case 1514185:
                                                    if (!str3.equals("1714")) {
                                                        b5 = -1;
                                                    } else {
                                                        b5 = 2;
                                                    }
                                                    break;
                                                case 2133089:
                                                    if (!str3.equals("F01H")) {
                                                        b5 = -1;
                                                    } else {
                                                        b5 = 36;
                                                    }
                                                    break;
                                                case 2133091:
                                                    if (!str3.equals("F01J")) {
                                                        b5 = -1;
                                                    } else {
                                                        b5 = 37;
                                                    }
                                                    break;
                                                case 2133120:
                                                    if (!str3.equals("F02H")) {
                                                        b5 = -1;
                                                    } else {
                                                        b5 = 38;
                                                    }
                                                    break;
                                                case 2133151:
                                                    if (!str3.equals("F03H")) {
                                                        b5 = -1;
                                                    } else {
                                                        b5 = 39;
                                                    }
                                                    break;
                                                case 2133182:
                                                    if (!str3.equals("F04H")) {
                                                        b5 = -1;
                                                    } else {
                                                        b5 = 40;
                                                    }
                                                    break;
                                                case 2133184:
                                                    if (!str3.equals("F04J")) {
                                                        b5 = -1;
                                                    } else {
                                                        b5 = 41;
                                                    }
                                                    break;
                                                case 2436959:
                                                    if (!str3.equals("P681")) {
                                                        b5 = -1;
                                                    } else {
                                                        b5 = 93;
                                                    }
                                                    break;
                                                case 2463773:
                                                    if (!str3.equals("Q350")) {
                                                        b5 = -1;
                                                    } else {
                                                        b5 = 109;
                                                    }
                                                    break;
                                                case 2464648:
                                                    if (!str3.equals("Q427")) {
                                                        b5 = -1;
                                                    } else {
                                                        b5 = 111;
                                                    }
                                                    break;
                                                case 2689555:
                                                    if (!str3.equals("XE2X")) {
                                                        b5 = -1;
                                                    } else {
                                                        b5 = 136;
                                                    }
                                                    break;
                                                case 3154429:
                                                    if (!str3.equals("fugu")) {
                                                        b5 = -1;
                                                    } else {
                                                        b5 = 50;
                                                    }
                                                    break;
                                                case 3284551:
                                                    if (!str3.equals("kate")) {
                                                        b5 = -1;
                                                    } else {
                                                        b5 = 75;
                                                    }
                                                    break;
                                                case 3351335:
                                                    if (!str3.equals("mido")) {
                                                        b5 = -1;
                                                    } else {
                                                        b5 = 85;
                                                    }
                                                    break;
                                                case 3386211:
                                                    if (!str3.equals("p212")) {
                                                        b5 = -1;
                                                    } else {
                                                        b5 = 92;
                                                    }
                                                    break;
                                                case 41325051:
                                                    if (!str3.equals("MEIZU_M5")) {
                                                        b5 = -1;
                                                    } else {
                                                        b5 = 83;
                                                    }
                                                    break;
                                                case 51349633:
                                                    if (!str3.equals("601LV")) {
                                                        b5 = -1;
                                                    } else {
                                                        b5 = 3;
                                                    }
                                                    break;
                                                case 51350594:
                                                    if (!str3.equals("602LV")) {
                                                        b5 = -1;
                                                    } else {
                                                        b5 = 4;
                                                    }
                                                    break;
                                                case 55178625:
                                                    if (!str3.equals("Aura_Note_2")) {
                                                        b5 = -1;
                                                    } else {
                                                        b5 = Ascii.f52489SI;
                                                    }
                                                    break;
                                                case 61542055:
                                                    if (!str3.equals("A1601")) {
                                                        b5 = -1;
                                                    } else {
                                                        b5 = 7;
                                                    }
                                                    break;
                                                case 65355429:
                                                    if (!str3.equals("E5643")) {
                                                        b5 = -1;
                                                    } else {
                                                        b5 = Ascii.f52488RS;
                                                    }
                                                    break;
                                                case 66214468:
                                                    if (!str3.equals("F3111")) {
                                                        b5 = -1;
                                                    } else {
                                                        b5 = 42;
                                                    }
                                                    break;
                                                case 66214470:
                                                    if (!str3.equals("F3113")) {
                                                        b5 = -1;
                                                    } else {
                                                        b5 = 43;
                                                    }
                                                    break;
                                                case 66214473:
                                                    if (!str3.equals("F3116")) {
                                                        b5 = -1;
                                                    } else {
                                                        b5 = 44;
                                                    }
                                                    break;
                                                case 66215429:
                                                    if (!str3.equals("F3211")) {
                                                        b5 = -1;
                                                    } else {
                                                        b5 = 45;
                                                    }
                                                    break;
                                                case 66215431:
                                                    if (!str3.equals("F3213")) {
                                                        b5 = -1;
                                                    } else {
                                                        b5 = 46;
                                                    }
                                                    break;
                                                case 66215433:
                                                    if (!str3.equals("F3215")) {
                                                        b5 = -1;
                                                    } else {
                                                        b5 = 47;
                                                    }
                                                    break;
                                                case 66216390:
                                                    if (!str3.equals("F3311")) {
                                                        b5 = -1;
                                                    } else {
                                                        b5 = 48;
                                                    }
                                                    break;
                                                case 76402249:
                                                    if (!str3.equals("PRO7S")) {
                                                        b5 = -1;
                                                    } else {
                                                        b5 = 108;
                                                    }
                                                    break;
                                                case 76404105:
                                                    if (!str3.equals("Q4260")) {
                                                        b5 = -1;
                                                    } else {
                                                        b5 = 110;
                                                    }
                                                    break;
                                                case 76404911:
                                                    if (!str3.equals("Q4310")) {
                                                        b5 = -1;
                                                    } else {
                                                        b5 = 112;
                                                    }
                                                    break;
                                                case 80963634:
                                                    if (!str3.equals("V23GB")) {
                                                        b5 = -1;
                                                    } else {
                                                        b5 = 128;
                                                    }
                                                    break;
                                                case 82882791:
                                                    if (!str3.equals("X3_HK")) {
                                                        b5 = -1;
                                                    } else {
                                                        b5 = 135;
                                                    }
                                                    break;
                                                case 98715550:
                                                    if (!str3.equals("i9031")) {
                                                        b5 = -1;
                                                    } else {
                                                        b5 = 67;
                                                    }
                                                    break;
                                                case 101370885:
                                                    if (!str3.equals("l5460")) {
                                                        b5 = -1;
                                                    } else {
                                                        b5 = 76;
                                                    }
                                                    break;
                                                case 102844228:
                                                    if (!str3.equals("le_x6")) {
                                                        b5 = -1;
                                                    } else {
                                                        b5 = 77;
                                                    }
                                                    break;
                                                case 165221241:
                                                    if (!str3.equals("A2016a40")) {
                                                        b5 = -1;
                                                    } else {
                                                        b5 = 8;
                                                    }
                                                    break;
                                                case 182191441:
                                                    if (!str3.equals("CPY83_I00")) {
                                                        b5 = -1;
                                                    } else {
                                                        b5 = Ascii.f52481EM;
                                                    }
                                                    break;
                                                case 245388979:
                                                    if (!str3.equals("marino_f")) {
                                                        b5 = -1;
                                                    } else {
                                                        b5 = 82;
                                                    }
                                                    break;
                                                case 287431619:
                                                    if (!str3.equals("griffin")) {
                                                        b5 = -1;
                                                    } else {
                                                        b5 = 60;
                                                    }
                                                    break;
                                                case 307593612:
                                                    if (!str3.equals("A7010a48")) {
                                                        b5 = -1;
                                                    } else {
                                                        b5 = Ascii.f52493VT;
                                                    }
                                                    break;
                                                case 308517133:
                                                    if (!str3.equals("A7020a48")) {
                                                        b5 = -1;
                                                    } else {
                                                        b5 = Ascii.f52482FF;
                                                    }
                                                    break;
                                                case 316215098:
                                                    if (!str3.equals("TB3-730F")) {
                                                        b5 = -1;
                                                    } else {
                                                        b5 = 122;
                                                    }
                                                    break;
                                                case 316215116:
                                                    if (!str3.equals("TB3-730X")) {
                                                        b5 = -1;
                                                    } else {
                                                        b5 = 123;
                                                    }
                                                    break;
                                                case 316246811:
                                                    if (!str3.equals("TB3-850F")) {
                                                        b5 = -1;
                                                    } else {
                                                        b5 = 124;
                                                    }
                                                    break;
                                                case 316246818:
                                                    if (!str3.equals("TB3-850M")) {
                                                        b5 = -1;
                                                    } else {
                                                        b5 = 125;
                                                    }
                                                    break;
                                                case 407160593:
                                                    if (!str3.equals("Pixi5-10_4G")) {
                                                        b5 = -1;
                                                    } else {
                                                        b5 = 106;
                                                    }
                                                    break;
                                                case 507412548:
                                                    if (!str3.equals("QM16XE_U")) {
                                                        b5 = -1;
                                                    } else {
                                                        b5 = 114;
                                                    }
                                                    break;
                                                case 793982701:
                                                    if (!str3.equals("GIONEE_WBL5708")) {
                                                        b5 = -1;
                                                    } else {
                                                        b5 = 57;
                                                    }
                                                    break;
                                                case 794038622:
                                                    if (!str3.equals("GIONEE_WBL7365")) {
                                                        b5 = -1;
                                                    } else {
                                                        b5 = 58;
                                                    }
                                                    break;
                                                case 794040393:
                                                    if (!str3.equals("GIONEE_WBL7519")) {
                                                        b5 = -1;
                                                    } else {
                                                        b5 = 59;
                                                    }
                                                    break;
                                                case 835649806:
                                                    if (!str3.equals("manning")) {
                                                        b5 = -1;
                                                    } else {
                                                        b5 = 81;
                                                    }
                                                    break;
                                                case 917340916:
                                                    if (!str3.equals("A7000plus")) {
                                                        b5 = -1;
                                                    } else {
                                                        b5 = 10;
                                                    }
                                                    break;
                                                case 958008161:
                                                    if (!str3.equals("j2xlteins")) {
                                                        b5 = -1;
                                                    } else {
                                                        b5 = 72;
                                                    }
                                                    break;
                                                case 1060579533:
                                                    if (!str3.equals("panell_d")) {
                                                        b5 = -1;
                                                    } else {
                                                        b5 = 96;
                                                    }
                                                    break;
                                                case 1150207623:
                                                    if (!str3.equals("LS-5017")) {
                                                        b5 = -1;
                                                    } else {
                                                        b5 = 78;
                                                    }
                                                    break;
                                                case 1176899427:
                                                    if (!str3.equals("itel_S41")) {
                                                        b5 = -1;
                                                    } else {
                                                        b5 = 71;
                                                    }
                                                    break;
                                                case 1280332038:
                                                    if (!str3.equals("hwALE-H")) {
                                                        b5 = -1;
                                                    } else {
                                                        b5 = 62;
                                                    }
                                                    break;
                                                case 1306947716:
                                                    if (!str3.equals("EverStar_S")) {
                                                        b5 = -1;
                                                    } else {
                                                        b5 = 35;
                                                    }
                                                    break;
                                                case 1349174697:
                                                    if (!str3.equals("htc_e56ml_dtul")) {
                                                        b5 = -1;
                                                    } else {
                                                        b5 = 61;
                                                    }
                                                    break;
                                                case 1522194893:
                                                    if (!str3.equals("woods_f")) {
                                                        b5 = -1;
                                                    } else {
                                                        b5 = 133;
                                                    }
                                                    break;
                                                case 1691543273:
                                                    if (!str3.equals("CPH1609")) {
                                                        b5 = -1;
                                                    } else {
                                                        b5 = Ascii.ETB;
                                                    }
                                                    break;
                                                case 1691544261:
                                                    if (!str3.equals("CPH1715")) {
                                                        b5 = -1;
                                                    } else {
                                                        b5 = Ascii.CAN;
                                                    }
                                                    break;
                                                case 1709443163:
                                                    if (!str3.equals("iball8735_9806")) {
                                                        b5 = -1;
                                                    } else {
                                                        b5 = 68;
                                                    }
                                                    break;
                                                case 1865889110:
                                                    if (!str3.equals("santoni")) {
                                                        b5 = -1;
                                                    } else {
                                                        b5 = 117;
                                                    }
                                                    break;
                                                case 1906253259:
                                                    if (!str3.equals("PB2-670M")) {
                                                        b5 = -1;
                                                    } else {
                                                        b5 = 100;
                                                    }
                                                    break;
                                                case 1977196784:
                                                    if (!str3.equals("Infinix-X572")) {
                                                        b5 = -1;
                                                    } else {
                                                        b5 = 69;
                                                    }
                                                    break;
                                                case 2006372676:
                                                    if (!str3.equals("BRAVIA_ATV3_4K")) {
                                                        b5 = -1;
                                                    } else {
                                                        b5 = 19;
                                                    }
                                                    break;
                                                case 2019281702:
                                                    if (!str3.equals("DM-01K")) {
                                                        b5 = -1;
                                                    } else {
                                                        b5 = Ascii.f52484GS;
                                                    }
                                                    break;
                                                case 2029784656:
                                                    if (!str3.equals("HWBLN-H")) {
                                                        b5 = -1;
                                                    } else {
                                                        b5 = Utf8.REPLACEMENT_BYTE;
                                                    }
                                                    break;
                                                case 2030379515:
                                                    if (!str3.equals("HWCAM-H")) {
                                                        b5 = -1;
                                                    } else {
                                                        b5 = 64;
                                                    }
                                                    break;
                                                case 2033393791:
                                                    if (!str3.equals("ASUS_X00AD_2")) {
                                                        b5 = -1;
                                                    } else {
                                                        b5 = Ascii.f52490SO;
                                                    }
                                                    break;
                                                case 2047190025:
                                                    if (!str3.equals("ELUGA_Note")) {
                                                        b5 = -1;
                                                    } else {
                                                        b5 = 32;
                                                    }
                                                    break;
                                                case 2047252157:
                                                    if (!str3.equals("ELUGA_Prim")) {
                                                        b5 = -1;
                                                    } else {
                                                        b5 = 33;
                                                    }
                                                    break;
                                                case 2048319463:
                                                    if (!str3.equals("HWVNS-H")) {
                                                        b5 = -1;
                                                    } else {
                                                        b5 = 65;
                                                    }
                                                    break;
                                                case 2048855701:
                                                    if (!str3.equals("HWWAS-H")) {
                                                        b5 = -1;
                                                    } else {
                                                        b5 = 66;
                                                    }
                                                    break;
                                                default:
                                                    b5 = -1;
                                                    break;
                                            }
                                            switch (b5) {
                                                default:
                                                    if (str2.hashCode() == -594534941 && str2.equals("JSN-L21")) {
                                                    }
                                                case 0:
                                                case 1:
                                                case 2:
                                                case 3:
                                                case 4:
                                                case 5:
                                                case 6:
                                                case 7:
                                                case 8:
                                                case 9:
                                                case 10:
                                                case 11:
                                                case 12:
                                                case 13:
                                                case 14:
                                                case 15:
                                                case 16:
                                                case 17:
                                                case 18:
                                                case 19:
                                                case 20:
                                                case 21:
                                                case 22:
                                                case 23:
                                                case 24:
                                                case 25:
                                                case 26:
                                                case 27:
                                                case Service.MONITORING_FIELD_NUMBER /* 28 */:
                                                case 29:
                                                case 30:
                                                case DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER /* 31 */:
                                                case 32:
                                                case 33:
                                                case DescriptorProtos.MethodOptions.IDEMPOTENCY_LEVEL_FIELD_NUMBER /* 34 */:
                                                case C24020c9.f164483J /* 35 */:
                                                case 36:
                                                case 37:
                                                case C24020c9.f164484K /* 38 */:
                                                case DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER /* 39 */:
                                                case 40:
                                                case 41:
                                                case 42:
                                                case 43:
                                                case 44:
                                                case 45:
                                                case 46:
                                                case 47:
                                                case 48:
                                                case 49:
                                                case 50:
                                                case IronSourceConstants.SET_META_DATA_AFTER_INIT /* 51 */:
                                                case IronSourceConstants.SET_USER_ID /* 52 */:
                                                case IronSourceConstants.SET_WATERFALL_CONFIGURATION /* 53 */:
                                                case IronSourceConstants.REGISTER_TRIGGER /* 54 */:
                                                case IronSourceConstants.REGISTER_TRIGGER_SUCCESS /* 55 */:
                                                case IronSourceConstants.REGISTER_TRIGGER_FAIL /* 56 */:
                                                case IronSourceConstants.SET_NETWORK_DATA /* 57 */:
                                                case 58:
                                                case 59:
                                                case C13864o6.f102389f /* 60 */:
                                                case 61:
                                                case IronSourceConstants.RETRY_LIMIT /* 62 */:
                                                case 63:
                                                case 64:
                                                case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
                                                case 66:
                                                case 67:
                                                case 68:
                                                case 69:
                                                case IronSourceConstants.TEST_SUITE_LAUNCH_TS /* 70 */:
                                                case IronSourceConstants.TEST_SUITE_OPENED_SUCCESSFULLY /* 71 */:
                                                case IronSourceConstants.TEST_SUITE_FAILED_TO_OPEN /* 72 */:
                                                case IronSourceConstants.TEST_SUITE_WEB_CONTROLLER_OPEN_SUCCESSFULLY /* 73 */:
                                                case IronSourceConstants.TEST_SUITE_WEB_CONTROLLER_FAILED_TO_LOAD /* 74 */:
                                                case 75:
                                                case 76:
                                                case 77:
                                                case 78:
                                                case 79:
                                                case 80:
                                                case IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_INITIALIZED_SUCCESSFULLY_EVENT /* 81 */:
                                                case IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_WAS_ALREADY_INITIALIZED_EVENT /* 82 */:
                                                case IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_FAILED_TO_INITIALIZE_EVENT /* 83 */:
                                                case IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_NOT_EXIST /* 84 */:
                                                case 85:
                                                case 86:
                                                case 87:
                                                case 88:
                                                case TsExtractor.TS_STREAM_TYPE_DVBSUBS /* 89 */:
                                                case 90:
                                                case 91:
                                                case 92:
                                                case 93:
                                                case 94:
                                                case 95:
                                                case 96:
                                                case 97:
                                                case 98:
                                                case 99:
                                                case 100:
                                                case 101:
                                                case 102:
                                                case InterfaceC13347c3.d.b.INSTANCE_AUCTION_RESPONSE_SUCCESS /* 103 */:
                                                case 104:
                                                case 105:
                                                case 106:
                                                case 107:
                                                case 108:
                                                case InterfaceC13347c3.d.b.INSTANCE_SUCCESSFUL_RECOVERY_ERROR /* 109 */:
                                                case InterfaceC13347c3.d.b.INSTANCE_LOAD_FAILED_INIT_IN_PROGRESS /* 110 */:
                                                case InterfaceC13347c3.d.b.INSTANCE_AUCTION_RESPONSE_WATERFALL /* 111 */:
                                                case InterfaceC13347c3.d.b.INSTANCE_DESTROYED /* 112 */:
                                                case 113:
                                                case IronSourceConstants.FIRST_INSTANCE_RESULT /* 114 */:
                                                case BuildConfig.API_LEVEL /* 115 */:
                                                case 116:
                                                case 117:
                                                case 118:
                                                case 119:
                                                case 120:
                                                case 121:
                                                case 122:
                                                case 123:
                                                case MetadataChangeSet.CUSTOM_PROPERTY_SIZE_LIMIT_BYTES /* 124 */:
                                                case 125:
                                                case WebSocketProtocol.PAYLOAD_SHORT /* 126 */:
                                                case 127:
                                                case 128:
                                                case TsExtractor.TS_STREAM_TYPE_AC3 /* 129 */:
                                                case TsExtractor.TS_STREAM_TYPE_HDMV_DTS /* 130 */:
                                                case 131:
                                                case 132:
                                                case 133:
                                                case TsExtractor.TS_STREAM_TYPE_SPLICE_INFO /* 134 */:
                                                case TsExtractor.TS_STREAM_TYPE_E_AC3 /* 135 */:
                                                case 136:
                                                case 137:
                                                case TsExtractor.TS_STREAM_TYPE_DTS /* 138 */:
                                                case 139:
                                                    z2 = true;
                                                    break;
                                            }
                                        }
                                    case 0:
                                    case 1:
                                    case 2:
                                    case 3:
                                    case 4:
                                    case 5:
                                    case 6:
                                    case 7:
                                    case 8:
                                        z2 = true;
                                        break;
                                }
                            }
                        case 0:
                        case 1:
                        case 2:
                        case 3:
                        case 4:
                        case 5:
                        case 6:
                        case 7:
                            z2 = true;
                            break;
                    }
                } else if (i3 <= 27) {
                    str2 = zzen.zzd;
                    switch (str2.hashCode()) {
                        case -349662828:
                            if (!str2.equals("AFTJMST12")) {
                                b3 = -1;
                            } else {
                                b3 = 6;
                            }
                            break;
                        case -321033677:
                            if (!str2.equals("AFTKMST12")) {
                                b3 = -1;
                            } else {
                                b3 = 7;
                            }
                            break;
                        case 2006354:
                            if (!str2.equals("AFTA")) {
                                b3 = -1;
                            } else {
                                b3 = 0;
                            }
                            break;
                        case 2006367:
                            if (!str2.equals("AFTN")) {
                                b3 = -1;
                            } else {
                                b3 = 1;
                            }
                            break;
                        case 2006371:
                            if (!str2.equals("AFTR")) {
                                b3 = -1;
                            } else {
                                b3 = 2;
                            }
                            break;
                        case 1785421873:
                            if (!str2.equals("AFTEU011")) {
                                b3 = -1;
                            } else {
                                b3 = 3;
                            }
                            break;
                        case 1785421876:
                            if (!str2.equals("AFTEU014")) {
                                b3 = -1;
                            } else {
                                b3 = 4;
                            }
                            break;
                        case 1798172390:
                            if (!str2.equals("AFTSO001")) {
                                b3 = -1;
                            } else {
                                b3 = 8;
                            }
                            break;
                        case 2119412532:
                            if (!str2.equals("AFTEUFF014")) {
                                b3 = -1;
                            } else {
                                b3 = 5;
                            }
                            break;
                        default:
                            b3 = -1;
                            break;
                    }
                    switch (b3) {
                        default:
                            if (i3 <= 26) {
                                str3 = zzen.zzb;
                                switch (str3.hashCode()) {
                                    case -2144781245:
                                        if (!str3.equals("GIONEE_SWW1609")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 54;
                                        }
                                        break;
                                    case -2144781185:
                                        if (!str3.equals("GIONEE_SWW1627")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 55;
                                        }
                                        break;
                                    case -2144781160:
                                        if (!str3.equals("GIONEE_SWW1631")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 56;
                                        }
                                        break;
                                    case -2097309513:
                                        if (!str3.equals("K50a40")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 74;
                                        }
                                        break;
                                    case -2022874474:
                                        if (!str3.equals("CP8676_I02")) {
                                            b5 = -1;
                                        } else {
                                            b5 = Ascii.SYN;
                                        }
                                        break;
                                    case -1978993182:
                                        if (!str3.equals("NX541J")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 89;
                                        }
                                        break;
                                    case -1978990237:
                                        if (!str3.equals("NX573J")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 90;
                                        }
                                        break;
                                    case -1936688988:
                                        if (!str3.equals("PGN528")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 101;
                                        }
                                        break;
                                    case -1936688066:
                                        if (!str3.equals("PGN610")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 102;
                                        }
                                        break;
                                    case -1936688065:
                                        if (!str3.equals("PGN611")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 103;
                                        }
                                        break;
                                    case -1931988508:
                                        if (!str3.equals("AquaPowerM")) {
                                            b5 = -1;
                                        } else {
                                            b5 = Ascii.f52480CR;
                                        }
                                        break;
                                    case -1885099851:
                                        if (!str3.equals("RAIJIN")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 116;
                                        }
                                        break;
                                    case -1696512866:
                                        if (!str3.equals("XT1663")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 137;
                                        }
                                        break;
                                    case -1680025915:
                                        if (!str3.equals("ComioS1")) {
                                            b5 = -1;
                                        } else {
                                            b5 = Ascii.NAK;
                                        }
                                        break;
                                    case -1615810839:
                                        if (!str3.equals("Phantom6")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 104;
                                        }
                                        break;
                                    case -1600724499:
                                        if (!str3.equals("pacificrim")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 95;
                                        }
                                        break;
                                    case -1554255044:
                                        if (!str3.equals("vernee_M5")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 130;
                                        }
                                        break;
                                    case -1481772737:
                                        if (!str3.equals("panell_dl")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 97;
                                        }
                                        break;
                                    case -1481772730:
                                        if (!str3.equals("panell_ds")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 98;
                                        }
                                        break;
                                    case -1481772729:
                                        if (!str3.equals("panell_dt")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 99;
                                        }
                                        break;
                                    case -1320080169:
                                        if (!str3.equals("GiONEE_GBL7319")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 52;
                                        }
                                        break;
                                    case -1217592143:
                                        if (!str3.equals("BRAVIA_ATV2")) {
                                            b5 = -1;
                                        } else {
                                            b5 = Ascii.DC2;
                                        }
                                        break;
                                    case -1180384755:
                                        if (!str3.equals("iris60")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 70;
                                        }
                                        break;
                                    case -1139198265:
                                        if (!str3.equals("Slate_Pro")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 118;
                                        }
                                        break;
                                    case -1052835013:
                                        if (!str3.equals("namath")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 87;
                                        }
                                        break;
                                    case -993250464:
                                        if (!str3.equals("A10-70F")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 5;
                                        }
                                        break;
                                    case -993250458:
                                        if (!str3.equals("A10-70L")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 6;
                                        }
                                        break;
                                    case -965403638:
                                        if (!str3.equals("s905x018")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 120;
                                        }
                                        break;
                                    case -958336948:
                                        if (!str3.equals("ELUGA_Ray_X")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 34;
                                        }
                                        break;
                                    case -879245230:
                                        if (!str3.equals("tcl_eu")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 126;
                                        }
                                        break;
                                    case -842500323:
                                        if (!str3.equals("nicklaus_f")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 88;
                                        }
                                        break;
                                    case -821392978:
                                        if (!str3.equals("A7000-a")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 9;
                                        }
                                        break;
                                    case -797483286:
                                        if (!str3.equals("SVP-DTV15")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 119;
                                        }
                                        break;
                                    case -794946968:
                                        if (!str3.equals("watson")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 131;
                                        }
                                        break;
                                    case -788334647:
                                        if (!str3.equals("whyred")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 132;
                                        }
                                        break;
                                    case -782144577:
                                        if (!str3.equals("OnePlus5T")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 91;
                                        }
                                        break;
                                    case -575125681:
                                        if (!str3.equals("GiONEE_CBL7513")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 51;
                                        }
                                        break;
                                    case -521118391:
                                        if (!str3.equals("GIONEE_GBL7360")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 53;
                                        }
                                        break;
                                    case -430914369:
                                        if (!str3.equals("Pixi4-7_3G")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 105;
                                        }
                                        break;
                                    case -290434366:
                                        if (!str3.equals("taido_row")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 121;
                                        }
                                        break;
                                    case -282781963:
                                        if (!str3.equals("BLACK-1X")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 17;
                                        }
                                        break;
                                    case -277133239:
                                        if (!str3.equals("Z12_PRO")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 138;
                                        }
                                        break;
                                    case -173639913:
                                        if (!str3.equals("ELUGA_A3_Pro")) {
                                            b5 = -1;
                                        } else {
                                            b5 = Ascii.f52492US;
                                        }
                                        break;
                                    case -56598463:
                                        if (!str3.equals("woods_fn")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 134;
                                        }
                                        break;
                                    case 2126:
                                        if (!str3.equals("C1")) {
                                            b5 = -1;
                                        } else {
                                            b5 = Ascii.DC4;
                                        }
                                        break;
                                    case 2564:
                                        if (!str3.equals("Q5")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 113;
                                        }
                                        break;
                                    case 2715:
                                        if (!str3.equals("V1")) {
                                            b5 = -1;
                                        } else {
                                            b5 = Ascii.DEL;
                                        }
                                        break;
                                    case 2719:
                                        if (!str3.equals("V5")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 129;
                                        }
                                        break;
                                    case 3091:
                                        if (!str3.equals("b5")) {
                                            b5 = -1;
                                        } else {
                                            b5 = Ascii.DLE;
                                        }
                                        break;
                                    case 3483:
                                        if (!str3.equals("mh")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 84;
                                        }
                                        break;
                                    case 73405:
                                        if (!str3.equals("JGZ")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 73;
                                        }
                                        break;
                                    case 75537:
                                        if (!str3.equals("M04")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 79;
                                        }
                                        break;
                                    case 75739:
                                        if (!str3.equals("M5c")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 80;
                                        }
                                        break;
                                    case 76779:
                                        if (!str3.equals("MX6")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 86;
                                        }
                                        break;
                                    case 78669:
                                        if (!str3.equals("P85")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 94;
                                        }
                                        break;
                                    case 79305:
                                        if (!str3.equals("PLE")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 107;
                                        }
                                        break;
                                    case 80618:
                                        if (!str3.equals("QX1")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 115;
                                        }
                                        break;
                                    case 88274:
                                        if (!str3.equals("Z80")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 139;
                                        }
                                        break;
                                    case 98846:
                                        if (!str3.equals("cv1")) {
                                            b5 = -1;
                                        } else {
                                            b5 = Ascii.SUB;
                                        }
                                        break;
                                    case 98848:
                                        if (!str3.equals("cv3")) {
                                            b5 = -1;
                                        } else {
                                            b5 = Ascii.ESC;
                                        }
                                        break;
                                    case 99329:
                                        if (!str3.equals("deb")) {
                                            b5 = -1;
                                        }
                                        break;
                                    case 101481:
                                        if (!str3.equals("flo")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 49;
                                        }
                                        break;
                                    case 1513190:
                                        if (!str3.equals("1601")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 0;
                                        }
                                        break;
                                    case 1514184:
                                        if (!str3.equals("1713")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 1;
                                        }
                                        break;
                                    case 1514185:
                                        if (!str3.equals("1714")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 2;
                                        }
                                        break;
                                    case 2133089:
                                        if (!str3.equals("F01H")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 36;
                                        }
                                        break;
                                    case 2133091:
                                        if (!str3.equals("F01J")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 37;
                                        }
                                        break;
                                    case 2133120:
                                        if (!str3.equals("F02H")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 38;
                                        }
                                        break;
                                    case 2133151:
                                        if (!str3.equals("F03H")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 39;
                                        }
                                        break;
                                    case 2133182:
                                        if (!str3.equals("F04H")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 40;
                                        }
                                        break;
                                    case 2133184:
                                        if (!str3.equals("F04J")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 41;
                                        }
                                        break;
                                    case 2436959:
                                        if (!str3.equals("P681")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 93;
                                        }
                                        break;
                                    case 2463773:
                                        if (!str3.equals("Q350")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 109;
                                        }
                                        break;
                                    case 2464648:
                                        if (!str3.equals("Q427")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 111;
                                        }
                                        break;
                                    case 2689555:
                                        if (!str3.equals("XE2X")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 136;
                                        }
                                        break;
                                    case 3154429:
                                        if (!str3.equals("fugu")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 50;
                                        }
                                        break;
                                    case 3284551:
                                        if (!str3.equals("kate")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 75;
                                        }
                                        break;
                                    case 3351335:
                                        if (!str3.equals("mido")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 85;
                                        }
                                        break;
                                    case 3386211:
                                        if (!str3.equals("p212")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 92;
                                        }
                                        break;
                                    case 41325051:
                                        if (!str3.equals("MEIZU_M5")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 83;
                                        }
                                        break;
                                    case 51349633:
                                        if (!str3.equals("601LV")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 3;
                                        }
                                        break;
                                    case 51350594:
                                        if (!str3.equals("602LV")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 4;
                                        }
                                        break;
                                    case 55178625:
                                        if (!str3.equals("Aura_Note_2")) {
                                            b5 = -1;
                                        } else {
                                            b5 = Ascii.f52489SI;
                                        }
                                        break;
                                    case 61542055:
                                        if (!str3.equals("A1601")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 7;
                                        }
                                        break;
                                    case 65355429:
                                        if (!str3.equals("E5643")) {
                                            b5 = -1;
                                        } else {
                                            b5 = Ascii.f52488RS;
                                        }
                                        break;
                                    case 66214468:
                                        if (!str3.equals("F3111")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 42;
                                        }
                                        break;
                                    case 66214470:
                                        if (!str3.equals("F3113")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 43;
                                        }
                                        break;
                                    case 66214473:
                                        if (!str3.equals("F3116")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 44;
                                        }
                                        break;
                                    case 66215429:
                                        if (!str3.equals("F3211")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 45;
                                        }
                                        break;
                                    case 66215431:
                                        if (!str3.equals("F3213")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 46;
                                        }
                                        break;
                                    case 66215433:
                                        if (!str3.equals("F3215")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 47;
                                        }
                                        break;
                                    case 66216390:
                                        if (!str3.equals("F3311")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 48;
                                        }
                                        break;
                                    case 76402249:
                                        if (!str3.equals("PRO7S")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 108;
                                        }
                                        break;
                                    case 76404105:
                                        if (!str3.equals("Q4260")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 110;
                                        }
                                        break;
                                    case 76404911:
                                        if (!str3.equals("Q4310")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 112;
                                        }
                                        break;
                                    case 80963634:
                                        if (!str3.equals("V23GB")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 128;
                                        }
                                        break;
                                    case 82882791:
                                        if (!str3.equals("X3_HK")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 135;
                                        }
                                        break;
                                    case 98715550:
                                        if (!str3.equals("i9031")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 67;
                                        }
                                        break;
                                    case 101370885:
                                        if (!str3.equals("l5460")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 76;
                                        }
                                        break;
                                    case 102844228:
                                        if (!str3.equals("le_x6")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 77;
                                        }
                                        break;
                                    case 165221241:
                                        if (!str3.equals("A2016a40")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 8;
                                        }
                                        break;
                                    case 182191441:
                                        if (!str3.equals("CPY83_I00")) {
                                            b5 = -1;
                                        } else {
                                            b5 = Ascii.f52481EM;
                                        }
                                        break;
                                    case 245388979:
                                        if (!str3.equals("marino_f")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 82;
                                        }
                                        break;
                                    case 287431619:
                                        if (!str3.equals("griffin")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 60;
                                        }
                                        break;
                                    case 307593612:
                                        if (!str3.equals("A7010a48")) {
                                            b5 = -1;
                                        } else {
                                            b5 = Ascii.f52493VT;
                                        }
                                        break;
                                    case 308517133:
                                        if (!str3.equals("A7020a48")) {
                                            b5 = -1;
                                        } else {
                                            b5 = Ascii.f52482FF;
                                        }
                                        break;
                                    case 316215098:
                                        if (!str3.equals("TB3-730F")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 122;
                                        }
                                        break;
                                    case 316215116:
                                        if (!str3.equals("TB3-730X")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 123;
                                        }
                                        break;
                                    case 316246811:
                                        if (!str3.equals("TB3-850F")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 124;
                                        }
                                        break;
                                    case 316246818:
                                        if (!str3.equals("TB3-850M")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 125;
                                        }
                                        break;
                                    case 407160593:
                                        if (!str3.equals("Pixi5-10_4G")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 106;
                                        }
                                        break;
                                    case 507412548:
                                        if (!str3.equals("QM16XE_U")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 114;
                                        }
                                        break;
                                    case 793982701:
                                        if (!str3.equals("GIONEE_WBL5708")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 57;
                                        }
                                        break;
                                    case 794038622:
                                        if (!str3.equals("GIONEE_WBL7365")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 58;
                                        }
                                        break;
                                    case 794040393:
                                        if (!str3.equals("GIONEE_WBL7519")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 59;
                                        }
                                        break;
                                    case 835649806:
                                        if (!str3.equals("manning")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 81;
                                        }
                                        break;
                                    case 917340916:
                                        if (!str3.equals("A7000plus")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 10;
                                        }
                                        break;
                                    case 958008161:
                                        if (!str3.equals("j2xlteins")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 72;
                                        }
                                        break;
                                    case 1060579533:
                                        if (!str3.equals("panell_d")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 96;
                                        }
                                        break;
                                    case 1150207623:
                                        if (!str3.equals("LS-5017")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 78;
                                        }
                                        break;
                                    case 1176899427:
                                        if (!str3.equals("itel_S41")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 71;
                                        }
                                        break;
                                    case 1280332038:
                                        if (!str3.equals("hwALE-H")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 62;
                                        }
                                        break;
                                    case 1306947716:
                                        if (!str3.equals("EverStar_S")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 35;
                                        }
                                        break;
                                    case 1349174697:
                                        if (!str3.equals("htc_e56ml_dtul")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 61;
                                        }
                                        break;
                                    case 1522194893:
                                        if (!str3.equals("woods_f")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 133;
                                        }
                                        break;
                                    case 1691543273:
                                        if (!str3.equals("CPH1609")) {
                                            b5 = -1;
                                        } else {
                                            b5 = Ascii.ETB;
                                        }
                                        break;
                                    case 1691544261:
                                        if (!str3.equals("CPH1715")) {
                                            b5 = -1;
                                        } else {
                                            b5 = Ascii.CAN;
                                        }
                                        break;
                                    case 1709443163:
                                        if (!str3.equals("iball8735_9806")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 68;
                                        }
                                        break;
                                    case 1865889110:
                                        if (!str3.equals("santoni")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 117;
                                        }
                                        break;
                                    case 1906253259:
                                        if (!str3.equals("PB2-670M")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 100;
                                        }
                                        break;
                                    case 1977196784:
                                        if (!str3.equals("Infinix-X572")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 69;
                                        }
                                        break;
                                    case 2006372676:
                                        if (!str3.equals("BRAVIA_ATV3_4K")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 19;
                                        }
                                        break;
                                    case 2019281702:
                                        if (!str3.equals("DM-01K")) {
                                            b5 = -1;
                                        } else {
                                            b5 = Ascii.f52484GS;
                                        }
                                        break;
                                    case 2029784656:
                                        if (!str3.equals("HWBLN-H")) {
                                            b5 = -1;
                                        } else {
                                            b5 = Utf8.REPLACEMENT_BYTE;
                                        }
                                        break;
                                    case 2030379515:
                                        if (!str3.equals("HWCAM-H")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 64;
                                        }
                                        break;
                                    case 2033393791:
                                        if (!str3.equals("ASUS_X00AD_2")) {
                                            b5 = -1;
                                        } else {
                                            b5 = Ascii.f52490SO;
                                        }
                                        break;
                                    case 2047190025:
                                        if (!str3.equals("ELUGA_Note")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 32;
                                        }
                                        break;
                                    case 2047252157:
                                        if (!str3.equals("ELUGA_Prim")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 33;
                                        }
                                        break;
                                    case 2048319463:
                                        if (!str3.equals("HWVNS-H")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 65;
                                        }
                                        break;
                                    case 2048855701:
                                        if (!str3.equals("HWWAS-H")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 66;
                                        }
                                        break;
                                    default:
                                        b5 = -1;
                                        break;
                                }
                                switch (b5) {
                                    default:
                                        if (str2.hashCode() == -594534941) {
                                            break;
                                        }
                                    case 0:
                                    case 1:
                                    case 2:
                                    case 3:
                                    case 4:
                                    case 5:
                                    case 6:
                                    case 7:
                                    case 8:
                                    case 9:
                                    case 10:
                                    case 11:
                                    case 12:
                                    case 13:
                                    case 14:
                                    case 15:
                                    case 16:
                                    case 17:
                                    case 18:
                                    case 19:
                                    case 20:
                                    case 21:
                                    case 22:
                                    case 23:
                                    case 24:
                                    case 25:
                                    case 26:
                                    case 27:
                                    case Service.MONITORING_FIELD_NUMBER /* 28 */:
                                    case 29:
                                    case 30:
                                    case DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER /* 31 */:
                                    case 32:
                                    case 33:
                                    case DescriptorProtos.MethodOptions.IDEMPOTENCY_LEVEL_FIELD_NUMBER /* 34 */:
                                    case C24020c9.f164483J /* 35 */:
                                    case 36:
                                    case 37:
                                    case C24020c9.f164484K /* 38 */:
                                    case DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER /* 39 */:
                                    case 40:
                                    case 41:
                                    case 42:
                                    case 43:
                                    case 44:
                                    case 45:
                                    case 46:
                                    case 47:
                                    case 48:
                                    case 49:
                                    case 50:
                                    case IronSourceConstants.SET_META_DATA_AFTER_INIT /* 51 */:
                                    case IronSourceConstants.SET_USER_ID /* 52 */:
                                    case IronSourceConstants.SET_WATERFALL_CONFIGURATION /* 53 */:
                                    case IronSourceConstants.REGISTER_TRIGGER /* 54 */:
                                    case IronSourceConstants.REGISTER_TRIGGER_SUCCESS /* 55 */:
                                    case IronSourceConstants.REGISTER_TRIGGER_FAIL /* 56 */:
                                    case IronSourceConstants.SET_NETWORK_DATA /* 57 */:
                                    case 58:
                                    case 59:
                                    case C13864o6.f102389f /* 60 */:
                                    case 61:
                                    case IronSourceConstants.RETRY_LIMIT /* 62 */:
                                    case 63:
                                    case 64:
                                    case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
                                    case 66:
                                    case 67:
                                    case 68:
                                    case 69:
                                    case IronSourceConstants.TEST_SUITE_LAUNCH_TS /* 70 */:
                                    case IronSourceConstants.TEST_SUITE_OPENED_SUCCESSFULLY /* 71 */:
                                    case IronSourceConstants.TEST_SUITE_FAILED_TO_OPEN /* 72 */:
                                    case IronSourceConstants.TEST_SUITE_WEB_CONTROLLER_OPEN_SUCCESSFULLY /* 73 */:
                                    case IronSourceConstants.TEST_SUITE_WEB_CONTROLLER_FAILED_TO_LOAD /* 74 */:
                                    case 75:
                                    case 76:
                                    case 77:
                                    case 78:
                                    case 79:
                                    case 80:
                                    case IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_INITIALIZED_SUCCESSFULLY_EVENT /* 81 */:
                                    case IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_WAS_ALREADY_INITIALIZED_EVENT /* 82 */:
                                    case IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_FAILED_TO_INITIALIZE_EVENT /* 83 */:
                                    case IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_NOT_EXIST /* 84 */:
                                    case 85:
                                    case 86:
                                    case 87:
                                    case 88:
                                    case TsExtractor.TS_STREAM_TYPE_DVBSUBS /* 89 */:
                                    case 90:
                                    case 91:
                                    case 92:
                                    case 93:
                                    case 94:
                                    case 95:
                                    case 96:
                                    case 97:
                                    case 98:
                                    case 99:
                                    case 100:
                                    case 101:
                                    case 102:
                                    case InterfaceC13347c3.d.b.INSTANCE_AUCTION_RESPONSE_SUCCESS /* 103 */:
                                    case 104:
                                    case 105:
                                    case 106:
                                    case 107:
                                    case 108:
                                    case InterfaceC13347c3.d.b.INSTANCE_SUCCESSFUL_RECOVERY_ERROR /* 109 */:
                                    case InterfaceC13347c3.d.b.INSTANCE_LOAD_FAILED_INIT_IN_PROGRESS /* 110 */:
                                    case InterfaceC13347c3.d.b.INSTANCE_AUCTION_RESPONSE_WATERFALL /* 111 */:
                                    case InterfaceC13347c3.d.b.INSTANCE_DESTROYED /* 112 */:
                                    case 113:
                                    case IronSourceConstants.FIRST_INSTANCE_RESULT /* 114 */:
                                    case BuildConfig.API_LEVEL /* 115 */:
                                    case 116:
                                    case 117:
                                    case 118:
                                    case 119:
                                    case 120:
                                    case 121:
                                    case 122:
                                    case 123:
                                    case MetadataChangeSet.CUSTOM_PROPERTY_SIZE_LIMIT_BYTES /* 124 */:
                                    case 125:
                                    case WebSocketProtocol.PAYLOAD_SHORT /* 126 */:
                                    case 127:
                                    case 128:
                                    case TsExtractor.TS_STREAM_TYPE_AC3 /* 129 */:
                                    case TsExtractor.TS_STREAM_TYPE_HDMV_DTS /* 130 */:
                                    case 131:
                                    case 132:
                                    case 133:
                                    case TsExtractor.TS_STREAM_TYPE_SPLICE_INFO /* 134 */:
                                    case TsExtractor.TS_STREAM_TYPE_E_AC3 /* 135 */:
                                    case 136:
                                    case 137:
                                    case TsExtractor.TS_STREAM_TYPE_DTS /* 138 */:
                                    case 139:
                                        z2 = true;
                                        break;
                                }
                            }
                        case 0:
                        case 1:
                        case 2:
                        case 3:
                        case 4:
                        case 5:
                        case 6:
                        case 7:
                        case 8:
                            z2 = true;
                            break;
                    }
                } else {
                    str2 = zzen.zzd;
                    switch (str2.hashCode()) {
                        case -349662828:
                            if (!str2.equals("AFTJMST12")) {
                                b3 = -1;
                            } else {
                                b3 = 6;
                            }
                            break;
                        case -321033677:
                            if (!str2.equals("AFTKMST12")) {
                                b3 = -1;
                            } else {
                                b3 = 7;
                            }
                            break;
                        case 2006354:
                            if (!str2.equals("AFTA")) {
                                b3 = -1;
                            } else {
                                b3 = 0;
                            }
                            break;
                        case 2006367:
                            if (!str2.equals("AFTN")) {
                                b3 = -1;
                            } else {
                                b3 = 1;
                            }
                            break;
                        case 2006371:
                            if (!str2.equals("AFTR")) {
                                b3 = -1;
                            } else {
                                b3 = 2;
                            }
                            break;
                        case 1785421873:
                            if (!str2.equals("AFTEU011")) {
                                b3 = -1;
                            } else {
                                b3 = 3;
                            }
                            break;
                        case 1785421876:
                            if (!str2.equals("AFTEU014")) {
                                b3 = -1;
                            } else {
                                b3 = 4;
                            }
                            break;
                        case 1798172390:
                            if (!str2.equals("AFTSO001")) {
                                b3 = -1;
                            } else {
                                b3 = 8;
                            }
                            break;
                        case 2119412532:
                            if (!str2.equals("AFTEUFF014")) {
                                b3 = -1;
                            } else {
                                b3 = 5;
                            }
                            break;
                        default:
                            b3 = -1;
                            break;
                    }
                    switch (b3) {
                        default:
                            if (i3 <= 26) {
                                str3 = zzen.zzb;
                                switch (str3.hashCode()) {
                                    case -2144781245:
                                        if (!str3.equals("GIONEE_SWW1609")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 54;
                                        }
                                        break;
                                    case -2144781185:
                                        if (!str3.equals("GIONEE_SWW1627")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 55;
                                        }
                                        break;
                                    case -2144781160:
                                        if (!str3.equals("GIONEE_SWW1631")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 56;
                                        }
                                        break;
                                    case -2097309513:
                                        if (!str3.equals("K50a40")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 74;
                                        }
                                        break;
                                    case -2022874474:
                                        if (!str3.equals("CP8676_I02")) {
                                            b5 = -1;
                                        } else {
                                            b5 = Ascii.SYN;
                                        }
                                        break;
                                    case -1978993182:
                                        if (!str3.equals("NX541J")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 89;
                                        }
                                        break;
                                    case -1978990237:
                                        if (!str3.equals("NX573J")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 90;
                                        }
                                        break;
                                    case -1936688988:
                                        if (!str3.equals("PGN528")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 101;
                                        }
                                        break;
                                    case -1936688066:
                                        if (!str3.equals("PGN610")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 102;
                                        }
                                        break;
                                    case -1936688065:
                                        if (!str3.equals("PGN611")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 103;
                                        }
                                        break;
                                    case -1931988508:
                                        if (!str3.equals("AquaPowerM")) {
                                            b5 = -1;
                                        } else {
                                            b5 = Ascii.f52480CR;
                                        }
                                        break;
                                    case -1885099851:
                                        if (!str3.equals("RAIJIN")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 116;
                                        }
                                        break;
                                    case -1696512866:
                                        if (!str3.equals("XT1663")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 137;
                                        }
                                        break;
                                    case -1680025915:
                                        if (!str3.equals("ComioS1")) {
                                            b5 = -1;
                                        } else {
                                            b5 = Ascii.NAK;
                                        }
                                        break;
                                    case -1615810839:
                                        if (!str3.equals("Phantom6")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 104;
                                        }
                                        break;
                                    case -1600724499:
                                        if (!str3.equals("pacificrim")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 95;
                                        }
                                        break;
                                    case -1554255044:
                                        if (!str3.equals("vernee_M5")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 130;
                                        }
                                        break;
                                    case -1481772737:
                                        if (!str3.equals("panell_dl")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 97;
                                        }
                                        break;
                                    case -1481772730:
                                        if (!str3.equals("panell_ds")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 98;
                                        }
                                        break;
                                    case -1481772729:
                                        if (!str3.equals("panell_dt")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 99;
                                        }
                                        break;
                                    case -1320080169:
                                        if (!str3.equals("GiONEE_GBL7319")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 52;
                                        }
                                        break;
                                    case -1217592143:
                                        if (!str3.equals("BRAVIA_ATV2")) {
                                            b5 = -1;
                                        } else {
                                            b5 = Ascii.DC2;
                                        }
                                        break;
                                    case -1180384755:
                                        if (!str3.equals("iris60")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 70;
                                        }
                                        break;
                                    case -1139198265:
                                        if (!str3.equals("Slate_Pro")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 118;
                                        }
                                        break;
                                    case -1052835013:
                                        if (!str3.equals("namath")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 87;
                                        }
                                        break;
                                    case -993250464:
                                        if (!str3.equals("A10-70F")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 5;
                                        }
                                        break;
                                    case -993250458:
                                        if (!str3.equals("A10-70L")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 6;
                                        }
                                        break;
                                    case -965403638:
                                        if (!str3.equals("s905x018")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 120;
                                        }
                                        break;
                                    case -958336948:
                                        if (!str3.equals("ELUGA_Ray_X")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 34;
                                        }
                                        break;
                                    case -879245230:
                                        if (!str3.equals("tcl_eu")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 126;
                                        }
                                        break;
                                    case -842500323:
                                        if (!str3.equals("nicklaus_f")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 88;
                                        }
                                        break;
                                    case -821392978:
                                        if (!str3.equals("A7000-a")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 9;
                                        }
                                        break;
                                    case -797483286:
                                        if (!str3.equals("SVP-DTV15")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 119;
                                        }
                                        break;
                                    case -794946968:
                                        if (!str3.equals("watson")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 131;
                                        }
                                        break;
                                    case -788334647:
                                        if (!str3.equals("whyred")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 132;
                                        }
                                        break;
                                    case -782144577:
                                        if (!str3.equals("OnePlus5T")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 91;
                                        }
                                        break;
                                    case -575125681:
                                        if (!str3.equals("GiONEE_CBL7513")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 51;
                                        }
                                        break;
                                    case -521118391:
                                        if (!str3.equals("GIONEE_GBL7360")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 53;
                                        }
                                        break;
                                    case -430914369:
                                        if (!str3.equals("Pixi4-7_3G")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 105;
                                        }
                                        break;
                                    case -290434366:
                                        if (!str3.equals("taido_row")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 121;
                                        }
                                        break;
                                    case -282781963:
                                        if (!str3.equals("BLACK-1X")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 17;
                                        }
                                        break;
                                    case -277133239:
                                        if (!str3.equals("Z12_PRO")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 138;
                                        }
                                        break;
                                    case -173639913:
                                        if (!str3.equals("ELUGA_A3_Pro")) {
                                            b5 = -1;
                                        } else {
                                            b5 = Ascii.f52492US;
                                        }
                                        break;
                                    case -56598463:
                                        if (!str3.equals("woods_fn")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 134;
                                        }
                                        break;
                                    case 2126:
                                        if (!str3.equals("C1")) {
                                            b5 = -1;
                                        } else {
                                            b5 = Ascii.DC4;
                                        }
                                        break;
                                    case 2564:
                                        if (!str3.equals("Q5")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 113;
                                        }
                                        break;
                                    case 2715:
                                        if (!str3.equals("V1")) {
                                            b5 = -1;
                                        } else {
                                            b5 = Ascii.DEL;
                                        }
                                        break;
                                    case 2719:
                                        if (!str3.equals("V5")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 129;
                                        }
                                        break;
                                    case 3091:
                                        if (!str3.equals("b5")) {
                                            b5 = -1;
                                        } else {
                                            b5 = Ascii.DLE;
                                        }
                                        break;
                                    case 3483:
                                        if (!str3.equals("mh")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 84;
                                        }
                                        break;
                                    case 73405:
                                        if (!str3.equals("JGZ")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 73;
                                        }
                                        break;
                                    case 75537:
                                        if (!str3.equals("M04")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 79;
                                        }
                                        break;
                                    case 75739:
                                        if (!str3.equals("M5c")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 80;
                                        }
                                        break;
                                    case 76779:
                                        if (!str3.equals("MX6")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 86;
                                        }
                                        break;
                                    case 78669:
                                        if (!str3.equals("P85")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 94;
                                        }
                                        break;
                                    case 79305:
                                        if (!str3.equals("PLE")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 107;
                                        }
                                        break;
                                    case 80618:
                                        if (!str3.equals("QX1")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 115;
                                        }
                                        break;
                                    case 88274:
                                        if (!str3.equals("Z80")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 139;
                                        }
                                        break;
                                    case 98846:
                                        if (!str3.equals("cv1")) {
                                            b5 = -1;
                                        } else {
                                            b5 = Ascii.SUB;
                                        }
                                        break;
                                    case 98848:
                                        if (!str3.equals("cv3")) {
                                            b5 = -1;
                                        } else {
                                            b5 = Ascii.ESC;
                                        }
                                        break;
                                    case 99329:
                                        if (!str3.equals("deb")) {
                                            b5 = -1;
                                        }
                                        break;
                                    case 101481:
                                        if (!str3.equals("flo")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 49;
                                        }
                                        break;
                                    case 1513190:
                                        if (!str3.equals("1601")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 0;
                                        }
                                        break;
                                    case 1514184:
                                        if (!str3.equals("1713")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 1;
                                        }
                                        break;
                                    case 1514185:
                                        if (!str3.equals("1714")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 2;
                                        }
                                        break;
                                    case 2133089:
                                        if (!str3.equals("F01H")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 36;
                                        }
                                        break;
                                    case 2133091:
                                        if (!str3.equals("F01J")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 37;
                                        }
                                        break;
                                    case 2133120:
                                        if (!str3.equals("F02H")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 38;
                                        }
                                        break;
                                    case 2133151:
                                        if (!str3.equals("F03H")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 39;
                                        }
                                        break;
                                    case 2133182:
                                        if (!str3.equals("F04H")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 40;
                                        }
                                        break;
                                    case 2133184:
                                        if (!str3.equals("F04J")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 41;
                                        }
                                        break;
                                    case 2436959:
                                        if (!str3.equals("P681")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 93;
                                        }
                                        break;
                                    case 2463773:
                                        if (!str3.equals("Q350")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 109;
                                        }
                                        break;
                                    case 2464648:
                                        if (!str3.equals("Q427")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 111;
                                        }
                                        break;
                                    case 2689555:
                                        if (!str3.equals("XE2X")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 136;
                                        }
                                        break;
                                    case 3154429:
                                        if (!str3.equals("fugu")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 50;
                                        }
                                        break;
                                    case 3284551:
                                        if (!str3.equals("kate")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 75;
                                        }
                                        break;
                                    case 3351335:
                                        if (!str3.equals("mido")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 85;
                                        }
                                        break;
                                    case 3386211:
                                        if (!str3.equals("p212")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 92;
                                        }
                                        break;
                                    case 41325051:
                                        if (!str3.equals("MEIZU_M5")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 83;
                                        }
                                        break;
                                    case 51349633:
                                        if (!str3.equals("601LV")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 3;
                                        }
                                        break;
                                    case 51350594:
                                        if (!str3.equals("602LV")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 4;
                                        }
                                        break;
                                    case 55178625:
                                        if (!str3.equals("Aura_Note_2")) {
                                            b5 = -1;
                                        } else {
                                            b5 = Ascii.f52489SI;
                                        }
                                        break;
                                    case 61542055:
                                        if (!str3.equals("A1601")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 7;
                                        }
                                        break;
                                    case 65355429:
                                        if (!str3.equals("E5643")) {
                                            b5 = -1;
                                        } else {
                                            b5 = Ascii.f52488RS;
                                        }
                                        break;
                                    case 66214468:
                                        if (!str3.equals("F3111")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 42;
                                        }
                                        break;
                                    case 66214470:
                                        if (!str3.equals("F3113")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 43;
                                        }
                                        break;
                                    case 66214473:
                                        if (!str3.equals("F3116")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 44;
                                        }
                                        break;
                                    case 66215429:
                                        if (!str3.equals("F3211")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 45;
                                        }
                                        break;
                                    case 66215431:
                                        if (!str3.equals("F3213")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 46;
                                        }
                                        break;
                                    case 66215433:
                                        if (!str3.equals("F3215")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 47;
                                        }
                                        break;
                                    case 66216390:
                                        if (!str3.equals("F3311")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 48;
                                        }
                                        break;
                                    case 76402249:
                                        if (!str3.equals("PRO7S")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 108;
                                        }
                                        break;
                                    case 76404105:
                                        if (!str3.equals("Q4260")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 110;
                                        }
                                        break;
                                    case 76404911:
                                        if (!str3.equals("Q4310")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 112;
                                        }
                                        break;
                                    case 80963634:
                                        if (!str3.equals("V23GB")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 128;
                                        }
                                        break;
                                    case 82882791:
                                        if (!str3.equals("X3_HK")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 135;
                                        }
                                        break;
                                    case 98715550:
                                        if (!str3.equals("i9031")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 67;
                                        }
                                        break;
                                    case 101370885:
                                        if (!str3.equals("l5460")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 76;
                                        }
                                        break;
                                    case 102844228:
                                        if (!str3.equals("le_x6")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 77;
                                        }
                                        break;
                                    case 165221241:
                                        if (!str3.equals("A2016a40")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 8;
                                        }
                                        break;
                                    case 182191441:
                                        if (!str3.equals("CPY83_I00")) {
                                            b5 = -1;
                                        } else {
                                            b5 = Ascii.f52481EM;
                                        }
                                        break;
                                    case 245388979:
                                        if (!str3.equals("marino_f")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 82;
                                        }
                                        break;
                                    case 287431619:
                                        if (!str3.equals("griffin")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 60;
                                        }
                                        break;
                                    case 307593612:
                                        if (!str3.equals("A7010a48")) {
                                            b5 = -1;
                                        } else {
                                            b5 = Ascii.f52493VT;
                                        }
                                        break;
                                    case 308517133:
                                        if (!str3.equals("A7020a48")) {
                                            b5 = -1;
                                        } else {
                                            b5 = Ascii.f52482FF;
                                        }
                                        break;
                                    case 316215098:
                                        if (!str3.equals("TB3-730F")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 122;
                                        }
                                        break;
                                    case 316215116:
                                        if (!str3.equals("TB3-730X")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 123;
                                        }
                                        break;
                                    case 316246811:
                                        if (!str3.equals("TB3-850F")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 124;
                                        }
                                        break;
                                    case 316246818:
                                        if (!str3.equals("TB3-850M")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 125;
                                        }
                                        break;
                                    case 407160593:
                                        if (!str3.equals("Pixi5-10_4G")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 106;
                                        }
                                        break;
                                    case 507412548:
                                        if (!str3.equals("QM16XE_U")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 114;
                                        }
                                        break;
                                    case 793982701:
                                        if (!str3.equals("GIONEE_WBL5708")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 57;
                                        }
                                        break;
                                    case 794038622:
                                        if (!str3.equals("GIONEE_WBL7365")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 58;
                                        }
                                        break;
                                    case 794040393:
                                        if (!str3.equals("GIONEE_WBL7519")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 59;
                                        }
                                        break;
                                    case 835649806:
                                        if (!str3.equals("manning")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 81;
                                        }
                                        break;
                                    case 917340916:
                                        if (!str3.equals("A7000plus")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 10;
                                        }
                                        break;
                                    case 958008161:
                                        if (!str3.equals("j2xlteins")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 72;
                                        }
                                        break;
                                    case 1060579533:
                                        if (!str3.equals("panell_d")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 96;
                                        }
                                        break;
                                    case 1150207623:
                                        if (!str3.equals("LS-5017")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 78;
                                        }
                                        break;
                                    case 1176899427:
                                        if (!str3.equals("itel_S41")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 71;
                                        }
                                        break;
                                    case 1280332038:
                                        if (!str3.equals("hwALE-H")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 62;
                                        }
                                        break;
                                    case 1306947716:
                                        if (!str3.equals("EverStar_S")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 35;
                                        }
                                        break;
                                    case 1349174697:
                                        if (!str3.equals("htc_e56ml_dtul")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 61;
                                        }
                                        break;
                                    case 1522194893:
                                        if (!str3.equals("woods_f")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 133;
                                        }
                                        break;
                                    case 1691543273:
                                        if (!str3.equals("CPH1609")) {
                                            b5 = -1;
                                        } else {
                                            b5 = Ascii.ETB;
                                        }
                                        break;
                                    case 1691544261:
                                        if (!str3.equals("CPH1715")) {
                                            b5 = -1;
                                        } else {
                                            b5 = Ascii.CAN;
                                        }
                                        break;
                                    case 1709443163:
                                        if (!str3.equals("iball8735_9806")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 68;
                                        }
                                        break;
                                    case 1865889110:
                                        if (!str3.equals("santoni")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 117;
                                        }
                                        break;
                                    case 1906253259:
                                        if (!str3.equals("PB2-670M")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 100;
                                        }
                                        break;
                                    case 1977196784:
                                        if (!str3.equals("Infinix-X572")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 69;
                                        }
                                        break;
                                    case 2006372676:
                                        if (!str3.equals("BRAVIA_ATV3_4K")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 19;
                                        }
                                        break;
                                    case 2019281702:
                                        if (!str3.equals("DM-01K")) {
                                            b5 = -1;
                                        } else {
                                            b5 = Ascii.f52484GS;
                                        }
                                        break;
                                    case 2029784656:
                                        if (!str3.equals("HWBLN-H")) {
                                            b5 = -1;
                                        } else {
                                            b5 = Utf8.REPLACEMENT_BYTE;
                                        }
                                        break;
                                    case 2030379515:
                                        if (!str3.equals("HWCAM-H")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 64;
                                        }
                                        break;
                                    case 2033393791:
                                        if (!str3.equals("ASUS_X00AD_2")) {
                                            b5 = -1;
                                        } else {
                                            b5 = Ascii.f52490SO;
                                        }
                                        break;
                                    case 2047190025:
                                        if (!str3.equals("ELUGA_Note")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 32;
                                        }
                                        break;
                                    case 2047252157:
                                        if (!str3.equals("ELUGA_Prim")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 33;
                                        }
                                        break;
                                    case 2048319463:
                                        if (!str3.equals("HWVNS-H")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 65;
                                        }
                                        break;
                                    case 2048855701:
                                        if (!str3.equals("HWWAS-H")) {
                                            b5 = -1;
                                        } else {
                                            b5 = 66;
                                        }
                                        break;
                                    default:
                                        b5 = -1;
                                        break;
                                }
                                switch (b5) {
                                    default:
                                        if (str2.hashCode() == -594534941) {
                                            break;
                                        }
                                    case 0:
                                    case 1:
                                    case 2:
                                    case 3:
                                    case 4:
                                    case 5:
                                    case 6:
                                    case 7:
                                    case 8:
                                    case 9:
                                    case 10:
                                    case 11:
                                    case 12:
                                    case 13:
                                    case 14:
                                    case 15:
                                    case 16:
                                    case 17:
                                    case 18:
                                    case 19:
                                    case 20:
                                    case 21:
                                    case 22:
                                    case 23:
                                    case 24:
                                    case 25:
                                    case 26:
                                    case 27:
                                    case Service.MONITORING_FIELD_NUMBER /* 28 */:
                                    case 29:
                                    case 30:
                                    case DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER /* 31 */:
                                    case 32:
                                    case 33:
                                    case DescriptorProtos.MethodOptions.IDEMPOTENCY_LEVEL_FIELD_NUMBER /* 34 */:
                                    case C24020c9.f164483J /* 35 */:
                                    case 36:
                                    case 37:
                                    case C24020c9.f164484K /* 38 */:
                                    case DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER /* 39 */:
                                    case 40:
                                    case 41:
                                    case 42:
                                    case 43:
                                    case 44:
                                    case 45:
                                    case 46:
                                    case 47:
                                    case 48:
                                    case 49:
                                    case 50:
                                    case IronSourceConstants.SET_META_DATA_AFTER_INIT /* 51 */:
                                    case IronSourceConstants.SET_USER_ID /* 52 */:
                                    case IronSourceConstants.SET_WATERFALL_CONFIGURATION /* 53 */:
                                    case IronSourceConstants.REGISTER_TRIGGER /* 54 */:
                                    case IronSourceConstants.REGISTER_TRIGGER_SUCCESS /* 55 */:
                                    case IronSourceConstants.REGISTER_TRIGGER_FAIL /* 56 */:
                                    case IronSourceConstants.SET_NETWORK_DATA /* 57 */:
                                    case 58:
                                    case 59:
                                    case C13864o6.f102389f /* 60 */:
                                    case 61:
                                    case IronSourceConstants.RETRY_LIMIT /* 62 */:
                                    case 63:
                                    case 64:
                                    case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
                                    case 66:
                                    case 67:
                                    case 68:
                                    case 69:
                                    case IronSourceConstants.TEST_SUITE_LAUNCH_TS /* 70 */:
                                    case IronSourceConstants.TEST_SUITE_OPENED_SUCCESSFULLY /* 71 */:
                                    case IronSourceConstants.TEST_SUITE_FAILED_TO_OPEN /* 72 */:
                                    case IronSourceConstants.TEST_SUITE_WEB_CONTROLLER_OPEN_SUCCESSFULLY /* 73 */:
                                    case IronSourceConstants.TEST_SUITE_WEB_CONTROLLER_FAILED_TO_LOAD /* 74 */:
                                    case 75:
                                    case 76:
                                    case 77:
                                    case 78:
                                    case 79:
                                    case 80:
                                    case IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_INITIALIZED_SUCCESSFULLY_EVENT /* 81 */:
                                    case IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_WAS_ALREADY_INITIALIZED_EVENT /* 82 */:
                                    case IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_FAILED_TO_INITIALIZE_EVENT /* 83 */:
                                    case IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_NOT_EXIST /* 84 */:
                                    case 85:
                                    case 86:
                                    case 87:
                                    case 88:
                                    case TsExtractor.TS_STREAM_TYPE_DVBSUBS /* 89 */:
                                    case 90:
                                    case 91:
                                    case 92:
                                    case 93:
                                    case 94:
                                    case 95:
                                    case 96:
                                    case 97:
                                    case 98:
                                    case 99:
                                    case 100:
                                    case 101:
                                    case 102:
                                    case InterfaceC13347c3.d.b.INSTANCE_AUCTION_RESPONSE_SUCCESS /* 103 */:
                                    case 104:
                                    case 105:
                                    case 106:
                                    case 107:
                                    case 108:
                                    case InterfaceC13347c3.d.b.INSTANCE_SUCCESSFUL_RECOVERY_ERROR /* 109 */:
                                    case InterfaceC13347c3.d.b.INSTANCE_LOAD_FAILED_INIT_IN_PROGRESS /* 110 */:
                                    case InterfaceC13347c3.d.b.INSTANCE_AUCTION_RESPONSE_WATERFALL /* 111 */:
                                    case InterfaceC13347c3.d.b.INSTANCE_DESTROYED /* 112 */:
                                    case 113:
                                    case IronSourceConstants.FIRST_INSTANCE_RESULT /* 114 */:
                                    case BuildConfig.API_LEVEL /* 115 */:
                                    case 116:
                                    case 117:
                                    case 118:
                                    case 119:
                                    case 120:
                                    case 121:
                                    case 122:
                                    case 123:
                                    case MetadataChangeSet.CUSTOM_PROPERTY_SIZE_LIMIT_BYTES /* 124 */:
                                    case 125:
                                    case WebSocketProtocol.PAYLOAD_SHORT /* 126 */:
                                    case 127:
                                    case 128:
                                    case TsExtractor.TS_STREAM_TYPE_AC3 /* 129 */:
                                    case TsExtractor.TS_STREAM_TYPE_HDMV_DTS /* 130 */:
                                    case 131:
                                    case 132:
                                    case 133:
                                    case TsExtractor.TS_STREAM_TYPE_SPLICE_INFO /* 134 */:
                                    case TsExtractor.TS_STREAM_TYPE_E_AC3 /* 135 */:
                                    case 136:
                                    case 137:
                                    case TsExtractor.TS_STREAM_TYPE_DTS /* 138 */:
                                    case 139:
                                        z2 = true;
                                        break;
                                }
                            }
                        case 0:
                        case 1:
                        case 2:
                        case 3:
                        case 4:
                        case 5:
                        case 6:
                        case 7:
                        case 8:
                            z2 = true;
                            break;
                    }
                }
                zzd = z2;
                zzc = true;
            }
        }
        return zzd;
    }

    protected static final boolean zzaV(zzsq zzsqVar) {
        return zzen.zza >= 35 && zzsqVar.zzh;
    }

    @Nullable
    private final Surface zzaW(zzsq zzsqVar) {
        zzabl zzablVar = this.zzn;
        if (zzablVar != null) {
            return zzablVar.zzd();
        }
        Surface surface = this.zzq;
        if (surface != null) {
            return surface;
        }
        if (zzaV(zzsqVar)) {
            return null;
        }
        zzdb.zzf(zzbc(zzsqVar));
        zzaal zzaalVar = this.zzr;
        if (zzaalVar != null) {
            if (zzaalVar.zza != zzsqVar.zzf) {
                zzba();
            }
        }
        if (this.zzr == null) {
            this.zzr = zzaal.zza(this.zze, zzsqVar.zzf);
        }
        return this.zzr;
    }

    private static List zzaX(Context context, zzta zztaVar, zzad zzadVar, boolean z2, boolean z3) throws zztf {
        String str = zzadVar.zzo;
        if (str == null) {
            return zzfzo.zzn();
        }
        if (zzen.zza >= 26 && "video/dolby-vision".equals(str) && !zzaag.zza(context)) {
            List listZzc = zztl.zzc(zztaVar, zzadVar, z2, z3);
            if (!listZzc.isEmpty()) {
                return listZzc;
            }
        }
        return zztl.zze(zztaVar, zzadVar, z2, z3);
    }

    private final void zzaY() {
        zzci zzciVar = this.zzE;
        if (zzciVar != null) {
            this.zzg.zzt(zzciVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @RequiresNonNull
    public final void zzaZ() {
        this.zzg.zzq(this.zzq);
        this.zzt = true;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:40:0x0084  */
    public static int zzad(zzsq zzsqVar, zzad zzadVar) {
        int iIntValue;
        int i3 = zzadVar.zzu;
        int i4 = zzadVar.zzv;
        if (i3 != -1 && i4 != -1) {
            String str = zzadVar.zzo;
            str.getClass();
            if ("video/dolby-vision".equals(str)) {
                int i5 = zztl.zza;
                Pair pairZza = zzdd.zza(zzadVar);
                str = (pairZza == null || !((iIntValue = ((Integer) pairZza.first).intValue()) == 512 || iIntValue == 1 || iIntValue == 2)) ? "video/hevc" : "video/avc";
            }
            int i6 = 4;
            switch (str) {
                case "video/3gpp":
                case "video/mp4v-es":
                case "video/av01":
                case "video/x-vnd.on2.vp8":
                    return ((i3 * i4) * 3) / i6;
                case "video/hevc":
                    return Math.max(2097152, ((i3 * i4) * 3) / 4);
                case "video/avc":
                    String str2 = zzen.zzd;
                    if (!"BRAVIA 4K 2015".equals(str2) && (!"Amazon".equals(zzen.zzc) || (!"KFSOWI".equals(str2) && (!"AFTS".equals(str2) || !zzsqVar.zzf)))) {
                        return ((((i3 + 15) / 16) * ((i4 + 15) / 16)) * 768) / 4;
                    }
                    break;
                case "video/x-vnd.on2.vp9":
                    i6 = 8;
                    return ((i3 * i4) * 3) / i6;
            }
        }
        return -1;
    }

    protected static int zzae(zzsq zzsqVar, zzad zzadVar) {
        if (zzadVar.zzp == -1) {
            return zzad(zzsqVar, zzadVar);
        }
        int size = zzadVar.zzr.size();
        int length = 0;
        for (int i3 = 0; i3 < size; i3++) {
            length += ((byte[]) zzadVar.zzr.get(i3)).length;
        }
        return zzadVar.zzp + length;
    }

    private final void zzba() {
        zzaal zzaalVar = this.zzr;
        if (zzaalVar != null) {
            zzaalVar.release();
            this.zzr = null;
        }
    }

    private final boolean zzbb(zzsq zzsqVar) {
        return this.zzq != null || zzaV(zzsqVar) || zzbc(zzsqVar);
    }

    private final boolean zzbc(zzsq zzsqVar) {
        if (zzen.zza < 23 || zzaU(zzsqVar.zza)) {
            return false;
        }
        return !zzsqVar.zzf || zzaal.zzb(this.zze);
    }

    @Override // com.google.android.gms.internal.ads.zzhw
    protected final void zzA() {
        zzabl zzablVar = this.zzn;
        if (zzablVar == null || !this.zzf) {
            return;
        }
        zzablVar.zzo();
    }

    @Override // com.google.android.gms.internal.ads.zzsy, com.google.android.gms.internal.ads.zzhw
    protected final void zzC() {
        try {
            super.zzC();
        } finally {
            this.zzo = false;
            this.zzI = C16907C.TIME_UNSET;
            zzba();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhw
    protected final void zzD() {
        this.zzx = 0;
        this.zzw = zzi().zzb();
        this.zzA = 0L;
        this.zzB = 0;
        zzabl zzablVar = this.zzn;
        if (zzablVar != null) {
            zzablVar.zzm();
        } else {
            this.zzi.zzg();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhw
    protected final void zzE() {
        if (this.zzx > 0) {
            long jZzb = zzi().zzb();
            this.zzg.zzd(this.zzx, jZzb - this.zzw);
            this.zzx = 0;
            this.zzw = jZzb;
        }
        int i3 = this.zzB;
        if (i3 != 0) {
            this.zzg.zzr(this.zzA, i3);
            this.zzA = 0L;
            this.zzB = 0;
        }
        zzabl zzablVar = this.zzn;
        if (zzablVar != null) {
            zzablVar.zzn();
        } else {
            this.zzi.zzh();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzsy, com.google.android.gms.internal.ads.zzhw
    protected final void zzF(zzad[] zzadVarArr, long j3, long j4, zzur zzurVar) throws zzig {
        super.zzF(zzadVarArr, j3, j4, zzurVar);
        if (this.zzI == C16907C.TIME_UNSET) {
            this.zzI = j3;
        }
        zzbv zzbvVarZzh = zzh();
        if (zzbvVarZzh.zzo()) {
            this.zzJ = C16907C.TIME_UNSET;
        } else {
            this.zzJ = zzbvVarZzh.zzn(zzurVar.zza, new zzbt()).zzd;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzsy, com.google.android.gms.internal.ads.zzhw, com.google.android.gms.internal.ads.zzln
    public final void zzM(float f3, float f4) throws zzig {
        super.zzM(f3, f4);
        zzabl zzablVar = this.zzn;
        if (zzablVar != null) {
            zzablVar.zzt(f3);
        } else {
            this.zzi.zzn(f3);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzln, com.google.android.gms.internal.ads.zzlq
    public final String zzU() {
        return "MediaCodecVideoRenderer";
    }

    @Override // com.google.android.gms.internal.ads.zzsy, com.google.android.gms.internal.ads.zzln
    @CallSuper
    public final void zzV(long j3, long j4) throws zzig {
        super.zzV(j3, j4);
        zzabl zzablVar = this.zzn;
        if (zzablVar != null) {
            try {
                zzablVar.zzp(j3, j4);
            } catch (zzabk e3) {
                throw zzcY(e3, e3.zza, false, 7001);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzsy, com.google.android.gms.internal.ads.zzln
    public final boolean zzW() {
        return super.zzW() && this.zzn == null;
    }

    @Override // com.google.android.gms.internal.ads.zzsy, com.google.android.gms.internal.ads.zzln
    public final boolean zzX() {
        boolean zZzX = super.zzX();
        zzabl zzablVar = this.zzn;
        if (zzablVar != null) {
            return zzablVar.zzy(zZzX);
        }
        if (zZzX && (zzaz() == null || this.zzq == null)) {
            return true;
        }
        return this.zzi.zzo(zZzX);
    }

    @Override // com.google.android.gms.internal.ads.zzsy
    protected final float zzZ(float f3, zzad zzadVar, zzad[] zzadVarArr) {
        float fMax = -1.0f;
        for (zzad zzadVar2 : zzadVarArr) {
            float f4 = zzadVar2.zzw;
            if (f4 != -1.0f) {
                fMax = Math.max(fMax, f4);
            }
        }
        if (fMax == -1.0f) {
            return -1.0f;
        }
        return fMax * f3;
    }

    @Override // com.google.android.gms.internal.ads.zzsy
    protected final zzsp zzaA(Throwable th, @Nullable zzsq zzsqVar) {
        return new zzaad(th, zzsqVar, this.zzq);
    }

    @Override // com.google.android.gms.internal.ads.zzsy
    @CallSuper
    protected final void zzaD(long j3) {
        super.zzaD(j3);
        this.zzz--;
    }

    @Override // com.google.android.gms.internal.ads.zzsy
    @CallSuper
    protected final void zzaE(zzhm zzhmVar) throws zzig {
        this.zzz++;
        int i3 = zzen.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzsy
    @CallSuper
    protected final void zzaF(zzad zzadVar) throws zzig {
        zzabl zzablVar = this.zzn;
        if (zzablVar != null) {
            try {
                zzablVar.zzh(zzadVar);
            } catch (zzabk e3) {
                throw zzcY(e3, zzadVar, false, GamesStatusCodes.STATUS_REAL_TIME_CONNECTION_FAILED);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzsy
    @CallSuper
    protected final void zzaH() {
        super.zzaH();
        this.zzz = 0;
    }

    @Override // com.google.android.gms.internal.ads.zzsy
    protected final boolean zzaN(zzsq zzsqVar) {
        return zzbb(zzsqVar);
    }

    @Override // com.google.android.gms.internal.ads.zzsy
    protected final boolean zzaO(zzhm zzhmVar) {
        if (zzhmVar.zzi() && !zzQ() && !zzhmVar.zzh() && this.zzJ != C16907C.TIME_UNSET) {
            if (this.zzJ - (zzhmVar.zze - zzav()) > 100000 && !zzhmVar.zzl() && zzhmVar.zze < zzf()) {
                return true;
            }
        }
        return false;
    }

    protected final void zzaQ(zzsn zzsnVar, int i3, long j3) {
        Trace.beginSection("skipVideoBuffer");
        zzsnVar.zzo(i3, false);
        Trace.endSection();
        ((zzsy) this).zza.zzf++;
    }

    protected final void zzaR(int i3, int i4) {
        zzhx zzhxVar = ((zzsy) this).zza;
        zzhxVar.zzh += i3;
        int i5 = i3 + i4;
        zzhxVar.zzg += i5;
        this.zzx += i5;
        int i6 = this.zzy + i5;
        this.zzy = i6;
        zzhxVar.zzi = Math.max(i6, zzhxVar.zzi);
    }

    protected final void zzaS(long j3) {
        zzhx zzhxVar = ((zzsy) this).zza;
        zzhxVar.zzk += j3;
        zzhxVar.zzl++;
        this.zzA += j3;
        this.zzB++;
    }

    protected final boolean zzaT(long j3, boolean z2) throws zzig {
        int iZzd = zzd(j3);
        if (iZzd == 0) {
            return false;
        }
        if (z2) {
            zzhx zzhxVar = ((zzsy) this).zza;
            zzhxVar.zzd += iZzd;
            zzhxVar.zzf += this.zzz;
        } else {
            ((zzsy) this).zza.zzj++;
            zzaR(iZzd, this.zzz);
        }
        zzaJ();
        zzabl zzablVar = this.zzn;
        if (zzablVar != null) {
            zzablVar.zzg(false);
        }
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzsy
    protected final int zzaa(zzta zztaVar, zzad zzadVar) throws zztf {
        boolean z2;
        if (!zzbg.zzi(zzadVar.zzo)) {
            return 128;
        }
        int i3 = 1;
        int i4 = 0;
        boolean z3 = zzadVar.zzs != null;
        List listZzaX = zzaX(this.zze, zztaVar, zzadVar, z3, false);
        if (z3 && listZzaX.isEmpty()) {
            listZzaX = zzaX(this.zze, zztaVar, zzadVar, false, false);
        }
        if (!listZzaX.isEmpty()) {
            if (zzsy.zzaP(zzadVar)) {
                zzsq zzsqVar = (zzsq) listZzaX.get(0);
                boolean zZze = zzsqVar.zze(zzadVar);
                if (!zZze) {
                    int i5 = 1;
                    while (true) {
                        if (i5 >= listZzaX.size()) {
                            z2 = true;
                            break;
                        }
                        zzsq zzsqVar2 = (zzsq) listZzaX.get(i5);
                        if (zzsqVar2.zze(zzadVar)) {
                            zzsqVar = zzsqVar2;
                            z2 = false;
                            zZze = true;
                            break;
                        }
                        i5++;
                    }
                } else {
                    z2 = true;
                    break;
                }
                int i6 = true != zZze ? 3 : 4;
                int i7 = true != zzsqVar.zzf(zzadVar) ? 8 : 16;
                int i8 = true != zzsqVar.zzg ? 0 : 64;
                int i9 = true != z2 ? 0 : 128;
                if (zzen.zza >= 26 && "video/dolby-vision".equals(zzadVar.zzo) && !zzaag.zza(this.zze)) {
                    i9 = 256;
                }
                if (zZze) {
                    List listZzaX2 = zzaX(this.zze, zztaVar, zzadVar, z3, true);
                    if (!listZzaX2.isEmpty()) {
                        zzsq zzsqVar3 = (zzsq) zztl.zzf(listZzaX2, zzadVar).get(0);
                        if (zzsqVar3.zze(zzadVar) && zzsqVar3.zzf(zzadVar)) {
                            i4 = 32;
                        }
                    }
                }
                return i6 | i7 | i4 | i8 | i9;
            }
            i3 = 2;
        }
        return i3 | 128;
    }

    @Override // com.google.android.gms.internal.ads.zzsy
    protected final zzhy zzab(zzsq zzsqVar, zzad zzadVar, zzad zzadVar2) {
        int i3;
        int i4;
        zzhy zzhyVarZzb = zzsqVar.zzb(zzadVar, zzadVar2);
        int i5 = zzhyVarZzb.zze;
        zzaah zzaahVar = this.zzk;
        zzaahVar.getClass();
        if (zzadVar2.zzu > zzaahVar.zza || zzadVar2.zzv > zzaahVar.zzb) {
            i5 |= 256;
        }
        if (zzae(zzsqVar, zzadVar2) > zzaahVar.zzc) {
            i5 |= 64;
        }
        String str = zzsqVar.zza;
        if (i5 != 0) {
            i4 = i5;
            i3 = 0;
        } else {
            i3 = zzhyVarZzb.zzd;
            i4 = 0;
        }
        return new zzhy(str, zzadVar, zzadVar2, i3, i4);
    }

    @Override // com.google.android.gms.internal.ads.zzsy
    @Nullable
    protected final zzhy zzac(zzkj zzkjVar) throws zzig {
        zzhy zzhyVarZzac = super.zzac(zzkjVar);
        zzad zzadVar = zzkjVar.zza;
        zzadVar.getClass();
        this.zzg.zzf(zzadVar, zzhyVarZzac);
        return zzhyVarZzac;
    }

    @Override // com.google.android.gms.internal.ads.zzsy
    protected final zzsk zzaf(zzsq zzsqVar, zzad zzadVar, @Nullable MediaCrypto mediaCrypto, float f3) {
        Point pointZza;
        int i3;
        int i4;
        int iZzad;
        zzad[] zzadVarArrZzT = zzT();
        int length = zzadVarArrZzT.length;
        int iZzae = zzae(zzsqVar, zzadVar);
        int iMax = zzadVar.zzu;
        int iMax2 = zzadVar.zzv;
        if (length != 1) {
            boolean z2 = false;
            for (int i5 = 0; i5 < length; i5++) {
                zzad zzadVarZzaf = zzadVarArrZzT[i5];
                if (zzadVar.zzB != null && zzadVarZzaf.zzB == null) {
                    zzab zzabVarZzb = zzadVarZzaf.zzb();
                    zzabVarZzb.zzB(zzadVar.zzB);
                    zzadVarZzaf = zzabVarZzb.zzaf();
                }
                if (zzsqVar.zzb(zzadVar, zzadVarZzaf).zzd != 0) {
                    int i6 = zzadVarZzaf.zzu;
                    z2 |= i6 == -1 || zzadVarZzaf.zzv == -1;
                    iMax = Math.max(iMax, i6);
                    iMax2 = Math.max(iMax2, zzadVarZzaf.zzv);
                    iZzae = Math.max(iZzae, zzae(zzsqVar, zzadVarZzaf));
                }
            }
            if (z2) {
                zzdt.zzf("MediaCodecVideoRenderer", "Resolutions unknown. Codec max resolution: " + iMax + "x" + iMax2);
                int i7 = zzadVar.zzv;
                int i8 = zzadVar.zzu;
                boolean z3 = i7 > i8;
                int i9 = z3 ? i7 : i8;
                if (true == z3) {
                    i7 = i8;
                }
                int[] iArr = zzb;
                int i10 = 0;
                while (true) {
                    if (i10 < 9) {
                        float f4 = i7;
                        float f5 = i9;
                        int i11 = iArr[i10];
                        int[] iArr2 = iArr;
                        float f6 = i11;
                        if (i11 > i9 && (i3 = (int) (f6 * (f4 / f5))) > i7) {
                            int i12 = true != z3 ? i11 : i3;
                            if (true != z3) {
                                i11 = i3;
                            }
                            pointZza = zzsqVar.zza(i12, i11);
                            float f7 = zzadVar.zzw;
                            if (pointZza != null) {
                                if (zzsqVar.zzg(pointZza.x, pointZza.y, f7)) {
                                    break;
                                }
                            }
                            i10++;
                            z3 = z3;
                            iArr = iArr2;
                            i7 = i7;
                        }
                    }
                    pointZza = null;
                    break;
                }
                if (pointZza != null) {
                    iMax = Math.max(iMax, pointZza.x);
                    iMax2 = Math.max(iMax2, pointZza.y);
                    zzab zzabVarZzb2 = zzadVar.zzb();
                    zzabVarZzb2.zzae(iMax);
                    zzabVarZzb2.zzJ(iMax2);
                    iZzae = Math.max(iZzae, zzad(zzsqVar, zzabVarZzb2.zzaf()));
                    zzdt.zzf("MediaCodecVideoRenderer", "Codec max resolution adjusted to: " + iMax + "x" + iMax2);
                }
            }
        } else if (iZzae != -1 && (iZzad = zzad(zzsqVar, zzadVar)) != -1) {
            iZzae = Math.min((int) (iZzae * 1.5f), iZzad);
        }
        String str = zzsqVar.zzc;
        zzaah zzaahVar = new zzaah(iMax, iMax2, iZzae);
        this.zzk = zzaahVar;
        boolean z4 = this.zzh;
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", str);
        mediaFormat.setInteger("width", zzadVar.zzu);
        mediaFormat.setInteger("height", zzadVar.zzv);
        zzdw.zzb(mediaFormat, zzadVar.zzr);
        float f8 = zzadVar.zzw;
        if (f8 != -1.0f) {
            mediaFormat.setFloat("frame-rate", f8);
        }
        zzdw.zza(mediaFormat, "rotation-degrees", zzadVar.zzx);
        zzm zzmVar = zzadVar.zzB;
        if (zzmVar != null) {
            zzdw.zza(mediaFormat, "color-transfer", zzmVar.zzd);
            zzdw.zza(mediaFormat, "color-standard", zzmVar.zzb);
            zzdw.zza(mediaFormat, "color-range", zzmVar.zzc);
            byte[] bArr = zzmVar.zze;
            if (bArr != null) {
                mediaFormat.setByteBuffer("hdr-static-info", ByteBuffer.wrap(bArr));
            }
        }
        if ("video/dolby-vision".equals(zzadVar.zzo)) {
            int i13 = zztl.zza;
            Pair pairZza = zzdd.zza(zzadVar);
            if (pairZza != null) {
                zzdw.zza(mediaFormat, Scopes.PROFILE, ((Integer) pairZza.first).intValue());
            }
        }
        mediaFormat.setInteger("max-width", zzaahVar.zza);
        mediaFormat.setInteger("max-height", zzaahVar.zzb);
        zzdw.zza(mediaFormat, "max-input-size", zzaahVar.zzc);
        int i14 = zzen.zza;
        if (i14 >= 23) {
            mediaFormat.setInteger(HandleInvocationsFromAdViewer.KEY_DOWNLOAD_PRIORITY, 0);
            if (f3 != -1.0f) {
                mediaFormat.setFloat("operating-rate", f3);
            }
        }
        if (z4) {
            mediaFormat.setInteger("no-post-process", 1);
            i4 = 0;
            mediaFormat.setInteger("auto-frc", 0);
        } else {
            i4 = 0;
        }
        if (i14 >= 35) {
            mediaFormat.setInteger("importance", Math.max(i4, -this.zzF));
        }
        Surface surfaceZzaW = zzaW(zzsqVar);
        if (this.zzn != null && !zzen.zzK(this.zze)) {
            mediaFormat.setInteger("allow-frame-drop", 0);
        }
        return zzsk.zzb(zzsqVar, mediaFormat, zzadVar, surfaceZzaW, null);
    }

    @Override // com.google.android.gms.internal.ads.zzsy
    protected final List zzag(zzta zztaVar, zzad zzadVar, boolean z2) throws zztf {
        return zztl.zzf(zzaX(this.zze, zztaVar, zzadVar, false, false), zzadVar);
    }

    @Override // com.google.android.gms.internal.ads.zzsy
    @TargetApi(29)
    protected final void zzaj(zzhm zzhmVar) throws zzig {
        if (this.zzm) {
            ByteBuffer byteBuffer = zzhmVar.zzf;
            byteBuffer.getClass();
            if (byteBuffer.remaining() >= 7) {
                byte b3 = byteBuffer.get();
                short s2 = byteBuffer.getShort();
                short s3 = byteBuffer.getShort();
                byte b4 = byteBuffer.get();
                byte b5 = byteBuffer.get();
                byteBuffer.position(0);
                if (b3 == -75 && s2 == 60 && s3 == 1 && b4 == 4) {
                    if (b5 == 0 || b5 == 1) {
                        byte[] bArr = new byte[byteBuffer.remaining()];
                        byteBuffer.get(bArr);
                        byteBuffer.position(0);
                        zzsn zzsnVarZzaz = zzaz();
                        zzsnVarZzaz.getClass();
                        Bundle bundle = new Bundle();
                        bundle.putByteArray("hdr10-plus-info", bArr);
                        zzsnVarZzaz.zzq(bundle);
                    }
                }
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzsy
    protected final void zzak(Exception exc) {
        zzdt.zzd("MediaCodecVideoRenderer", "Video codec error", exc);
        this.zzg.zzs(exc);
    }

    @Override // com.google.android.gms.internal.ads.zzsy
    protected final void zzal(String str, zzsk zzskVar, long j3, long j4) {
        this.zzg.zza(str, j3, j4);
        this.zzl = zzaU(str);
        zzsq zzsqVarZzaB = zzaB();
        zzsqVarZzaB.getClass();
        boolean z2 = false;
        if (zzen.zza >= 29 && MimeTypes.VIDEO_VP9.equals(zzsqVarZzaB.zzb)) {
            for (MediaCodecInfo.CodecProfileLevel codecProfileLevel : zzsqVarZzaB.zzh()) {
                if (codecProfileLevel.profile == 16384) {
                    z2 = true;
                    break;
                }
            }
        }
        this.zzm = z2;
    }

    @Override // com.google.android.gms.internal.ads.zzsy
    protected final void zzam(String str) {
        this.zzg.zzb(str);
    }

    @Override // com.google.android.gms.internal.ads.zzsy
    protected final void zzan(zzad zzadVar, @Nullable MediaFormat mediaFormat) {
        zzsn zzsnVarZzaz = zzaz();
        if (zzsnVarZzaz != null) {
            zzsnVarZzaz.zzr(this.zzu);
        }
        mediaFormat.getClass();
        boolean z2 = mediaFormat.containsKey("crop-right") && mediaFormat.containsKey("crop-left") && mediaFormat.containsKey("crop-bottom") && mediaFormat.containsKey("crop-top");
        int integer = z2 ? (mediaFormat.getInteger("crop-right") - mediaFormat.getInteger("crop-left")) + 1 : mediaFormat.getInteger("width");
        int integer2 = z2 ? (mediaFormat.getInteger("crop-bottom") - mediaFormat.getInteger("crop-top")) + 1 : mediaFormat.getInteger("height");
        float integer3 = zzadVar.zzy;
        if (zzen.zza >= 30 && mediaFormat.containsKey("sar-width") && mediaFormat.containsKey("sar-height")) {
            integer3 = mediaFormat.getInteger("sar-width") / mediaFormat.getInteger("sar-height");
        }
        int i3 = zzadVar.zzx;
        if (i3 == 90 || i3 == 270) {
            integer3 = 1.0f / integer3;
            int i4 = integer2;
            integer2 = integer;
            integer = i4;
        }
        this.zzD = new zzci(integer, integer2, integer3);
        zzabl zzablVar = this.zzn;
        if (zzablVar == null || !this.zzK) {
            this.zzi.zzl(zzadVar.zzw);
        } else {
            zzab zzabVarZzb = zzadVar.zzb();
            zzabVarZzb.zzae(integer);
            zzabVarZzb.zzJ(integer2);
            zzabVarZzb.zzV(integer3);
            zzablVar.zzj(1, zzabVarZzb.zzaf());
        }
        this.zzK = false;
    }

    protected final void zzao(zzsn zzsnVar, int i3, long j3, long j4) {
        Trace.beginSection("releaseOutputBuffer");
        zzsnVar.zzn(i3, j4);
        Trace.endSection();
        ((zzsy) this).zza.zze++;
        this.zzy = 0;
        if (this.zzn == null) {
            zzci zzciVar = this.zzD;
            if (!zzciVar.equals(zzci.zza) && !zzciVar.equals(this.zzE)) {
                this.zzE = zzciVar;
                this.zzg.zzt(zzciVar);
            }
            if (!this.zzi.zzp() || this.zzq == null) {
                return;
            }
            zzaZ();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzsy
    protected final void zzap() {
        zzabl zzablVar = this.zzn;
        if (zzablVar != null) {
            zzablVar.zzu(zzaw(), zzav(), -this.zzI, zzf());
        } else {
            this.zzi.zzf();
        }
        this.zzK = true;
    }

    @Override // com.google.android.gms.internal.ads.zzsy
    protected final boolean zzar(long j3, long j4, @Nullable zzsn zzsnVar, @Nullable ByteBuffer byteBuffer, int i3, int i4, int i5, long j5, boolean z2, boolean z3, zzad zzadVar) throws zzig {
        boolean z4;
        zzsnVar.getClass();
        long jZzav = j5 - zzav();
        zzabl zzablVar = this.zzn;
        if (zzablVar == null) {
            int iZza = this.zzi.zza(j5, j3, j4, zzaw(), z3, this.zzj);
            if (iZza == 4) {
                return false;
            }
            if (z2 && !z3) {
                zzaQ(zzsnVar, i3, jZzav);
                return true;
            }
            if (this.zzq == null) {
                if (this.zzj.zzc() >= 30000) {
                    return false;
                }
                zzaQ(zzsnVar, i3, jZzav);
                zzaS(this.zzj.zzc());
                return true;
            }
            if (iZza == 0) {
                zzao(zzsnVar, i3, jZzav, zzi().zzc());
                zzaS(this.zzj.zzc());
                return true;
            }
            if (iZza == 1) {
                zzaan zzaanVar = this.zzj;
                long jZzd = zzaanVar.zzd();
                long jZzc = zzaanVar.zzc();
                if (jZzd == this.zzC) {
                    zzaQ(zzsnVar, i3, jZzav);
                } else {
                    zzao(zzsnVar, i3, jZzav, jZzd);
                }
                zzaS(jZzc);
                this.zzC = jZzd;
                return true;
            }
            if (iZza == 2) {
                Trace.beginSection("dropVideoBuffer");
                zzsnVar.zzo(i3, false);
                Trace.endSection();
                zzaR(0, 1);
                zzaS(this.zzj.zzc());
                return true;
            }
            if (iZza != 3) {
                if (iZza == 5) {
                    return false;
                }
                throw new IllegalStateException(String.valueOf(iZza));
            }
            zzaQ(zzsnVar, i3, jZzav);
            zzaS(this.zzj.zzc());
            return true;
        }
        try {
            z4 = false;
            try {
                return zzablVar.zzx(j5 + (-this.zzI), z3, j3, j4, new zzaaf(this, zzsnVar, i3, jZzav));
            } catch (zzabk e3) {
                e = e3;
                throw zzcY(e, e.zza, z4, 7001);
            }
        } catch (zzabk e4) {
            e = e4;
            z4 = false;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzsy
    protected final int zzau(zzhm zzhmVar) {
        int i3 = zzen.zza;
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.zzhw, com.google.android.gms.internal.ads.zzln
    public final void zzt() {
        zzabl zzablVar = this.zzn;
        if (zzablVar != null) {
            zzablVar.zzf();
        } else {
            this.zzi.zzb();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzsy, com.google.android.gms.internal.ads.zzhw, com.google.android.gms.internal.ads.zzli
    public final void zzu(int i3, @Nullable Object obj) throws zzig {
        if (i3 == 1) {
            Surface surface = obj instanceof Surface ? (Surface) obj : null;
            if (this.zzq == surface) {
                if (surface != null) {
                    zzaY();
                    Surface surface2 = this.zzq;
                    if (surface2 == null || !this.zzt) {
                        return;
                    }
                    this.zzg.zzq(surface2);
                    return;
                }
                return;
            }
            this.zzq = surface;
            if (this.zzn == null) {
                this.zzi.zzm(surface);
            }
            this.zzt = false;
            int iZzcV = zzcV();
            zzsn zzsnVarZzaz = zzaz();
            if (zzsnVarZzaz != null && this.zzn == null) {
                zzsq zzsqVarZzaB = zzaB();
                zzsqVarZzaB.getClass();
                boolean zZzbb = zzbb(zzsqVarZzaB);
                int i4 = zzen.zza;
                if (i4 < 23 || !zZzbb || this.zzl) {
                    zzaG();
                    zzaC();
                } else {
                    Surface surfaceZzaW = zzaW(zzsqVarZzaB);
                    if (i4 >= 23 && surfaceZzaW != null) {
                        zzsnVarZzaz.zzp(surfaceZzaW);
                    } else {
                        if (i4 < 35) {
                            throw new IllegalStateException();
                        }
                        zzsnVarZzaz.zzi();
                    }
                }
            }
            if (surface == null) {
                this.zzE = null;
                zzabl zzablVar = this.zzn;
                if (zzablVar != null) {
                    zzablVar.zze();
                    return;
                }
                return;
            }
            zzaY();
            if (iZzcV == 2) {
                zzabl zzablVar2 = this.zzn;
                if (zzablVar2 != null) {
                    zzablVar2.zzi(true);
                    return;
                } else {
                    this.zzi.zzc(true);
                    return;
                }
            }
            return;
        }
        if (i3 == 7) {
            obj.getClass();
            zzaam zzaamVar = (zzaam) obj;
            this.zzH = zzaamVar;
            zzabl zzablVar3 = this.zzn;
            if (zzablVar3 != null) {
                zzablVar3.zzw(zzaamVar);
                return;
            }
            return;
        }
        if (i3 == 10) {
            obj.getClass();
            int iIntValue = ((Integer) obj).intValue();
            if (this.zzG != iIntValue) {
                this.zzG = iIntValue;
                return;
            }
            return;
        }
        if (i3 == 16) {
            obj.getClass();
            this.zzF = ((Integer) obj).intValue();
            zzsn zzsnVarZzaz2 = zzaz();
            if (zzsnVarZzaz2 == null || zzen.zza < 35) {
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putInt("importance", Math.max(0, -this.zzF));
            zzsnVarZzaz2.zzq(bundle);
            return;
        }
        if (i3 == 4) {
            obj.getClass();
            int iIntValue2 = ((Integer) obj).intValue();
            this.zzu = iIntValue2;
            zzsn zzsnVarZzaz3 = zzaz();
            if (zzsnVarZzaz3 != null) {
                zzsnVarZzaz3.zzr(iIntValue2);
                return;
            }
            return;
        }
        if (i3 == 5) {
            obj.getClass();
            int iIntValue3 = ((Integer) obj).intValue();
            this.zzv = iIntValue3;
            zzabl zzablVar4 = this.zzn;
            if (zzablVar4 != null) {
                zzablVar4.zzq(iIntValue3);
                return;
            } else {
                this.zzi.zzj(iIntValue3);
                return;
            }
        }
        if (i3 == 13) {
            obj.getClass();
            List list = (List) obj;
            this.zzp = list;
            zzabl zzablVar5 = this.zzn;
            if (zzablVar5 != null) {
                zzablVar5.zzv(list);
                return;
            }
            return;
        }
        if (i3 != 14) {
            super.zzu(i3, obj);
            return;
        }
        obj.getClass();
        zzee zzeeVar = (zzee) obj;
        if (zzeeVar.zzb() == 0 || zzeeVar.zza() == 0) {
            return;
        }
        this.zzs = zzeeVar;
        zzabl zzablVar6 = this.zzn;
        if (zzablVar6 != null) {
            Surface surface3 = this.zzq;
            zzdb.zzb(surface3);
            zzablVar6.zzs(surface3, zzeeVar);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzsy, com.google.android.gms.internal.ads.zzhw
    protected final void zzx() {
        this.zzE = null;
        this.zzJ = C16907C.TIME_UNSET;
        zzabl zzablVar = this.zzn;
        if (zzablVar != null) {
            zzablVar.zzk();
        } else {
            this.zzi.zzd();
        }
        this.zzt = false;
        try {
            super.zzx();
        } finally {
            this.zzg.zzc(((zzsy) this).zza);
            this.zzg.zzt(zzci.zza);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzsy, com.google.android.gms.internal.ads.zzhw
    protected final void zzy(boolean z2, boolean z3) throws zzig {
        super.zzy(z2, z3);
        zzn();
        this.zzg.zze(((zzsy) this).zza);
        if (!this.zzo) {
            if (this.zzp != null && this.zzn == null) {
                zzzp zzzpVar = new zzzp(this.zze, this.zzi);
                zzzpVar.zzd(zzi());
                this.zzn = zzzpVar.zze().zzh();
            }
            this.zzo = true;
        }
        zzabl zzablVar = this.zzn;
        if (zzablVar == null) {
            this.zzi.zzk(zzi());
            this.zzi.zze(z3);
            return;
        }
        zzablVar.zzr(new zzaae(this), zzgey.zzb());
        zzaam zzaamVar = this.zzH;
        if (zzaamVar != null) {
            this.zzn.zzw(zzaamVar);
        }
        if (this.zzq != null && !this.zzs.equals(zzee.zza)) {
            this.zzn.zzs(this.zzq, this.zzs);
        }
        this.zzn.zzq(this.zzv);
        this.zzn.zzt(zzat());
        List list = this.zzp;
        if (list != null) {
            this.zzn.zzv(list);
        }
        this.zzn.zzl(z3);
    }

    @Override // com.google.android.gms.internal.ads.zzsy, com.google.android.gms.internal.ads.zzhw
    protected final void zzz(long j3, boolean z2) throws zzig {
        zzabl zzablVar = this.zzn;
        if (zzablVar != null) {
            zzablVar.zzg(true);
            this.zzn.zzu(zzaw(), zzav(), -this.zzI, zzf());
            this.zzK = true;
        }
        super.zzz(j3, z2);
        if (this.zzn == null) {
            this.zzi.zzi();
        }
        if (z2) {
            zzabl zzablVar2 = this.zzn;
            if (zzablVar2 != null) {
                zzablVar2.zzi(false);
            } else {
                this.zzi.zzc(false);
            }
        }
        this.zzy = 0;
    }
}
