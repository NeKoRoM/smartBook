package io.ktor.http;

import com.google.android.gms.ads.RequestConfiguration;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.Command;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.unity3d.ads.core.domain.AndroidInitializeBoldSDK;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000+\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0003\b\u008c\u0002\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\bR\u001a\u0010\u000e\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0010\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b\f\u0010\u000b\u001a\u0004\b\u000f\u0010\rR\u001a\u0010\u0012\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b\u000f\u0010\u000b\u001a\u0004\b\u0011\u0010\rR\u001a\u0010\u0015\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b\u0013\u0010\u000b\u001a\u0004\b\u0014\u0010\rR\u001a\u0010\u0018\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b\u0016\u0010\u000b\u001a\u0004\b\u0017\u0010\rR\u001a\u0010\u001b\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b\u0019\u0010\u000b\u001a\u0004\b\u001a\u0010\rR\u001a\u0010\u001e\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b\u001c\u0010\u000b\u001a\u0004\b\u001d\u0010\rR\u001a\u0010!\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b\u001f\u0010\u000b\u001a\u0004\b \u0010\rR\u001a\u0010$\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b\"\u0010\u000b\u001a\u0004\b#\u0010\rR\u001a\u0010&\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b%\u0010\u000b\u001a\u0004\b\u0013\u0010\rR\u001a\u0010(\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b'\u0010\u000b\u001a\u0004\b\u0016\u0010\rR\u001a\u0010*\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b)\u0010\u000b\u001a\u0004\b\u0019\u0010\rR\u001a\u0010,\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b+\u0010\u000b\u001a\u0004\b\u001c\u0010\rR\u001a\u0010.\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b-\u0010\u000b\u001a\u0004\b\u001f\u0010\rR\u001a\u00101\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b/\u0010\u000b\u001a\u0004\b0\u0010\rR\u001a\u00103\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b2\u0010\u000b\u001a\u0004\b\"\u0010\rR\u001a\u00106\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b4\u0010\u000b\u001a\u0004\b5\u0010\rR\u001a\u00109\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b7\u0010\u000b\u001a\u0004\b8\u0010\rR\u001a\u0010;\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b:\u0010\u000b\u001a\u0004\b%\u0010\rR\u001a\u0010=\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b<\u0010\u000b\u001a\u0004\b'\u0010\rR\u001a\u0010@\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b>\u0010\u000b\u001a\u0004\b?\u0010\rR\u001a\u0010B\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\bA\u0010\u000b\u001a\u0004\b)\u0010\rR\u001a\u0010E\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\bC\u0010\u000b\u001a\u0004\bD\u0010\rR\u001a\u0010H\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\bF\u0010\u000b\u001a\u0004\bG\u0010\rR\u001a\u0010K\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\bI\u0010\u000b\u001a\u0004\bJ\u0010\rR\u001a\u0010M\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\bL\u0010\u000b\u001a\u0004\b+\u0010\rR\u001a\u0010P\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\bN\u0010\u000b\u001a\u0004\bO\u0010\rR\u001a\u0010R\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\bQ\u0010\u000b\u001a\u0004\b-\u0010\rR\u001a\u0010U\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\bS\u0010\u000b\u001a\u0004\bT\u0010\rR\u001a\u0010X\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\bV\u0010\u000b\u001a\u0004\bW\u0010\rR\u001a\u0010Z\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\bY\u0010\u000b\u001a\u0004\b/\u0010\rR\u001a\u0010]\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b[\u0010\u000b\u001a\u0004\b\\\u0010\rR\u001a\u0010`\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b^\u0010\u000b\u001a\u0004\b_\u0010\rR\u001a\u0010c\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\ba\u0010\u000b\u001a\u0004\bb\u0010\rR\u001a\u0010e\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\bd\u0010\u000b\u001a\u0004\b2\u0010\rR\u001a\u0010g\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\bf\u0010\u000b\u001a\u0004\b4\u0010\rR\u001a\u0010j\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\bh\u0010\u000b\u001a\u0004\bi\u0010\rR\u001a\u0010m\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\bk\u0010\u000b\u001a\u0004\bl\u0010\rR\u001a\u0010o\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\bn\u0010\u000b\u001a\u0004\b7\u0010\rR\u001a\u0010q\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\bp\u0010\u000b\u001a\u0004\b:\u0010\rR\u001a\u0010s\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\br\u0010\u000b\u001a\u0004\b<\u0010\rR\u001a\u0010v\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\bt\u0010\u000b\u001a\u0004\bu\u0010\rR\u001a\u0010y\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\bw\u0010\u000b\u001a\u0004\bx\u0010\rR\u001a\u0010|\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\bz\u0010\u000b\u001a\u0004\b{\u0010\rR\u001a\u0010\u007f\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b}\u0010\u000b\u001a\u0004\b~\u0010\rR\u001d\u0010\u0082\u0001\u001a\u00020\u00048\u0006X\u0086D¢\u0006\u000e\n\u0005\b\u0080\u0001\u0010\u000b\u001a\u0005\b\u0081\u0001\u0010\rR\u001d\u0010\u0085\u0001\u001a\u00020\u00048\u0006X\u0086D¢\u0006\u000e\n\u0005\b\u0083\u0001\u0010\u000b\u001a\u0005\b\u0084\u0001\u0010\rR\u001d\u0010\u0088\u0001\u001a\u00020\u00048\u0006X\u0086D¢\u0006\u000e\n\u0005\b\u0086\u0001\u0010\u000b\u001a\u0005\b\u0087\u0001\u0010\rR\u001d\u0010\u008b\u0001\u001a\u00020\u00048\u0006X\u0086D¢\u0006\u000e\n\u0005\b\u0089\u0001\u0010\u000b\u001a\u0005\b\u008a\u0001\u0010\rR\u001d\u0010\u008e\u0001\u001a\u00020\u00048\u0006X\u0086D¢\u0006\u000e\n\u0005\b\u008c\u0001\u0010\u000b\u001a\u0005\b\u008d\u0001\u0010\rR\u001d\u0010\u0091\u0001\u001a\u00020\u00048\u0006X\u0086D¢\u0006\u000e\n\u0005\b\u008f\u0001\u0010\u000b\u001a\u0005\b\u0090\u0001\u0010\rR\u001d\u0010\u0094\u0001\u001a\u00020\u00048\u0006X\u0086D¢\u0006\u000e\n\u0005\b\u0092\u0001\u0010\u000b\u001a\u0005\b\u0093\u0001\u0010\rR\u001c\u0010\u0096\u0001\u001a\u00020\u00048\u0006X\u0086D¢\u0006\r\n\u0005\b\u0095\u0001\u0010\u000b\u001a\u0004\b>\u0010\rR\u001d\u0010\u0099\u0001\u001a\u00020\u00048\u0006X\u0086D¢\u0006\u000e\n\u0005\b\u0097\u0001\u0010\u000b\u001a\u0005\b\u0098\u0001\u0010\rR\u001c\u0010\u009b\u0001\u001a\u00020\u00048\u0006X\u0086D¢\u0006\r\n\u0005\b\u009a\u0001\u0010\u000b\u001a\u0004\bA\u0010\rR\u001d\u0010\u009e\u0001\u001a\u00020\u00048\u0006X\u0086D¢\u0006\u000e\n\u0005\b\u009c\u0001\u0010\u000b\u001a\u0005\b\u009d\u0001\u0010\rR\u001d\u0010¡\u0001\u001a\u00020\u00048\u0006X\u0086D¢\u0006\u000e\n\u0005\b\u009f\u0001\u0010\u000b\u001a\u0005\b \u0001\u0010\rR\u001d\u0010¤\u0001\u001a\u00020\u00048\u0006X\u0086D¢\u0006\u000e\n\u0005\b¢\u0001\u0010\u000b\u001a\u0005\b£\u0001\u0010\rR\u001d\u0010§\u0001\u001a\u00020\u00048\u0006X\u0086D¢\u0006\u000e\n\u0005\b¥\u0001\u0010\u000b\u001a\u0005\b¦\u0001\u0010\rR\u001c\u0010©\u0001\u001a\u00020\u00048\u0006X\u0086D¢\u0006\r\n\u0005\b¨\u0001\u0010\u000b\u001a\u0004\bC\u0010\rR\u001d\u0010¬\u0001\u001a\u00020\u00048\u0006X\u0086D¢\u0006\u000e\n\u0005\bª\u0001\u0010\u000b\u001a\u0005\b«\u0001\u0010\rR\u001d\u0010¯\u0001\u001a\u00020\u00048\u0006X\u0086D¢\u0006\u000e\n\u0005\b\u00ad\u0001\u0010\u000b\u001a\u0005\b®\u0001\u0010\rR\u001d\u0010²\u0001\u001a\u00020\u00048\u0006X\u0086D¢\u0006\u000e\n\u0005\b°\u0001\u0010\u000b\u001a\u0005\b±\u0001\u0010\rR\u001c\u0010´\u0001\u001a\u00020\u00048\u0006X\u0086D¢\u0006\r\n\u0005\b³\u0001\u0010\u000b\u001a\u0004\bF\u0010\rR\u001c\u0010¶\u0001\u001a\u00020\u00048\u0006X\u0086D¢\u0006\r\n\u0005\bµ\u0001\u0010\u000b\u001a\u0004\bI\u0010\rR\u001d\u0010¹\u0001\u001a\u00020\u00048\u0006X\u0086D¢\u0006\u000e\n\u0005\b·\u0001\u0010\u000b\u001a\u0005\b¸\u0001\u0010\rR\u001c\u0010»\u0001\u001a\u00020\u00048\u0006X\u0086D¢\u0006\r\n\u0005\bº\u0001\u0010\u000b\u001a\u0004\bL\u0010\rR\u001d\u0010¾\u0001\u001a\u00020\u00048\u0006X\u0086D¢\u0006\u000e\n\u0005\b¼\u0001\u0010\u000b\u001a\u0005\b½\u0001\u0010\rR\u001c\u0010À\u0001\u001a\u00020\u00048\u0006X\u0086D¢\u0006\r\n\u0005\b¿\u0001\u0010\u000b\u001a\u0004\bN\u0010\rR\u001d\u0010Ã\u0001\u001a\u00020\u00048\u0006X\u0086D¢\u0006\u000e\n\u0005\bÁ\u0001\u0010\u000b\u001a\u0005\bÂ\u0001\u0010\rR\u001d\u0010Æ\u0001\u001a\u00020\u00048\u0006X\u0086D¢\u0006\u000e\n\u0005\bÄ\u0001\u0010\u000b\u001a\u0005\bÅ\u0001\u0010\rR\u001d\u0010É\u0001\u001a\u00020\u00048\u0006X\u0086D¢\u0006\u000e\n\u0005\bÇ\u0001\u0010\u000b\u001a\u0005\bÈ\u0001\u0010\rR\u001d\u0010Ì\u0001\u001a\u00020\u00048\u0006X\u0086D¢\u0006\u000e\n\u0005\bÊ\u0001\u0010\u000b\u001a\u0005\bË\u0001\u0010\rR\u001d\u0010Ï\u0001\u001a\u00020\u00048\u0006X\u0086D¢\u0006\u000e\n\u0005\bÍ\u0001\u0010\u000b\u001a\u0005\bÎ\u0001\u0010\rR\u001c\u0010Ñ\u0001\u001a\u00020\u00048\u0006X\u0086D¢\u0006\r\n\u0005\bÐ\u0001\u0010\u000b\u001a\u0004\bQ\u0010\rR\u001c\u0010Ó\u0001\u001a\u00020\u00048\u0006X\u0086D¢\u0006\r\n\u0005\bÒ\u0001\u0010\u000b\u001a\u0004\bV\u0010\rR\u001c\u0010Õ\u0001\u001a\u00020\u00048\u0006X\u0086D¢\u0006\r\n\u0005\bÔ\u0001\u0010\u000b\u001a\u0004\bY\u0010\rR\u001c\u0010×\u0001\u001a\u00020\u00048\u0006X\u0086D¢\u0006\r\n\u0005\bÖ\u0001\u0010\u000b\u001a\u0004\b[\u0010\rR\u001d\u0010Ú\u0001\u001a\u00020\u00048\u0006X\u0086D¢\u0006\u000e\n\u0005\bØ\u0001\u0010\u000b\u001a\u0005\bÙ\u0001\u0010\rR\u001c\u0010Ü\u0001\u001a\u00020\u00048\u0006X\u0086D¢\u0006\r\n\u0005\bÛ\u0001\u0010\u000b\u001a\u0004\b^\u0010\rR\u001d\u0010ß\u0001\u001a\u00020\u00048\u0006X\u0086D¢\u0006\u000e\n\u0005\bÝ\u0001\u0010\u000b\u001a\u0005\bÞ\u0001\u0010\rR\u001d\u0010â\u0001\u001a\u00020\u00048\u0006X\u0086D¢\u0006\u000e\n\u0005\bà\u0001\u0010\u000b\u001a\u0005\bá\u0001\u0010\rR\u001d\u0010å\u0001\u001a\u00020\u00048\u0006X\u0086D¢\u0006\u000e\n\u0005\bã\u0001\u0010\u000b\u001a\u0005\bä\u0001\u0010\rR\u001d\u0010è\u0001\u001a\u00020\u00048\u0006X\u0086D¢\u0006\u000e\n\u0005\bæ\u0001\u0010\u000b\u001a\u0005\bç\u0001\u0010\rR\u001d\u0010ë\u0001\u001a\u00020\u00048\u0006X\u0086D¢\u0006\u000e\n\u0005\bé\u0001\u0010\u000b\u001a\u0005\bê\u0001\u0010\rR\u001d\u0010î\u0001\u001a\u00020\u00048\u0006X\u0086D¢\u0006\u000e\n\u0005\bì\u0001\u0010\u000b\u001a\u0005\bí\u0001\u0010\rR\u001d\u0010ñ\u0001\u001a\u00020\u00048\u0006X\u0086D¢\u0006\u000e\n\u0005\bï\u0001\u0010\u000b\u001a\u0005\bð\u0001\u0010\rR\u001d\u0010ô\u0001\u001a\u00020\u00048\u0006X\u0086D¢\u0006\u000e\n\u0005\bò\u0001\u0010\u000b\u001a\u0005\bó\u0001\u0010\rR\u001d\u0010÷\u0001\u001a\u00020\u00048\u0006X\u0086D¢\u0006\u000e\n\u0005\bõ\u0001\u0010\u000b\u001a\u0005\bö\u0001\u0010\rR\u001d\u0010ú\u0001\u001a\u00020\u00048\u0006X\u0086D¢\u0006\u000e\n\u0005\bø\u0001\u0010\u000b\u001a\u0005\bù\u0001\u0010\rR\u001d\u0010ý\u0001\u001a\u00020\u00048\u0006X\u0086D¢\u0006\u000e\n\u0005\bû\u0001\u0010\u000b\u001a\u0005\bü\u0001\u0010\rR\u001d\u0010\u0080\u0002\u001a\u00020\u00048\u0006X\u0086D¢\u0006\u000e\n\u0005\bþ\u0001\u0010\u000b\u001a\u0005\bÿ\u0001\u0010\rR\u001d\u0010\u0083\u0002\u001a\u00020\u00048\u0006X\u0086D¢\u0006\u000e\n\u0005\b\u0081\u0002\u0010\u000b\u001a\u0005\b\u0082\u0002\u0010\rR\u001d\u0010\u0086\u0002\u001a\u00020\u00048\u0006X\u0086D¢\u0006\u000e\n\u0005\b\u0084\u0002\u0010\u000b\u001a\u0005\b\u0085\u0002\u0010\rR\u001d\u0010\u0089\u0002\u001a\u00020\u00048\u0006X\u0086D¢\u0006\u000e\n\u0005\b\u0087\u0002\u0010\u000b\u001a\u0005\b\u0088\u0002\u0010\rR\u001d\u0010\u008c\u0002\u001a\u00020\u00048\u0006X\u0086D¢\u0006\u000e\n\u0005\b\u008a\u0002\u0010\u000b\u001a\u0005\b\u008b\u0002\u0010\rR\u001d\u0010\u008f\u0002\u001a\u00020\u00048\u0006X\u0086D¢\u0006\u000e\n\u0005\b\u008d\u0002\u0010\u000b\u001a\u0005\b\u008e\u0002\u0010\rR\u001d\u0010\u0092\u0002\u001a\u00020\u00048\u0006X\u0086D¢\u0006\u000e\n\u0005\b\u0090\u0002\u0010\u000b\u001a\u0005\b\u0091\u0002\u0010\rR\u001e\u0010\u0096\u0002\u001a\t\u0012\u0004\u0012\u00020\u00040\u0093\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0094\u0002\u0010\u0095\u0002R\"\u0010\u009b\u0002\u001a\t\u0012\u0004\u0012\u00020\u00040\u0097\u00028\u0006¢\u0006\u000f\n\u0006\b\u0098\u0002\u0010\u0099\u0002\u001a\u0005\bS\u0010\u009a\u0002¨\u0006\u009c\u0002"}, m150671d2 = {"Lio/ktor/http/HttpHeaders;", "", "<init>", "()V", "", "name", "", "a", "(Ljava/lang/String;)V", "value", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "c", "()Ljava/lang/String;", "Accept", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "AcceptCharset", "getAcceptEncoding", "AcceptEncoding", "e", "getAcceptLanguage", "AcceptLanguage", "f", "getAcceptRanges", "AcceptRanges", "g", "getAge", "Age", "h", "getAllow", "Allow", "i", "getALPN", "ALPN", "j", "getAuthenticationInfo", "AuthenticationInfo", CampaignEx.JSON_KEY_AD_K, ru.yoomoney.sdk.auth.net.HttpHeaders.AUTHORIZATION, "l", "CacheControl", "m", "Connection", C13832nb.f102296q, "ContentDisposition", "o", "ContentEncoding", TtmlNode.TAG_P, "getContentLanguage", "ContentLanguage", CampaignEx.JSON_KEY_AD_Q, "ContentLength", "r", "getContentLocation", "ContentLocation", "s", "getContentRange", "ContentRange", "t", "ContentType", "u", "Cookie", "v", "getDASL", "DASL", "w", "Date", "x", "getDAV", "DAV", "y", "getDepth", "Depth", "z", "getDestination", "Destination", "A", Command.HTTP_HEADER_ETAG, "B", "getExpect", "Expect", "C", "Expires", "D", "getFrom", "From", "E", "getForwarded", "Forwarded", "F", "Host", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "getHTTP2Settings", "HTTP2Settings", "H", "getIf", "If", "I", "getIfMatch", "IfMatch", "J", "IfModifiedSince", "K", "IfNoneMatch", "L", "getIfRange", "IfRange", "M", "getIfScheduleTagMatch", "IfScheduleTagMatch", "N", "IfUnmodifiedSince", "O", "LastModified", "P", ru.yoomoney.sdk.auth.net.HttpHeaders.LOCATION, "Q", "getLockToken", "LockToken", "R", "getLink", "Link", "S", "getMaxForwards", "MaxForwards", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "getMIMEVersion", "MIMEVersion", "U", "getOrderingType", "OrderingType", "V", "getOrigin", "Origin", "W", "getOverwrite", "Overwrite", "X", "getPosition", "Position", "Y", "getPragma", "Pragma", "Z", "getPrefer", "Prefer", "a0", "getPreferenceApplied", "PreferenceApplied", "b0", "ProxyAuthenticate", "c0", "getProxyAuthenticationInfo", "ProxyAuthenticationInfo", "d0", "ProxyAuthorization", "e0", "getPublicKeyPins", "PublicKeyPins", "f0", "getPublicKeyPinsReportOnly", "PublicKeyPinsReportOnly", "g0", "getRange", Command.HTTP_HEADER_RANGE, "h0", "getReferrer", "Referrer", "i0", "RetryAfter", "j0", "getScheduleReply", "ScheduleReply", "k0", "getScheduleTag", "ScheduleTag", "l0", "getSecWebSocketAccept", "SecWebSocketAccept", "m0", "SecWebSocketExtensions", "n0", "SecWebSocketKey", "o0", "getSecWebSocketProtocol", "SecWebSocketProtocol", "p0", "SecWebSocketVersion", "q0", "getServer", "Server", "r0", "SetCookie", "s0", "getSLUG", "SLUG", "t0", "getStrictTransportSecurity", "StrictTransportSecurity", "u0", "getTE", "TE", "v0", "getTimeout", AndroidInitializeBoldSDK.MSG_TIMEOUT, "w0", "getTrailer", "Trailer", "x0", "TransferEncoding", "y0", "Upgrade", "z0", "UserAgent", "A0", "Vary", "B0", "getVia", "Via", "C0", "Warning", "D0", "getWWWAuthenticate", "WWWAuthenticate", "E0", "getAccessControlAllowOrigin", "AccessControlAllowOrigin", "F0", "getAccessControlAllowMethods", "AccessControlAllowMethods", "G0", "getAccessControlAllowCredentials", "AccessControlAllowCredentials", "H0", "getAccessControlAllowHeaders", "AccessControlAllowHeaders", "I0", "getAccessControlRequestMethod", "AccessControlRequestMethod", "J0", "getAccessControlRequestHeaders", "AccessControlRequestHeaders", "K0", "getAccessControlExposeHeaders", "AccessControlExposeHeaders", "L0", "getAccessControlMaxAge", "AccessControlMaxAge", "M0", "getXHttpMethodOverride", "XHttpMethodOverride", "N0", "getXForwardedHost", "XForwardedHost", "O0", "getXForwardedServer", "XForwardedServer", "P0", "getXForwardedProto", "XForwardedProto", "Q0", "getXForwardedFor", "XForwardedFor", "R0", "getXForwardedPort", "XForwardedPort", "S0", "getXRequestId", "XRequestId", "T0", "getXCorrelationId", "XCorrelationId", "U0", "getXTotalCount", "XTotalCount", "", "V0", "[Ljava/lang/String;", "UnsafeHeadersArray", "", "W0", "Ljava/util/List;", "()Ljava/util/List;", "UnsafeHeadersList", "ktor-http"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class HttpHeaders {

    /* JADX INFO: renamed from: V0, reason: from kotlin metadata */
    private static final String[] UnsafeHeadersArray;

    /* JADX INFO: renamed from: W0, reason: from kotlin metadata */
    private static final List UnsafeHeadersList;

    /* JADX INFO: renamed from: a */
    public static final HttpHeaders f167841a = new HttpHeaders();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private static final String Accept = "Accept";

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private static final String AcceptCharset = "Accept-Charset";

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private static final String AcceptEncoding = "Accept-Encoding";

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private static final String AcceptLanguage = ru.yoomoney.sdk.auth.net.HttpHeaders.ACCEPT_LANGUAGE;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private static final String AcceptRanges = "Accept-Ranges";

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private static final String Age = "Age";

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private static final String Allow = "Allow";

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private static final String ALPN = "ALPN";

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private static final String AuthenticationInfo = "Authentication-Info";

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private static final String Authorization = ru.yoomoney.sdk.auth.net.HttpHeaders.AUTHORIZATION;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private static final String CacheControl = "Cache-Control";

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private static final String Connection = "Connection";

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private static final String ContentDisposition = "Content-Disposition";

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private static final String ContentEncoding = "Content-Encoding";

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private static final String ContentLanguage = "Content-Language";

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private static final String ContentLength = "Content-Length";

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private static final String ContentLocation = "Content-Location";

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private static final String ContentRange = "Content-Range";

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    private static final String ContentType = "Content-Type";

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    private static final String Cookie = "Cookie";

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    private static final String DASL = "DASL";

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    private static final String Date = "Date";

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    private static final String DAV = "DAV";

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    private static final String Depth = "Depth";

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    private static final String Destination = "Destination";

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private static final String ETag = Command.HTTP_HEADER_ETAG;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private static final String Expect = "Expect";

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    private static final String Expires = "Expires";

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    private static final String From = "From";

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    private static final String Forwarded = "Forwarded";

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    private static final String Host = "Host";

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    private static final String HTTP2Settings = "HTTP2-Settings";

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private static final String If = "If";

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    private static final String IfMatch = "If-Match";

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    private static final String IfModifiedSince = "If-Modified-Since";

    /* JADX INFO: renamed from: K, reason: from kotlin metadata */
    private static final String IfNoneMatch = "If-None-Match";

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    private static final String IfRange = "If-Range";

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    private static final String IfScheduleTagMatch = "If-Schedule-Tag-Match";

    /* JADX INFO: renamed from: N, reason: from kotlin metadata */
    private static final String IfUnmodifiedSince = "If-Unmodified-Since";

    /* JADX INFO: renamed from: O, reason: from kotlin metadata */
    private static final String LastModified = "Last-Modified";

    /* JADX INFO: renamed from: P, reason: from kotlin metadata */
    private static final String Location = ru.yoomoney.sdk.auth.net.HttpHeaders.LOCATION;

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
    private static final String LockToken = "Lock-Token";

    /* JADX INFO: renamed from: R, reason: from kotlin metadata */
    private static final String Link = "Link";

    /* JADX INFO: renamed from: S, reason: from kotlin metadata */
    private static final String MaxForwards = "Max-Forwards";

    /* JADX INFO: renamed from: T, reason: from kotlin metadata */
    private static final String MIMEVersion = "MIME-Version";

    /* JADX INFO: renamed from: U, reason: from kotlin metadata */
    private static final String OrderingType = "Ordering-Type";

    /* JADX INFO: renamed from: V, reason: from kotlin metadata */
    private static final String Origin = "Origin";

    /* JADX INFO: renamed from: W, reason: from kotlin metadata */
    private static final String Overwrite = "Overwrite";

    /* JADX INFO: renamed from: X, reason: from kotlin metadata */
    private static final String Position = "Position";

    /* JADX INFO: renamed from: Y, reason: from kotlin metadata */
    private static final String Pragma = "Pragma";

    /* JADX INFO: renamed from: Z, reason: from kotlin metadata */
    private static final String Prefer = "Prefer";

    /* JADX INFO: renamed from: a0, reason: from kotlin metadata */
    private static final String PreferenceApplied = "Preference-Applied";

    /* JADX INFO: renamed from: b0, reason: from kotlin metadata */
    private static final String ProxyAuthenticate = "Proxy-Authenticate";

    /* JADX INFO: renamed from: c0, reason: from kotlin metadata */
    private static final String ProxyAuthenticationInfo = "Proxy-Authentication-Info";

    /* JADX INFO: renamed from: d0, reason: from kotlin metadata */
    private static final String ProxyAuthorization = "Proxy-Authorization";

    /* JADX INFO: renamed from: e0, reason: from kotlin metadata */
    private static final String PublicKeyPins = "Public-Key-Pins";

    /* JADX INFO: renamed from: f0, reason: from kotlin metadata */
    private static final String PublicKeyPinsReportOnly = "Public-Key-Pins-Report-Only";

    /* JADX INFO: renamed from: g0, reason: from kotlin metadata */
    private static final String Range = Command.HTTP_HEADER_RANGE;

    /* JADX INFO: renamed from: h0, reason: from kotlin metadata */
    private static final String Referrer = "Referer";

    /* JADX INFO: renamed from: i0, reason: from kotlin metadata */
    private static final String RetryAfter = "Retry-After";

    /* JADX INFO: renamed from: j0, reason: from kotlin metadata */
    private static final String ScheduleReply = "Schedule-Reply";

    /* JADX INFO: renamed from: k0, reason: from kotlin metadata */
    private static final String ScheduleTag = "Schedule-Tag";

    /* JADX INFO: renamed from: l0, reason: from kotlin metadata */
    private static final String SecWebSocketAccept = "Sec-WebSocket-Accept";

    /* JADX INFO: renamed from: m0, reason: from kotlin metadata */
    private static final String SecWebSocketExtensions = "Sec-WebSocket-Extensions";

    /* JADX INFO: renamed from: n0, reason: from kotlin metadata */
    private static final String SecWebSocketKey = "Sec-WebSocket-Key";

    /* JADX INFO: renamed from: o0, reason: from kotlin metadata */
    private static final String SecWebSocketProtocol = "Sec-WebSocket-Protocol";

    /* JADX INFO: renamed from: p0, reason: from kotlin metadata */
    private static final String SecWebSocketVersion = "Sec-WebSocket-Version";

    /* JADX INFO: renamed from: q0, reason: from kotlin metadata */
    private static final String Server = "Server";

    /* JADX INFO: renamed from: r0, reason: from kotlin metadata */
    private static final String SetCookie = "Set-Cookie";

    /* JADX INFO: renamed from: s0, reason: from kotlin metadata */
    private static final String SLUG = "SLUG";

    /* JADX INFO: renamed from: t0, reason: from kotlin metadata */
    private static final String StrictTransportSecurity = "Strict-Transport-Security";

    /* JADX INFO: renamed from: u0, reason: from kotlin metadata */
    private static final String TE = "TE";

    /* JADX INFO: renamed from: v0, reason: from kotlin metadata */
    private static final String Timeout = AndroidInitializeBoldSDK.MSG_TIMEOUT;

    /* JADX INFO: renamed from: w0, reason: from kotlin metadata */
    private static final String Trailer = "Trailer";

    /* JADX INFO: renamed from: x0, reason: from kotlin metadata */
    private static final String TransferEncoding = "Transfer-Encoding";

    /* JADX INFO: renamed from: y0, reason: from kotlin metadata */
    private static final String Upgrade = "Upgrade";

    /* JADX INFO: renamed from: z0, reason: from kotlin metadata */
    private static final String UserAgent = "User-Agent";

    /* JADX INFO: renamed from: A0, reason: from kotlin metadata */
    private static final String Vary = "Vary";

    /* JADX INFO: renamed from: B0, reason: from kotlin metadata */
    private static final String Via = "Via";

    /* JADX INFO: renamed from: C0, reason: from kotlin metadata */
    private static final String Warning = "Warning";

    /* JADX INFO: renamed from: D0, reason: from kotlin metadata */
    private static final String WWWAuthenticate = "WWW-Authenticate";

    /* JADX INFO: renamed from: E0, reason: from kotlin metadata */
    private static final String AccessControlAllowOrigin = "Access-Control-Allow-Origin";

    /* JADX INFO: renamed from: F0, reason: from kotlin metadata */
    private static final String AccessControlAllowMethods = "Access-Control-Allow-Methods";

    /* JADX INFO: renamed from: G0, reason: from kotlin metadata */
    private static final String AccessControlAllowCredentials = "Access-Control-Allow-Credentials";

    /* JADX INFO: renamed from: H0, reason: from kotlin metadata */
    private static final String AccessControlAllowHeaders = "Access-Control-Allow-Headers";

    /* JADX INFO: renamed from: I0, reason: from kotlin metadata */
    private static final String AccessControlRequestMethod = "Access-Control-Request-Method";

    /* JADX INFO: renamed from: J0, reason: from kotlin metadata */
    private static final String AccessControlRequestHeaders = "Access-Control-Request-Headers";

    /* JADX INFO: renamed from: K0, reason: from kotlin metadata */
    private static final String AccessControlExposeHeaders = "Access-Control-Expose-Headers";

    /* JADX INFO: renamed from: L0, reason: from kotlin metadata */
    private static final String AccessControlMaxAge = "Access-Control-Max-Age";

    /* JADX INFO: renamed from: M0, reason: from kotlin metadata */
    private static final String XHttpMethodOverride = "X-Http-Method-Override";

    /* JADX INFO: renamed from: N0, reason: from kotlin metadata */
    private static final String XForwardedHost = "X-Forwarded-Host";

    /* JADX INFO: renamed from: O0, reason: from kotlin metadata */
    private static final String XForwardedServer = "X-Forwarded-Server";

    /* JADX INFO: renamed from: P0, reason: from kotlin metadata */
    private static final String XForwardedProto = "X-Forwarded-Proto";

    /* JADX INFO: renamed from: Q0, reason: from kotlin metadata */
    private static final String XForwardedFor = "X-Forwarded-For";

    /* JADX INFO: renamed from: R0, reason: from kotlin metadata */
    private static final String XForwardedPort = "X-Forwarded-Port";

    /* JADX INFO: renamed from: S0, reason: from kotlin metadata */
    private static final String XRequestId = "X-Request-ID";

    /* JADX INFO: renamed from: T0, reason: from kotlin metadata */
    private static final String XCorrelationId = "X-Correlation-ID";

    /* JADX INFO: renamed from: U0, reason: from kotlin metadata */
    private static final String XTotalCount = "X-Total-Count";

    static {
        String[] strArr = {"Transfer-Encoding", "Upgrade"};
        UnsafeHeadersArray = strArr;
        UnsafeHeadersList = ArraysKt.m150870g(strArr);
    }

    private HttpHeaders() {
    }

    /* JADX INFO: renamed from: A */
    public final String m146992A() {
        return SecWebSocketVersion;
    }

    /* JADX INFO: renamed from: B */
    public final String m146993B() {
        return SetCookie;
    }

    /* JADX INFO: renamed from: C */
    public final String m146994C() {
        return TransferEncoding;
    }

    /* JADX INFO: renamed from: D */
    public final List m146995D() {
        return UnsafeHeadersList;
    }

    /* JADX INFO: renamed from: E */
    public final String m146996E() {
        return Upgrade;
    }

    /* JADX INFO: renamed from: F */
    public final String m146997F() {
        return UserAgent;
    }

    /* JADX INFO: renamed from: G */
    public final String m146998G() {
        return Vary;
    }

    /* JADX INFO: renamed from: H */
    public final String m146999H() {
        return Warning;
    }

    /* JADX INFO: renamed from: a */
    public final void m147000a(String name) {
        Intrinsics.m151744j(name, "name");
        int i3 = 0;
        int i4 = 0;
        while (i3 < name.length()) {
            char cCharAt = name.charAt(i3);
            int i5 = i4 + 1;
            if (Intrinsics.m151746l(cCharAt, 32) <= 0 || HttpHeadersKt.m147027b(cCharAt)) {
                throw new IllegalHeaderNameException(name, i4);
            }
            i3++;
            i4 = i5;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m147001b(String value) {
        Intrinsics.m151744j(value, "value");
        int i3 = 0;
        int i4 = 0;
        while (i3 < value.length()) {
            char cCharAt = value.charAt(i3);
            int i5 = i4 + 1;
            if (Intrinsics.m151746l(cCharAt, 32) < 0 && cCharAt != '\t') {
                throw new IllegalHeaderValueException(value, i4);
            }
            i3++;
            i4 = i5;
        }
    }

    /* JADX INFO: renamed from: c */
    public final String m147002c() {
        return Accept;
    }

    /* JADX INFO: renamed from: d */
    public final String m147003d() {
        return AcceptCharset;
    }

    /* JADX INFO: renamed from: e */
    public final String m147004e() {
        return Authorization;
    }

    /* JADX INFO: renamed from: f */
    public final String m147005f() {
        return CacheControl;
    }

    /* JADX INFO: renamed from: g */
    public final String m147006g() {
        return Connection;
    }

    /* JADX INFO: renamed from: h */
    public final String m147007h() {
        return ContentDisposition;
    }

    /* JADX INFO: renamed from: i */
    public final String m147008i() {
        return ContentEncoding;
    }

    /* JADX INFO: renamed from: j */
    public final String m147009j() {
        return ContentLength;
    }

    /* JADX INFO: renamed from: k */
    public final String m147010k() {
        return ContentType;
    }

    /* JADX INFO: renamed from: l */
    public final String m147011l() {
        return Cookie;
    }

    /* JADX INFO: renamed from: m */
    public final String m147012m() {
        return Date;
    }

    /* JADX INFO: renamed from: n */
    public final String m147013n() {
        return ETag;
    }

    /* JADX INFO: renamed from: o */
    public final String m147014o() {
        return Expires;
    }

    /* JADX INFO: renamed from: p */
    public final String m147015p() {
        return Host;
    }

    /* JADX INFO: renamed from: q */
    public final String m147016q() {
        return IfModifiedSince;
    }

    /* JADX INFO: renamed from: r */
    public final String m147017r() {
        return IfNoneMatch;
    }

    /* JADX INFO: renamed from: s */
    public final String m147018s() {
        return IfUnmodifiedSince;
    }

    /* JADX INFO: renamed from: t */
    public final String m147019t() {
        return LastModified;
    }

    /* JADX INFO: renamed from: u */
    public final String m147020u() {
        return Location;
    }

    /* JADX INFO: renamed from: v */
    public final String m147021v() {
        return ProxyAuthenticate;
    }

    /* JADX INFO: renamed from: w */
    public final String m147022w() {
        return ProxyAuthorization;
    }

    /* JADX INFO: renamed from: x */
    public final String m147023x() {
        return RetryAfter;
    }

    /* JADX INFO: renamed from: y */
    public final String m147024y() {
        return SecWebSocketExtensions;
    }

    /* JADX INFO: renamed from: z */
    public final String m147025z() {
        return SecWebSocketKey;
    }
}
