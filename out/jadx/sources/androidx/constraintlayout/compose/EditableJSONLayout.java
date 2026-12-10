package androidx.constraintlayout.compose;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.core.parser.CLObject;
import androidx.constraintlayout.core.parser.CLParser;
import androidx.constraintlayout.core.parser.CLParsingException;
import androidx.constraintlayout.core.state.Registry;
import androidx.constraintlayout.core.state.RegistryCallback;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u001a\b!\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\f\u001a\u00020\u00062\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0006H\u0004¢\u0006\u0004\b\u000e\u0010\bJ\r\u0010\u000f\u001a\u00020\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u00062\b\u0010\u0011\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0012\u0010\u0005J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0019\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001b\u0010\u0005J\u000f\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u001f\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u001f\u0010\u0005R\u0016\u0010\"\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0016\u0010#\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010!R\u0016\u0010&\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u001e\u0010)\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0016\u0010,\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0016\u0010/\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0016\u00101\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u00100R\u0018\u00103\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u0010.R\u0016\u00105\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u0010.¨\u00066"}, m150671d2 = {"Landroidx/constraintlayout/compose/EditableJSONLayout;", "Landroidx/constraintlayout/compose/LayoutInformationReceiver;", "", "content", "<init>", "(Ljava/lang/String;)V", "", "u", "()V", "Landroidx/compose/runtime/MutableState;", "", "needsUpdate", "s", "(Landroidx/compose/runtime/MutableState;)V", "w", "t", "()Ljava/lang/String;", "name", "r", "Landroidx/constraintlayout/compose/MotionLayoutDebugFlags;", "a", "()Landroidx/constraintlayout/compose/MotionLayoutDebugFlags;", "", CampaignEx.JSON_KEY_AD_Q, "()I", "i", "information", "c", "Landroidx/constraintlayout/compose/LayoutInfoFlags;", "l", "()Landroidx/constraintlayout/compose/LayoutInfoFlags;", "v", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "I", "forcedWidth", "forcedHeight", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Landroidx/constraintlayout/compose/MotionLayoutDebugFlags;", "forcedDrawDebug", "f", "Landroidx/compose/runtime/MutableState;", "updateFlag", "g", "Landroidx/constraintlayout/compose/LayoutInfoFlags;", "layoutInformationMode", "h", "Ljava/lang/String;", "layoutInformation", "J", "last", "j", "debugName", CampaignEx.JSON_KEY_AD_K, "currentContent", "constraintlayout-compose_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@PublishedApi
public abstract class EditableJSONLayout implements LayoutInformationReceiver {

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private MutableState updateFlag;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private String debugName;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private String currentContent;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private int forcedWidth = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private int forcedHeight = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private MotionLayoutDebugFlags forcedDrawDebug = MotionLayoutDebugFlags.UNKNOWN;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private LayoutInfoFlags layoutInformationMode = LayoutInfoFlags.NONE;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private String layoutInformation = "";

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private long last = System.nanoTime();

    public EditableJSONLayout(String str) {
        this.currentContent = str;
    }

    @Override // androidx.constraintlayout.compose.LayoutInformationReceiver
    /* JADX INFO: renamed from: a, reason: from getter */
    public MotionLayoutDebugFlags getForcedDrawDebug() {
        return this.forcedDrawDebug;
    }

    @Override // androidx.constraintlayout.compose.LayoutInformationReceiver
    /* JADX INFO: renamed from: c */
    public void mo24066c(String information) {
        this.last = System.nanoTime();
        this.layoutInformation = information;
    }

    @Override // androidx.constraintlayout.compose.LayoutInformationReceiver
    /* JADX INFO: renamed from: i, reason: from getter */
    public int getForcedHeight() {
        return this.forcedHeight;
    }

    @Override // androidx.constraintlayout.compose.LayoutInformationReceiver
    /* JADX INFO: renamed from: l, reason: from getter */
    public LayoutInfoFlags getLayoutInformationMode() {
        return this.layoutInformationMode;
    }

    @Override // androidx.constraintlayout.compose.LayoutInformationReceiver
    /* JADX INFO: renamed from: q, reason: from getter */
    public int getForcedWidth() {
        return this.forcedWidth;
    }

    /* JADX INFO: renamed from: r */
    public final void m24070r(String name) {
        this.debugName = name;
    }

    @Override // androidx.constraintlayout.compose.LayoutInformationReceiver
    /* JADX INFO: renamed from: s */
    public void mo24071s(MutableState needsUpdate) {
        this.updateFlag = needsUpdate;
    }

    /* JADX INFO: renamed from: t, reason: from getter */
    public final String getCurrentContent() {
        return this.currentContent;
    }

    /* JADX INFO: renamed from: u */
    protected final void m24073u() {
        try {
            mo24074v(this.currentContent);
            if (this.debugName != null) {
                Registry.m24945a().m24946b(this.debugName, new RegistryCallback() { // from class: androidx.constraintlayout.compose.EditableJSONLayout$initialization$callback$1
                });
            }
        } catch (CLParsingException unused) {
        }
    }

    /* JADX INFO: renamed from: v */
    protected void mo24074v(String content) {
        CLObject cLObjectM24759I;
        this.currentContent = content;
        try {
            CLObject cLObjectM24799d = CLParser.m24799d(content);
            if (cLObjectM24799d != null) {
                boolean z2 = this.debugName == null;
                if (z2 && (cLObjectM24759I = cLObjectM24799d.m24759I("Header")) != null) {
                    this.debugName = cLObjectM24759I.m24765R("exportAs");
                    this.layoutInformationMode = LayoutInfoFlags.BOUNDS;
                }
                if (z2) {
                    return;
                }
                m24075w();
            }
        } catch (CLParsingException | Exception unused) {
        }
    }

    /* JADX INFO: renamed from: w */
    protected final void m24075w() {
        MutableState mutableState = this.updateFlag;
        if (mutableState != null) {
            Intrinsics.m151741g(mutableState);
            MutableState mutableState2 = this.updateFlag;
            Intrinsics.m151741g(mutableState2);
            mutableState.setValue(Long.valueOf(((Number) mutableState2.getValue()).longValue() + 1));
        }
    }
}
