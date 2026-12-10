package androidx.compose.p005ui.semantics;

import androidx.compose.p005ui.state.ToggleableState;
import androidx.compose.p005ui.text.AnnotatedString;
import androidx.compose.p005ui.text.TextRange;
import androidx.compose.p005ui.text.input.ImeAction;
import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000Â\u0001\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\u001a#\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001aA\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u001c\u0010\u0007\u001a\u0018\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0012\u0004\u0012\u00028\u0000\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0006H\u0000¢\u0006\u0004\b\b\u0010\t\u001a\u0011\u0010\f\u001a\u00020\u000b*\u00020\n¢\u0006\u0004\b\f\u0010\r\u001a\u0011\u0010\u000e\u001a\u00020\u000b*\u00020\n¢\u0006\u0004\b\u000e\u0010\r\u001a\u0011\u0010\u000f\u001a\u00020\u000b*\u00020\n¢\u0006\u0004\b\u000f\u0010\r\u001a\u0011\u0010\u0010\u001a\u00020\u000b*\u00020\n¢\u0006\u0004\b\u0010\u0010\r\u001a\u0019\u0010\u0012\u001a\u00020\u000b*\u00020\n2\u0006\u0010\u0011\u001a\u00020\u0001¢\u0006\u0004\b\u0012\u0010\u0013\u001a%\u0010\u0018\u001a\u00020\u000b*\u00020\n2\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00160\u0014¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u0011\u0010\u001a\u001a\u00020\u000b*\u00020\n¢\u0006\u0004\b\u001a\u0010\r\u001a9\u0010 \u001a\u00020\u000b*\u00020\n2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00012\u001a\u0010\u001f\u001a\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001d0\u001c\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u0014¢\u0006\u0004\b \u0010!\u001a-\u0010#\u001a\u00020\u000b*\u00020\n2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00012\u000e\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\"¢\u0006\u0004\b#\u0010$\u001a-\u0010%\u001a\u00020\u000b*\u00020\n2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00012\u000e\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\"¢\u0006\u0004\b%\u0010$\u001aW\u0010)\u001a\u00020\u000b*\u00020\n2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u000128\u0010\u001f\u001a4\u0012\u0013\u0012\u00110&¢\u0006\f\b'\u0012\b\b\u0002\u0012\u0004\b\b((\u0012\u0013\u0012\u00110&¢\u0006\f\b'\u0012\b\b\u0002\u0012\u0004\b\b(#\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u0006¢\u0006\u0004\b)\u0010*\u001aD\u0010.\u001a\u00020\u000b*\u00020\n21\u0010\u001f\u001a-\b\u0001\u0012\u0013\u0012\u00110+¢\u0006\f\b'\u0012\b\b\u0002\u0012\u0004\b\b(,\u0012\n\u0012\b\u0012\u0004\u0012\u00020+0-\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u0006¢\u0006\u0004\b.\u0010/\u001a1\u00100\u001a\u00020\u000b*\u00020\n2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00012\u0012\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u001e0\u0014¢\u0006\u0004\b0\u0010!\u001a3\u00101\u001a\u00020\u000b*\u00020\n2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00012\u0014\u0010\u001f\u001a\u0010\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u0014¢\u0006\u0004\b1\u0010!\u001a3\u00103\u001a\u00020\u000b*\u00020\n2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00012\u0014\u0010\u001f\u001a\u0010\u0012\u0004\u0012\u000202\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u0014¢\u0006\u0004\b3\u0010!\u001a3\u00104\u001a\u00020\u000b*\u00020\n2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00012\u0014\u0010\u001f\u001a\u0010\u0012\u0004\u0012\u000202\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u0014¢\u0006\u0004\b4\u0010!\u001a3\u00105\u001a\u00020\u000b*\u00020\n2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00012\u0014\u0010\u001f\u001a\u0010\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u0014¢\u0006\u0004\b5\u0010!\u001a-\u00106\u001a\u00020\u000b*\u00020\n2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00012\u000e\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\"¢\u0006\u0004\b6\u0010$\u001a3\u00107\u001a\u00020\u000b*\u00020\n2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00012\u0014\u0010\u001f\u001a\u0010\u0012\u0004\u0012\u000202\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u0014¢\u0006\u0004\b7\u0010!\u001a8\u0010:\u001a\u00020\u000b*\u00020\n2\u0006\u00109\u001a\u0002082\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00012\u000e\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\"ø\u0001\u0000¢\u0006\u0004\b:\u0010;\u001al\u0010@\u001a\u00020\u000b*\u00020\n2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00012M\u0010\u001f\u001aI\u0012\u0013\u0012\u00110\u0016¢\u0006\f\b'\u0012\b\b\u0002\u0012\u0004\b\b(=\u0012\u0013\u0012\u00110\u0016¢\u0006\f\b'\u0012\b\b\u0002\u0012\u0004\b\b(>\u0012\u0013\u0012\u00110\u001e¢\u0006\f\b'\u0012\b\b\u0002\u0012\u0004\b\b(?\u0012\u0004\u0012\u00020\u001e\u0018\u00010<¢\u0006\u0004\b@\u0010A\u001a-\u0010B\u001a\u00020\u000b*\u00020\n2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00012\u000e\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\"¢\u0006\u0004\bB\u0010$\u001a-\u0010C\u001a\u00020\u000b*\u00020\n2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00012\u000e\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\"¢\u0006\u0004\bC\u0010$\u001a-\u0010D\u001a\u00020\u000b*\u00020\n2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00012\u000e\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\"¢\u0006\u0004\bD\u0010$\u001a-\u0010E\u001a\u00020\u000b*\u00020\n2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00012\u000e\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\"¢\u0006\u0004\bE\u0010$\u001a-\u0010F\u001a\u00020\u000b*\u00020\n2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00012\u000e\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\"¢\u0006\u0004\bF\u0010$\u001a-\u0010G\u001a\u00020\u000b*\u00020\n2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00012\u000e\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\"¢\u0006\u0004\bG\u0010$\u001a-\u0010H\u001a\u00020\u000b*\u00020\n2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00012\u000e\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\"¢\u0006\u0004\bH\u0010$\u001a-\u0010I\u001a\u00020\u000b*\u00020\n2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00012\u000e\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\"¢\u0006\u0004\bI\u0010$\u001a-\u0010J\u001a\u00020\u000b*\u00020\n2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00012\u000e\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\"¢\u0006\u0004\bJ\u0010$\u001a-\u0010K\u001a\u00020\u000b*\u00020\n2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00012\u000e\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\"¢\u0006\u0004\bK\u0010$\u001a-\u0010L\u001a\u00020\u000b*\u00020\n2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00012\u000e\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\"¢\u0006\u0004\bL\u0010$\u001a-\u0010M\u001a\u00020\u000b*\u00020\n2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00012\u000e\u0010\u001f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010&0\"¢\u0006\u0004\bM\u0010$\"(\u0010R\u001a\u00020\u0001*\u00020\n2\u0006\u0010N\u001a\u00020\u00018F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bO\u0010P\"\u0004\bQ\u0010\u0013\"/\u0010X\u001a\u00020\u0001*\u00020\n2\u0006\u0010S\u001a\u00020\u00018F@FX\u0086\u008e\u0002¢\u0006\u0012\u001a\u0004\bT\u0010P\"\u0004\bU\u0010\u0013*\u0004\bV\u0010W\"/\u0010_\u001a\u00020Y*\u00020\n2\u0006\u0010S\u001a\u00020Y8F@FX\u0086\u008e\u0002¢\u0006\u0012\u001a\u0004\bZ\u0010[\"\u0004\b\\\u0010]*\u0004\b^\u0010W\"/\u0010c\u001a\u00020\u0001*\u00020\n2\u0006\u0010S\u001a\u00020\u00018F@FX\u0086\u008e\u0002¢\u0006\u0012\u001a\u0004\b`\u0010P\"\u0004\ba\u0010\u0013*\u0004\bb\u0010W\"/\u0010j\u001a\u00020d*\u00020\n2\u0006\u0010S\u001a\u00020d8F@FX\u0086\u008e\u0002¢\u0006\u0012\u001a\u0004\be\u0010f\"\u0004\bg\u0010h*\u0004\bi\u0010W\"/\u0010p\u001a\u00020\u001e*\u00020\n2\u0006\u0010S\u001a\u00020\u001e8F@FX\u0086\u008e\u0002¢\u0006\u0012\u001a\u0004\bk\u0010l\"\u0004\bm\u0010n*\u0004\bo\u0010W\"5\u0010q\u001a\u00020\u001e*\u00020\n2\u0006\u0010S\u001a\u00020\u001e8F@FX\u0087\u008e\u0002¢\u0006\u0018\u0012\u0004\bs\u0010\r\u001a\u0004\bq\u0010l\"\u0004\br\u0010n*\u0004\bt\u0010W\"/\u0010u\u001a\u00020\u001e*\u00020\n2\u0006\u0010S\u001a\u00020\u001e8F@FX\u0086\u008e\u0002¢\u0006\u0012\u001a\u0004\bu\u0010l\"\u0004\bv\u0010n*\u0004\bw\u0010W\"/\u0010}\u001a\u00020&*\u00020\n2\u0006\u0010S\u001a\u00020&8F@FX\u0086\u008e\u0002¢\u0006\u0012\u001a\u0004\bx\u0010y\"\u0004\bz\u0010{*\u0004\b|\u0010W\"4\u0010\u0084\u0001\u001a\u00020~*\u00020\n2\u0006\u0010S\u001a\u00020~8F@FX\u0086\u008e\u0002¢\u0006\u0016\u001a\u0005\b\u007f\u0010\u0080\u0001\"\u0006\b\u0081\u0001\u0010\u0082\u0001*\u0005\b\u0083\u0001\u0010W\"5\u0010\u0088\u0001\u001a\u00020~*\u00020\n2\u0006\u0010S\u001a\u00020~8F@FX\u0086\u008e\u0002¢\u0006\u0017\u001a\u0006\b\u0085\u0001\u0010\u0080\u0001\"\u0006\b\u0086\u0001\u0010\u0082\u0001*\u0005\b\u0087\u0001\u0010W\"5\u0010\u008d\u0001\u001a\u00030\u0089\u0001*\u00020\n2\u0007\u0010S\u001a\u00030\u0089\u00018F@FX\u0086\u008e\u0002¢\u0006\u0015\u001a\u0005\b\u008a\u0001\u0010f\"\u0005\b\u008b\u0001\u0010h*\u0005\b\u008c\u0001\u0010W\"3\u0010\u0091\u0001\u001a\u00020\u0001*\u00020\n2\u0006\u0010S\u001a\u00020\u00018F@FX\u0086\u008e\u0002¢\u0006\u0015\u001a\u0005\b\u008e\u0001\u0010P\"\u0005\b\u008f\u0001\u0010\u0013*\u0005\b\u0090\u0001\u0010W\"-\u0010\u0096\u0001\u001a\u000202*\u00020\n2\u0006\u0010N\u001a\u0002028F@FX\u0086\u000e¢\u0006\u0010\u001a\u0006\b\u0092\u0001\u0010\u0093\u0001\"\u0006\b\u0094\u0001\u0010\u0095\u0001\"5\u0010\u009a\u0001\u001a\u000202*\u00020\n2\u0006\u0010S\u001a\u0002028F@FX\u0086\u008e\u0002¢\u0006\u0017\u001a\u0006\b\u0097\u0001\u0010\u0093\u0001\"\u0006\b\u0098\u0001\u0010\u0095\u0001*\u0005\b\u0099\u0001\u0010W\"3\u0010\u009b\u0001\u001a\u00020\u001e*\u00020\n2\u0006\u0010S\u001a\u00020\u001e8F@FX\u0086\u008e\u0002¢\u0006\u0015\u001a\u0005\b\u009b\u0001\u0010l\"\u0005\b\u009c\u0001\u0010n*\u0005\b\u009d\u0001\u0010W\"5\u0010¡\u0001\u001a\u000202*\u00020\n2\u0006\u0010S\u001a\u0002028F@FX\u0086\u008e\u0002¢\u0006\u0017\u001a\u0006\b\u009e\u0001\u0010\u0093\u0001\"\u0006\b\u009f\u0001\u0010\u0095\u0001*\u0005\b \u0001\u0010W\"7\u0010¨\u0001\u001a\u00030¢\u0001*\u00020\n2\u0007\u0010S\u001a\u00030¢\u00018F@FX\u0086\u008e\u0002¢\u0006\u0017\u001a\u0006\b£\u0001\u0010¤\u0001\"\u0006\b¥\u0001\u0010¦\u0001*\u0005\b§\u0001\u0010W\"3\u0010¬\u0001\u001a\u00020\u001e*\u00020\n2\u0006\u0010S\u001a\u00020\u001e8F@FX\u0086\u008e\u0002¢\u0006\u0015\u001a\u0005\b©\u0001\u0010l\"\u0005\bª\u0001\u0010n*\u0005\b«\u0001\u0010W\"7\u0010³\u0001\u001a\u00030\u00ad\u0001*\u00020\n2\u0007\u0010S\u001a\u00030\u00ad\u00018F@FX\u0086\u008e\u0002¢\u0006\u0017\u001a\u0006\b®\u0001\u0010¯\u0001\"\u0006\b°\u0001\u0010±\u0001*\u0005\b²\u0001\u0010W\"7\u0010º\u0001\u001a\u00030´\u0001*\u00020\n2\u0007\u0010S\u001a\u00030´\u00018F@FX\u0086\u008e\u0002¢\u0006\u0017\u001a\u0006\bµ\u0001\u0010¶\u0001\"\u0006\b·\u0001\u0010¸\u0001*\u0005\b¹\u0001\u0010W\"3\u0010»\u0001\u001a\u00020\u001e*\u00020\n2\u0006\u0010S\u001a\u00020\u001e8F@FX\u0086\u008e\u0002¢\u0006\u0015\u001a\u0005\b»\u0001\u0010l\"\u0005\b¼\u0001\u0010n*\u0005\b½\u0001\u0010W\"3\u0010Á\u0001\u001a\u00020\u0016*\u00020\n2\u0006\u0010S\u001a\u00020\u00168F@FX\u0086\u008e\u0002¢\u0006\u0015\u001a\u0005\b¾\u0001\u0010f\"\u0005\b¿\u0001\u0010h*\u0005\bÀ\u0001\u0010W\"E\u0010É\u0001\u001a\n\u0012\u0005\u0012\u00030Ã\u00010Â\u0001*\u00020\n2\u000e\u0010S\u001a\n\u0012\u0005\u0012\u00030Ã\u00010Â\u00018F@FX\u0086\u008e\u0002¢\u0006\u0017\u001a\u0006\bÄ\u0001\u0010Å\u0001\"\u0006\bÆ\u0001\u0010Ç\u0001*\u0005\bÈ\u0001\u0010W\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006Ê\u0001"}, m150671d2 = {RequestConfiguration.MAX_AD_CONTENT_RATING_T, "", "name", "Landroidx/compose/ui/semantics/SemanticsPropertyKey;", "a", "(Ljava/lang/String;)Landroidx/compose/ui/semantics/SemanticsPropertyKey;", "Lkotlin/Function2;", "mergePolicy", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/String;Lkotlin/jvm/functions/Function2;)Landroidx/compose/ui/semantics/SemanticsPropertyKey;", "Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;", "", "l", "(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)V", "P", CampaignEx.JSON_KEY_AD_K, "M", "description", "o", "(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;Ljava/lang/String;)V", "Lkotlin/Function1;", "", "", "mapping", "v", "(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;Lkotlin/jvm/functions/Function1;)V", "X", "label", "", "Landroidx/compose/ui/text/TextLayoutResult;", "", "action", "t", "(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "Lkotlin/Function0;", "y", "(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "C", "", "Lkotlin/ParameterName;", "x", "S", "(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;Ljava/lang/String;Lkotlin/jvm/functions/Function2;)V", "Landroidx/compose/ui/geometry/Offset;", "offset", "Lkotlin/coroutines/Continuation;", "U", "(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;Lkotlin/jvm/functions/Function2;)V", "V", "j0", "Landroidx/compose/ui/text/AnnotatedString;", "u0", "y0", "E0", "c", "w", "Landroidx/compose/ui/text/input/ImeAction;", "imeActionType", "A", "(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;ILjava/lang/String;Lkotlin/jvm/functions/Function0;)V", "Lkotlin/Function3;", "startIndex", "endIndex", "relativeToOriginalText", "o0", "(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;Ljava/lang/String;Lkotlin/jvm/functions/Function3;)V", "g", "i", "N", TtmlNode.TAG_P, "e", "m", "Q", "K", "E", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "I", "r", "value", "getContentDescription", "(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Ljava/lang/String;", "a0", "contentDescription", "<set-?>", "getStateDescription", "r0", "getStateDescription$delegate", "(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Ljava/lang/Object;", "stateDescription", "Landroidx/compose/ui/semantics/ProgressBarRangeInfo;", "getProgressBarRangeInfo", "(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/semantics/ProgressBarRangeInfo;", "l0", "(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;Landroidx/compose/ui/semantics/ProgressBarRangeInfo;)V", "getProgressBarRangeInfo$delegate", "progressBarRangeInfo", "getPaneTitle", "i0", "getPaneTitle$delegate", "paneTitle", "Landroidx/compose/ui/semantics/LiveRegionMode;", "getLiveRegion", "(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)I", "g0", "(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;I)V", "getLiveRegion$delegate", "liveRegion", "getFocused", "(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Z", "e0", "(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;Z)V", "getFocused$delegate", "focused", "isContainer", "Z", "isContainer$annotations", "isContainer$delegate", "isTraversalGroup", "B0", "isTraversalGroup$delegate", "getTraversalIndex", "(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)F", "C0", "(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;F)V", "getTraversalIndex$delegate", "traversalIndex", "Landroidx/compose/ui/semantics/ScrollAxisRange;", "getHorizontalScrollAxisRange", "(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/semantics/ScrollAxisRange;", "f0", "(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;Landroidx/compose/ui/semantics/ScrollAxisRange;)V", "getHorizontalScrollAxisRange$delegate", "horizontalScrollAxisRange", "getVerticalScrollAxisRange", "D0", "getVerticalScrollAxisRange$delegate", "verticalScrollAxisRange", "Landroidx/compose/ui/semantics/Role;", "getRole", "m0", "getRole$delegate", "role", "getTestTag", "s0", "getTestTag$delegate", "testTag", "getText", "(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/text/AnnotatedString;", "t0", "(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;Landroidx/compose/ui/text/AnnotatedString;)V", "text", "getTextSubstitution", "x0", "getTextSubstitution$delegate", "textSubstitution", "isShowingTextSubstitution", "q0", "isShowingTextSubstitution$delegate", "getEditableText", "d0", "getEditableText$delegate", "editableText", "Landroidx/compose/ui/text/TextRange;", "getTextSelectionRange", "(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)J", "w0", "(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;J)V", "getTextSelectionRange$delegate", "textSelectionRange", "getSelected", "n0", "getSelected$delegate", "selected", "Landroidx/compose/ui/semantics/CollectionInfo;", "getCollectionInfo", "(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/semantics/CollectionInfo;", "Y", "(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;Landroidx/compose/ui/semantics/CollectionInfo;)V", "getCollectionInfo$delegate", "collectionInfo", "Landroidx/compose/ui/state/ToggleableState;", "getToggleableState", "(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/state/ToggleableState;", "A0", "(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;Landroidx/compose/ui/state/ToggleableState;)V", "getToggleableState$delegate", "toggleableState", "isEditable", "c0", "isEditable$delegate", "getMaxTextLength", "h0", "getMaxTextLength$delegate", "maxTextLength", "", "Landroidx/compose/ui/semantics/CustomAccessibilityAction;", "getCustomActions", "(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Ljava/util/List;", "b0", "(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;Ljava/util/List;)V", "getCustomActions$delegate", "customActions", "ui_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class SemanticsPropertiesKt {

    /* JADX INFO: renamed from: a */
    static final /* synthetic */ KProperty[] f29623a = {Reflection.m151771f(new MutablePropertyReference1Impl(SemanticsPropertiesKt.class, "stateDescription", "getStateDescription(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Ljava/lang/String;", 1)), Reflection.m151771f(new MutablePropertyReference1Impl(SemanticsPropertiesKt.class, "progressBarRangeInfo", "getProgressBarRangeInfo(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/semantics/ProgressBarRangeInfo;", 1)), Reflection.m151771f(new MutablePropertyReference1Impl(SemanticsPropertiesKt.class, "paneTitle", "getPaneTitle(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Ljava/lang/String;", 1)), Reflection.m151771f(new MutablePropertyReference1Impl(SemanticsPropertiesKt.class, "liveRegion", "getLiveRegion(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)I", 1)), Reflection.m151771f(new MutablePropertyReference1Impl(SemanticsPropertiesKt.class, "focused", "getFocused(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Z", 1)), Reflection.m151771f(new MutablePropertyReference1Impl(SemanticsPropertiesKt.class, "isContainer", "isContainer(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Z", 1)), Reflection.m151771f(new MutablePropertyReference1Impl(SemanticsPropertiesKt.class, "isTraversalGroup", "isTraversalGroup(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Z", 1)), Reflection.m151771f(new MutablePropertyReference1Impl(SemanticsPropertiesKt.class, "contentType", "getContentType(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/autofill/ContentType;", 1)), Reflection.m151771f(new MutablePropertyReference1Impl(SemanticsPropertiesKt.class, "contentDataType", "getContentDataType(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)I", 1)), Reflection.m151771f(new MutablePropertyReference1Impl(SemanticsPropertiesKt.class, "traversalIndex", "getTraversalIndex(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)F", 1)), Reflection.m151771f(new MutablePropertyReference1Impl(SemanticsPropertiesKt.class, "horizontalScrollAxisRange", "getHorizontalScrollAxisRange(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/semantics/ScrollAxisRange;", 1)), Reflection.m151771f(new MutablePropertyReference1Impl(SemanticsPropertiesKt.class, "verticalScrollAxisRange", "getVerticalScrollAxisRange(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/semantics/ScrollAxisRange;", 1)), Reflection.m151771f(new MutablePropertyReference1Impl(SemanticsPropertiesKt.class, "role", "getRole(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)I", 1)), Reflection.m151771f(new MutablePropertyReference1Impl(SemanticsPropertiesKt.class, "testTag", "getTestTag(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Ljava/lang/String;", 1)), Reflection.m151771f(new MutablePropertyReference1Impl(SemanticsPropertiesKt.class, "textSubstitution", "getTextSubstitution(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/text/AnnotatedString;", 1)), Reflection.m151771f(new MutablePropertyReference1Impl(SemanticsPropertiesKt.class, "isShowingTextSubstitution", "isShowingTextSubstitution(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Z", 1)), Reflection.m151771f(new MutablePropertyReference1Impl(SemanticsPropertiesKt.class, "editableText", "getEditableText(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/text/AnnotatedString;", 1)), Reflection.m151771f(new MutablePropertyReference1Impl(SemanticsPropertiesKt.class, "textSelectionRange", "getTextSelectionRange(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)J", 1)), Reflection.m151771f(new MutablePropertyReference1Impl(SemanticsPropertiesKt.class, "imeAction", "getImeAction(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)I", 1)), Reflection.m151771f(new MutablePropertyReference1Impl(SemanticsPropertiesKt.class, "selected", "getSelected(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Z", 1)), Reflection.m151771f(new MutablePropertyReference1Impl(SemanticsPropertiesKt.class, "collectionInfo", "getCollectionInfo(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/semantics/CollectionInfo;", 1)), Reflection.m151771f(new MutablePropertyReference1Impl(SemanticsPropertiesKt.class, "collectionItemInfo", "getCollectionItemInfo(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/semantics/CollectionItemInfo;", 1)), Reflection.m151771f(new MutablePropertyReference1Impl(SemanticsPropertiesKt.class, "toggleableState", "getToggleableState(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/state/ToggleableState;", 1)), Reflection.m151771f(new MutablePropertyReference1Impl(SemanticsPropertiesKt.class, "isEditable", "isEditable(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Z", 1)), Reflection.m151771f(new MutablePropertyReference1Impl(SemanticsPropertiesKt.class, "maxTextLength", "getMaxTextLength(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)I", 1)), Reflection.m151771f(new MutablePropertyReference1Impl(SemanticsPropertiesKt.class, "customActions", "getCustomActions(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Ljava/util/List;", 1))};

    static {
        SemanticsProperties semanticsProperties = SemanticsProperties.f29582a;
        semanticsProperties.m21795B();
        semanticsProperties.m21826x();
        semanticsProperties.m21824v();
        semanticsProperties.m21822t();
        semanticsProperties.m21811i();
        semanticsProperties.m21821s();
        semanticsProperties.m21821s();
        semanticsProperties.m21807e();
        semanticsProperties.m21805c();
        semanticsProperties.m21801H();
        semanticsProperties.m21813k();
        semanticsProperties.m21802I();
        semanticsProperties.m21827y();
        semanticsProperties.m21796C();
        semanticsProperties.m21799F();
        semanticsProperties.m21820r();
        semanticsProperties.m21809g();
        semanticsProperties.m21798E();
        semanticsProperties.m21814l();
        semanticsProperties.m21794A();
        semanticsProperties.m21803a();
        semanticsProperties.m21804b();
        semanticsProperties.m21800G();
        semanticsProperties.m21818p();
        semanticsProperties.m21823u();
        SemanticsActions.f29525a.m21708d();
    }

    /* JADX INFO: renamed from: A */
    public static final void m21842A(SemanticsPropertyReceiver semanticsPropertyReceiver, int i3, String str, Function0 function0) {
        semanticsPropertyReceiver.mo21731a(SemanticsProperties.f29582a.m21814l(), ImeAction.m23005j(i3));
        semanticsPropertyReceiver.mo21731a(SemanticsActions.f29525a.m21716l(), new AccessibilityAction(str, function0));
    }

    /* JADX INFO: renamed from: A0 */
    public static final void m21843A0(SemanticsPropertyReceiver semanticsPropertyReceiver, ToggleableState toggleableState) {
        SemanticsProperties.f29582a.m21800G().m21931d(semanticsPropertyReceiver, f29623a[22], toggleableState);
    }

    /* JADX INFO: renamed from: B */
    public static /* synthetic */ void m21844B(SemanticsPropertyReceiver semanticsPropertyReceiver, int i3, String str, Function0 function0, int i4, Object obj) {
        if ((i4 & 2) != 0) {
            str = null;
        }
        m21842A(semanticsPropertyReceiver, i3, str, function0);
    }

    /* JADX INFO: renamed from: B0 */
    public static final void m21845B0(SemanticsPropertyReceiver semanticsPropertyReceiver, boolean z2) {
        SemanticsProperties.f29582a.m21821s().m21931d(semanticsPropertyReceiver, f29623a[6], Boolean.valueOf(z2));
    }

    /* JADX INFO: renamed from: C */
    public static final void m21846C(SemanticsPropertyReceiver semanticsPropertyReceiver, String str, Function0 function0) {
        semanticsPropertyReceiver.mo21731a(SemanticsActions.f29525a.m21717m(), new AccessibilityAction(str, function0));
    }

    /* JADX INFO: renamed from: C0 */
    public static final void m21847C0(SemanticsPropertyReceiver semanticsPropertyReceiver, float f3) {
        SemanticsProperties.f29582a.m21801H().m21931d(semanticsPropertyReceiver, f29623a[9], Float.valueOf(f3));
    }

    /* JADX INFO: renamed from: D */
    public static /* synthetic */ void m21848D(SemanticsPropertyReceiver semanticsPropertyReceiver, String str, Function0 function0, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = null;
        }
        m21846C(semanticsPropertyReceiver, str, function0);
    }

    /* JADX INFO: renamed from: D0 */
    public static final void m21849D0(SemanticsPropertyReceiver semanticsPropertyReceiver, ScrollAxisRange scrollAxisRange) {
        SemanticsProperties.f29582a.m21802I().m21931d(semanticsPropertyReceiver, f29623a[11], scrollAxisRange);
    }

    /* JADX INFO: renamed from: E */
    public static final void m21850E(SemanticsPropertyReceiver semanticsPropertyReceiver, String str, Function0 function0) {
        semanticsPropertyReceiver.mo21731a(SemanticsActions.f29525a.m21718n(), new AccessibilityAction(str, function0));
    }

    /* JADX INFO: renamed from: E0 */
    public static final void m21851E0(SemanticsPropertyReceiver semanticsPropertyReceiver, String str, Function1 function1) {
        semanticsPropertyReceiver.mo21731a(SemanticsActions.f29525a.m21704A(), new AccessibilityAction(str, function1));
    }

    /* JADX INFO: renamed from: F */
    public static /* synthetic */ void m21852F(SemanticsPropertyReceiver semanticsPropertyReceiver, String str, Function0 function0, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = null;
        }
        m21850E(semanticsPropertyReceiver, str, function0);
    }

    /* JADX INFO: renamed from: F0 */
    public static /* synthetic */ void m21853F0(SemanticsPropertyReceiver semanticsPropertyReceiver, String str, Function1 function1, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = null;
        }
        m21851E0(semanticsPropertyReceiver, str, function1);
    }

    /* JADX INFO: renamed from: G */
    public static final void m21854G(SemanticsPropertyReceiver semanticsPropertyReceiver, String str, Function0 function0) {
        semanticsPropertyReceiver.mo21731a(SemanticsActions.f29525a.m21719o(), new AccessibilityAction(str, function0));
    }

    /* JADX INFO: renamed from: H */
    public static /* synthetic */ void m21855H(SemanticsPropertyReceiver semanticsPropertyReceiver, String str, Function0 function0, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = null;
        }
        m21854G(semanticsPropertyReceiver, str, function0);
    }

    /* JADX INFO: renamed from: I */
    public static final void m21856I(SemanticsPropertyReceiver semanticsPropertyReceiver, String str, Function0 function0) {
        semanticsPropertyReceiver.mo21731a(SemanticsActions.f29525a.m21720p(), new AccessibilityAction(str, function0));
    }

    /* JADX INFO: renamed from: J */
    public static /* synthetic */ void m21857J(SemanticsPropertyReceiver semanticsPropertyReceiver, String str, Function0 function0, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = null;
        }
        m21856I(semanticsPropertyReceiver, str, function0);
    }

    /* JADX INFO: renamed from: K */
    public static final void m21858K(SemanticsPropertyReceiver semanticsPropertyReceiver, String str, Function0 function0) {
        semanticsPropertyReceiver.mo21731a(SemanticsActions.f29525a.m21721q(), new AccessibilityAction(str, function0));
    }

    /* JADX INFO: renamed from: L */
    public static /* synthetic */ void m21859L(SemanticsPropertyReceiver semanticsPropertyReceiver, String str, Function0 function0, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = null;
        }
        m21858K(semanticsPropertyReceiver, str, function0);
    }

    /* JADX INFO: renamed from: M */
    public static final void m21860M(SemanticsPropertyReceiver semanticsPropertyReceiver) {
        semanticsPropertyReceiver.mo21731a(SemanticsProperties.f29582a.m21825w(), Unit.f175455a);
    }

    /* JADX INFO: renamed from: N */
    public static final void m21861N(SemanticsPropertyReceiver semanticsPropertyReceiver, String str, Function0 function0) {
        semanticsPropertyReceiver.mo21731a(SemanticsActions.f29525a.m21722r(), new AccessibilityAction(str, function0));
    }

    /* JADX INFO: renamed from: O */
    public static /* synthetic */ void m21862O(SemanticsPropertyReceiver semanticsPropertyReceiver, String str, Function0 function0, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = null;
        }
        m21861N(semanticsPropertyReceiver, str, function0);
    }

    /* JADX INFO: renamed from: P */
    public static final void m21863P(SemanticsPropertyReceiver semanticsPropertyReceiver) {
        semanticsPropertyReceiver.mo21731a(SemanticsProperties.f29582a.m21819q(), Unit.f175455a);
    }

    /* JADX INFO: renamed from: Q */
    public static final void m21864Q(SemanticsPropertyReceiver semanticsPropertyReceiver, String str, Function0 function0) {
        semanticsPropertyReceiver.mo21731a(SemanticsActions.f29525a.m21723s(), new AccessibilityAction(str, function0));
    }

    /* JADX INFO: renamed from: R */
    public static /* synthetic */ void m21865R(SemanticsPropertyReceiver semanticsPropertyReceiver, String str, Function0 function0, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = null;
        }
        m21864Q(semanticsPropertyReceiver, str, function0);
    }

    /* JADX INFO: renamed from: S */
    public static final void m21866S(SemanticsPropertyReceiver semanticsPropertyReceiver, String str, Function2 function2) {
        semanticsPropertyReceiver.mo21731a(SemanticsActions.f29525a.m21724t(), new AccessibilityAction(str, function2));
    }

    /* JADX INFO: renamed from: T */
    public static /* synthetic */ void m21867T(SemanticsPropertyReceiver semanticsPropertyReceiver, String str, Function2 function2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = null;
        }
        m21866S(semanticsPropertyReceiver, str, function2);
    }

    /* JADX INFO: renamed from: U */
    public static final void m21868U(SemanticsPropertyReceiver semanticsPropertyReceiver, Function2 function2) {
        semanticsPropertyReceiver.mo21731a(SemanticsActions.f29525a.m21725u(), function2);
    }

    /* JADX INFO: renamed from: V */
    public static final void m21869V(SemanticsPropertyReceiver semanticsPropertyReceiver, String str, Function1 function1) {
        semanticsPropertyReceiver.mo21731a(SemanticsActions.f29525a.m21726v(), new AccessibilityAction(str, function1));
    }

    /* JADX INFO: renamed from: W */
    public static /* synthetic */ void m21870W(SemanticsPropertyReceiver semanticsPropertyReceiver, String str, Function1 function1, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = null;
        }
        m21869V(semanticsPropertyReceiver, str, function1);
    }

    /* JADX INFO: renamed from: X */
    public static final void m21871X(SemanticsPropertyReceiver semanticsPropertyReceiver) {
        semanticsPropertyReceiver.mo21731a(SemanticsProperties.f29582a.m21828z(), Unit.f175455a);
    }

    /* JADX INFO: renamed from: Y */
    public static final void m21872Y(SemanticsPropertyReceiver semanticsPropertyReceiver, CollectionInfo collectionInfo) {
        SemanticsProperties.f29582a.m21803a().m21931d(semanticsPropertyReceiver, f29623a[20], collectionInfo);
    }

    /* JADX INFO: renamed from: Z */
    public static final void m21873Z(SemanticsPropertyReceiver semanticsPropertyReceiver, boolean z2) {
        SemanticsProperties.f29582a.m21821s().m21931d(semanticsPropertyReceiver, f29623a[5], Boolean.valueOf(z2));
    }

    /* JADX INFO: renamed from: a */
    public static final SemanticsPropertyKey m21874a(String str) {
        return new SemanticsPropertyKey(str, true);
    }

    /* JADX INFO: renamed from: a0 */
    public static final void m21875a0(SemanticsPropertyReceiver semanticsPropertyReceiver, String str) {
        semanticsPropertyReceiver.mo21731a(SemanticsProperties.f29582a.m21806d(), CollectionsKt.m151033e(str));
    }

    /* JADX INFO: renamed from: b */
    public static final SemanticsPropertyKey m21876b(String str, Function2 function2) {
        return new SemanticsPropertyKey(str, true, function2);
    }

    /* JADX INFO: renamed from: b0 */
    public static final void m21877b0(SemanticsPropertyReceiver semanticsPropertyReceiver, List list) {
        SemanticsActions.f29525a.m21708d().m21931d(semanticsPropertyReceiver, f29623a[25], list);
    }

    /* JADX INFO: renamed from: c */
    public static final void m21878c(SemanticsPropertyReceiver semanticsPropertyReceiver, String str, Function0 function0) {
        semanticsPropertyReceiver.mo21731a(SemanticsActions.f29525a.m21705a(), new AccessibilityAction(str, function0));
    }

    /* JADX INFO: renamed from: c0 */
    public static final void m21879c0(SemanticsPropertyReceiver semanticsPropertyReceiver, boolean z2) {
        SemanticsProperties.f29582a.m21818p().m21931d(semanticsPropertyReceiver, f29623a[23], Boolean.valueOf(z2));
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ void m21880d(SemanticsPropertyReceiver semanticsPropertyReceiver, String str, Function0 function0, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = null;
        }
        m21878c(semanticsPropertyReceiver, str, function0);
    }

    /* JADX INFO: renamed from: d0 */
    public static final void m21881d0(SemanticsPropertyReceiver semanticsPropertyReceiver, AnnotatedString annotatedString) {
        SemanticsProperties.f29582a.m21809g().m21931d(semanticsPropertyReceiver, f29623a[16], annotatedString);
    }

    /* JADX INFO: renamed from: e */
    public static final void m21882e(SemanticsPropertyReceiver semanticsPropertyReceiver, String str, Function0 function0) {
        semanticsPropertyReceiver.mo21731a(SemanticsActions.f29525a.m21706b(), new AccessibilityAction(str, function0));
    }

    /* JADX INFO: renamed from: e0 */
    public static final void m21883e0(SemanticsPropertyReceiver semanticsPropertyReceiver, boolean z2) {
        SemanticsProperties.f29582a.m21811i().m21931d(semanticsPropertyReceiver, f29623a[4], Boolean.valueOf(z2));
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ void m21884f(SemanticsPropertyReceiver semanticsPropertyReceiver, String str, Function0 function0, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = null;
        }
        m21882e(semanticsPropertyReceiver, str, function0);
    }

    /* JADX INFO: renamed from: f0 */
    public static final void m21885f0(SemanticsPropertyReceiver semanticsPropertyReceiver, ScrollAxisRange scrollAxisRange) {
        SemanticsProperties.f29582a.m21813k().m21931d(semanticsPropertyReceiver, f29623a[10], scrollAxisRange);
    }

    /* JADX INFO: renamed from: g */
    public static final void m21886g(SemanticsPropertyReceiver semanticsPropertyReceiver, String str, Function0 function0) {
        semanticsPropertyReceiver.mo21731a(SemanticsActions.f29525a.m21707c(), new AccessibilityAction(str, function0));
    }

    /* JADX INFO: renamed from: g0 */
    public static final void m21887g0(SemanticsPropertyReceiver semanticsPropertyReceiver, int i3) {
        SemanticsProperties.f29582a.m21822t().m21931d(semanticsPropertyReceiver, f29623a[3], LiveRegionMode.m21666c(i3));
    }

    /* JADX INFO: renamed from: h */
    public static /* synthetic */ void m21888h(SemanticsPropertyReceiver semanticsPropertyReceiver, String str, Function0 function0, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = null;
        }
        m21886g(semanticsPropertyReceiver, str, function0);
    }

    /* JADX INFO: renamed from: h0 */
    public static final void m21889h0(SemanticsPropertyReceiver semanticsPropertyReceiver, int i3) {
        SemanticsProperties.f29582a.m21823u().m21931d(semanticsPropertyReceiver, f29623a[24], Integer.valueOf(i3));
    }

    /* JADX INFO: renamed from: i */
    public static final void m21890i(SemanticsPropertyReceiver semanticsPropertyReceiver, String str, Function0 function0) {
        semanticsPropertyReceiver.mo21731a(SemanticsActions.f29525a.m21709e(), new AccessibilityAction(str, function0));
    }

    /* JADX INFO: renamed from: i0 */
    public static final void m21891i0(SemanticsPropertyReceiver semanticsPropertyReceiver, String str) {
        SemanticsProperties.f29582a.m21824v().m21931d(semanticsPropertyReceiver, f29623a[2], str);
    }

    /* JADX INFO: renamed from: j */
    public static /* synthetic */ void m21892j(SemanticsPropertyReceiver semanticsPropertyReceiver, String str, Function0 function0, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = null;
        }
        m21890i(semanticsPropertyReceiver, str, function0);
    }

    /* JADX INFO: renamed from: j0 */
    public static final void m21893j0(SemanticsPropertyReceiver semanticsPropertyReceiver, String str, Function1 function1) {
        semanticsPropertyReceiver.mo21731a(SemanticsActions.f29525a.m21727w(), new AccessibilityAction(str, function1));
    }

    /* JADX INFO: renamed from: k */
    public static final void m21894k(SemanticsPropertyReceiver semanticsPropertyReceiver) {
        semanticsPropertyReceiver.mo21731a(SemanticsProperties.f29582a.m21817o(), Unit.f175455a);
    }

    /* JADX INFO: renamed from: k0 */
    public static /* synthetic */ void m21895k0(SemanticsPropertyReceiver semanticsPropertyReceiver, String str, Function1 function1, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = null;
        }
        m21893j0(semanticsPropertyReceiver, str, function1);
    }

    /* JADX INFO: renamed from: l */
    public static final void m21896l(SemanticsPropertyReceiver semanticsPropertyReceiver) {
        semanticsPropertyReceiver.mo21731a(SemanticsProperties.f29582a.m21808f(), Unit.f175455a);
    }

    /* JADX INFO: renamed from: l0 */
    public static final void m21897l0(SemanticsPropertyReceiver semanticsPropertyReceiver, ProgressBarRangeInfo progressBarRangeInfo) {
        SemanticsProperties.f29582a.m21826x().m21931d(semanticsPropertyReceiver, f29623a[1], progressBarRangeInfo);
    }

    /* JADX INFO: renamed from: m */
    public static final void m21898m(SemanticsPropertyReceiver semanticsPropertyReceiver, String str, Function0 function0) {
        semanticsPropertyReceiver.mo21731a(SemanticsActions.f29525a.m21710f(), new AccessibilityAction(str, function0));
    }

    /* JADX INFO: renamed from: m0 */
    public static final void m21899m0(SemanticsPropertyReceiver semanticsPropertyReceiver, int i3) {
        SemanticsProperties.f29582a.m21827y().m21931d(semanticsPropertyReceiver, f29623a[12], Role.m21687h(i3));
    }

    /* JADX INFO: renamed from: n */
    public static /* synthetic */ void m21900n(SemanticsPropertyReceiver semanticsPropertyReceiver, String str, Function0 function0, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = null;
        }
        m21898m(semanticsPropertyReceiver, str, function0);
    }

    /* JADX INFO: renamed from: n0 */
    public static final void m21901n0(SemanticsPropertyReceiver semanticsPropertyReceiver, boolean z2) {
        SemanticsProperties.f29582a.m21794A().m21931d(semanticsPropertyReceiver, f29623a[19], Boolean.valueOf(z2));
    }

    /* JADX INFO: renamed from: o */
    public static final void m21902o(SemanticsPropertyReceiver semanticsPropertyReceiver, String str) {
        semanticsPropertyReceiver.mo21731a(SemanticsProperties.f29582a.m21810h(), str);
    }

    /* JADX INFO: renamed from: o0 */
    public static final void m21903o0(SemanticsPropertyReceiver semanticsPropertyReceiver, String str, Function3 function3) {
        semanticsPropertyReceiver.mo21731a(SemanticsActions.f29525a.m21728x(), new AccessibilityAction(str, function3));
    }

    /* JADX INFO: renamed from: p */
    public static final void m21904p(SemanticsPropertyReceiver semanticsPropertyReceiver, String str, Function0 function0) {
        semanticsPropertyReceiver.mo21731a(SemanticsActions.f29525a.m21711g(), new AccessibilityAction(str, function0));
    }

    /* JADX INFO: renamed from: p0 */
    public static /* synthetic */ void m21905p0(SemanticsPropertyReceiver semanticsPropertyReceiver, String str, Function3 function3, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = null;
        }
        m21903o0(semanticsPropertyReceiver, str, function3);
    }

    /* JADX INFO: renamed from: q */
    public static /* synthetic */ void m21906q(SemanticsPropertyReceiver semanticsPropertyReceiver, String str, Function0 function0, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = null;
        }
        m21904p(semanticsPropertyReceiver, str, function0);
    }

    /* JADX INFO: renamed from: q0 */
    public static final void m21907q0(SemanticsPropertyReceiver semanticsPropertyReceiver, boolean z2) {
        SemanticsProperties.f29582a.m21820r().m21931d(semanticsPropertyReceiver, f29623a[15], Boolean.valueOf(z2));
    }

    /* JADX INFO: renamed from: r */
    public static final void m21908r(SemanticsPropertyReceiver semanticsPropertyReceiver, String str, final Function0 function0) {
        semanticsPropertyReceiver.mo21731a(SemanticsActions.f29525a.m21712h(), new AccessibilityAction(str, new Function1<List<Float>, Boolean>() { // from class: androidx.compose.ui.semantics.SemanticsPropertiesKt$getScrollViewportLength$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(List list) {
                boolean z2;
                Float f3 = (Float) function0.invoke();
                if (f3 == null) {
                    z2 = false;
                } else {
                    list.add(f3);
                    z2 = true;
                }
                return Boolean.valueOf(z2);
            }
        }));
    }

    /* JADX INFO: renamed from: r0 */
    public static final void m21909r0(SemanticsPropertyReceiver semanticsPropertyReceiver, String str) {
        SemanticsProperties.f29582a.m21795B().m21931d(semanticsPropertyReceiver, f29623a[0], str);
    }

    /* JADX INFO: renamed from: s */
    public static /* synthetic */ void m21910s(SemanticsPropertyReceiver semanticsPropertyReceiver, String str, Function0 function0, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = null;
        }
        m21908r(semanticsPropertyReceiver, str, function0);
    }

    /* JADX INFO: renamed from: s0 */
    public static final void m21911s0(SemanticsPropertyReceiver semanticsPropertyReceiver, String str) {
        SemanticsProperties.f29582a.m21796C().m21931d(semanticsPropertyReceiver, f29623a[13], str);
    }

    /* JADX INFO: renamed from: t */
    public static final void m21912t(SemanticsPropertyReceiver semanticsPropertyReceiver, String str, Function1 function1) {
        semanticsPropertyReceiver.mo21731a(SemanticsActions.f29525a.m21713i(), new AccessibilityAction(str, function1));
    }

    /* JADX INFO: renamed from: t0 */
    public static final void m21913t0(SemanticsPropertyReceiver semanticsPropertyReceiver, AnnotatedString annotatedString) {
        semanticsPropertyReceiver.mo21731a(SemanticsProperties.f29582a.m21797D(), CollectionsKt.m151033e(annotatedString));
    }

    /* JADX INFO: renamed from: u */
    public static /* synthetic */ void m21914u(SemanticsPropertyReceiver semanticsPropertyReceiver, String str, Function1 function1, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = null;
        }
        m21912t(semanticsPropertyReceiver, str, function1);
    }

    /* JADX INFO: renamed from: u0 */
    public static final void m21915u0(SemanticsPropertyReceiver semanticsPropertyReceiver, String str, Function1 function1) {
        semanticsPropertyReceiver.mo21731a(SemanticsActions.f29525a.m21729y(), new AccessibilityAction(str, function1));
    }

    /* JADX INFO: renamed from: v */
    public static final void m21916v(SemanticsPropertyReceiver semanticsPropertyReceiver, Function1 function1) {
        semanticsPropertyReceiver.mo21731a(SemanticsProperties.f29582a.m21815m(), function1);
    }

    /* JADX INFO: renamed from: v0 */
    public static /* synthetic */ void m21917v0(SemanticsPropertyReceiver semanticsPropertyReceiver, String str, Function1 function1, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = null;
        }
        m21915u0(semanticsPropertyReceiver, str, function1);
    }

    /* JADX INFO: renamed from: w */
    public static final void m21918w(SemanticsPropertyReceiver semanticsPropertyReceiver, String str, Function1 function1) {
        semanticsPropertyReceiver.mo21731a(SemanticsActions.f29525a.m21714j(), new AccessibilityAction(str, function1));
    }

    /* JADX INFO: renamed from: w0 */
    public static final void m21919w0(SemanticsPropertyReceiver semanticsPropertyReceiver, long j3) {
        SemanticsProperties.f29582a.m21798E().m21931d(semanticsPropertyReceiver, f29623a[17], TextRange.m22383b(j3));
    }

    /* JADX INFO: renamed from: x */
    public static /* synthetic */ void m21920x(SemanticsPropertyReceiver semanticsPropertyReceiver, String str, Function1 function1, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = null;
        }
        m21918w(semanticsPropertyReceiver, str, function1);
    }

    /* JADX INFO: renamed from: x0 */
    public static final void m21921x0(SemanticsPropertyReceiver semanticsPropertyReceiver, AnnotatedString annotatedString) {
        SemanticsProperties.f29582a.m21799F().m21931d(semanticsPropertyReceiver, f29623a[14], annotatedString);
    }

    /* JADX INFO: renamed from: y */
    public static final void m21922y(SemanticsPropertyReceiver semanticsPropertyReceiver, String str, Function0 function0) {
        semanticsPropertyReceiver.mo21731a(SemanticsActions.f29525a.m21715k(), new AccessibilityAction(str, function0));
    }

    /* JADX INFO: renamed from: y0 */
    public static final void m21923y0(SemanticsPropertyReceiver semanticsPropertyReceiver, String str, Function1 function1) {
        semanticsPropertyReceiver.mo21731a(SemanticsActions.f29525a.m21730z(), new AccessibilityAction(str, function1));
    }

    /* JADX INFO: renamed from: z */
    public static /* synthetic */ void m21924z(SemanticsPropertyReceiver semanticsPropertyReceiver, String str, Function0 function0, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = null;
        }
        m21922y(semanticsPropertyReceiver, str, function0);
    }

    /* JADX INFO: renamed from: z0 */
    public static /* synthetic */ void m21925z0(SemanticsPropertyReceiver semanticsPropertyReceiver, String str, Function1 function1, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = null;
        }
        m21923y0(semanticsPropertyReceiver, str, function1);
    }
}
