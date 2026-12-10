package com.json;

import com.json.mediationsdk.C13775l;
import com.json.mediationsdk.IronSource;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.unity3d.ironsourceads.AdSize;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;
import p012b.AbstractC3742q;

/* JADX INFO: renamed from: com.ironsource.f3 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u001c\bÀ\u0002\u0018\u00002\u00020\u0001:\u0019\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001cB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u001d"}, m150671d2 = {"Lcom/ironsource/f3;", "", "<init>", "()V", "a", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "e", "f", "g", "h", "i", "j", CampaignEx.JSON_KEY_AD_K, "l", "m", C13832nb.f102296q, "o", TtmlNode.TAG_P, CampaignEx.JSON_KEY_AD_Q, "r", "s", "t", "u", "v", "w", "x", "y", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final class C13465f3 {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C13465f3 f100099a = new C13465f3();

    /* JADX INFO: renamed from: com.ironsource.f3$a, reason: from toString */
    /* JADX INFO: loaded from: classes10.dex */
    @Metadata(m150670d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\n\u001a\u00060\u0002j\u0002`\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003HÂ\u0003J\u001c\u0010\u0004\u001a\u00020\t2\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005H\u0016J\u0017\u0010\u0004\u001a\u00020\u00002\f\b\u0002\u0010\n\u001a\u00060\u0002j\u0002`\u0003HÆ\u0001J\t\u0010\u000b\u001a\u00020\u0006HÖ\u0001J\t\u0010\r\u001a\u00020\fHÖ\u0001J\u0013\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0007HÖ\u0003R\u0018\u0010\n\u001a\u00060\u0002j\u0002`\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0011¨\u0006\u0014"}, m150671d2 = {"Lcom/ironsource/f3$a;", "Lcom/ironsource/g3;", "Lcom/ironsource/mediationsdk/IronSource$AD_UNIT;", "Lcom/unity3d/ironsourceads/internal/AdFormat;", "a", "", "", "", "bundle", "", "value", "toString", "", "hashCode", "other", "", "equals", "Lcom/ironsource/mediationsdk/IronSource$AD_UNIT;", "<init>", "(Lcom/ironsource/mediationsdk/IronSource$AD_UNIT;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    public static final /* data */ class AdFormatEntity implements InterfaceC13502g3 {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        private final IronSource.AD_UNIT value;

        public AdFormatEntity(@NotNull IronSource.AD_UNIT value) {
            Intrinsics.m151744j(value, "value");
            this.value = value;
        }

        /* JADX INFO: renamed from: a */
        public static /* synthetic */ AdFormatEntity m94526a(AdFormatEntity adFormatEntity, IronSource.AD_UNIT ad_unit, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                ad_unit = adFormatEntity.value;
            }
            return adFormatEntity.m94528a(ad_unit);
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        private final IronSource.AD_UNIT getValue() {
            return this.value;
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final AdFormatEntity m94528a(@NotNull IronSource.AD_UNIT value) {
            Intrinsics.m151744j(value, "value");
            return new AdFormatEntity(value);
        }

        @Override // com.json.InterfaceC13502g3
        /* JADX INFO: renamed from: a */
        public void mo94529a(@NotNull Map<String, Object> bundle) {
            Intrinsics.m151744j(bundle, "bundle");
            bundle.put("adUnit", Integer.valueOf(C13674ks.m95748b(this.value)));
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof AdFormatEntity) && this.value == ((AdFormatEntity) other).value;
        }

        public int hashCode() {
            return this.value.hashCode();
        }

        @NotNull
        public String toString() {
            return "AdFormatEntity(value=" + this.value + ')';
        }
    }

    /* JADX INFO: renamed from: com.ironsource.f3$b, reason: from toString */
    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(m150670d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010\u0003\u001a\u00020\u0002HÂ\u0003J\u001c\u0010\u0003\u001a\u00020\u00072\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u0004H\u0016J\u0013\u0010\u0003\u001a\u00020\u00002\b\b\u0002\u0010\b\u001a\u00020\u0002HÆ\u0001J\t\u0010\t\u001a\u00020\u0002HÖ\u0001J\t\u0010\u000b\u001a\u00020\nHÖ\u0001J\u0013\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0005HÖ\u0003R\u0014\u0010\b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000f¨\u0006\u0012"}, m150671d2 = {"Lcom/ironsource/f3$b;", "Lcom/ironsource/g3;", "", "a", "", "", "bundle", "", "value", "toString", "", "hashCode", "other", "", "equals", "Ljava/lang/String;", "<init>", "(Ljava/lang/String;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    public static final /* data */ class AdIdentifier implements InterfaceC13502g3 {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        private final String value;

        public AdIdentifier(@NotNull String value) {
            Intrinsics.m151744j(value, "value");
            this.value = value;
        }

        /* JADX INFO: renamed from: a */
        public static /* synthetic */ AdIdentifier m94530a(AdIdentifier adIdentifier, String str, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                str = adIdentifier.value;
            }
            return adIdentifier.m94532a(str);
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        private final String getValue() {
            return this.value;
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final AdIdentifier m94532a(@NotNull String value) {
            Intrinsics.m151744j(value, "value");
            return new AdIdentifier(value);
        }

        @Override // com.json.InterfaceC13502g3
        /* JADX INFO: renamed from: a */
        public void mo94529a(@NotNull Map<String, Object> bundle) {
            Intrinsics.m151744j(bundle, "bundle");
            bundle.put(IronSourceConstants.EVENTS_IRONSOURCE_AD_OBJECT_ID, this.value);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof AdIdentifier) && Intrinsics.m151739e(this.value, ((AdIdentifier) other).value);
        }

        public int hashCode() {
            return this.value.hashCode();
        }

        @NotNull
        public String toString() {
            return "AdIdentifier(value=" + this.value + ')';
        }
    }

    /* JADX INFO: renamed from: com.ironsource.f3$c */
    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\n\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u001c\u0010\u0007\u001a\u00020\u00062\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H\u0016R\u0014\u0010\n\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\t¨\u0006\r"}, m150671d2 = {"Lcom/ironsource/f3$c;", "Lcom/ironsource/g3;", "", "", "", "bundle", "", "a", "Lcom/unity3d/ironsourceads/AdSize;", "Lcom/unity3d/ironsourceads/AdSize;", "size", "<init>", "(Lcom/unity3d/ironsourceads/AdSize;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    public static final class c implements InterfaceC13502g3 {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        private final AdSize size;

        public c(@NotNull AdSize size) {
            Intrinsics.m151744j(size, "size");
            this.size = size;
        }

        /* JADX WARN: Code duplicated, block: B:25:0x004d  */
        @Override // com.json.InterfaceC13502g3
        /* JADX INFO: renamed from: a */
        public void mo94529a(@NotNull Map<String, Object> bundle) {
            int i3;
            Intrinsics.m151744j(bundle, "bundle");
            String sizeDescription = this.size.getSizeDescription();
            int iHashCode = sizeDescription.hashCode();
            if (iHashCode != -96588539) {
                if (iHashCode != 72205083) {
                    if (iHashCode != 446888797) {
                        if (iHashCode == 1951953708 && sizeDescription.equals(C13775l.f101742a)) {
                            i3 = 1;
                        } else {
                            i3 = 0;
                        }
                    } else if (sizeDescription.equals(C13775l.f101745d)) {
                        i3 = 4;
                    } else {
                        i3 = 0;
                    }
                } else if (sizeDescription.equals(C13775l.f101743b)) {
                    i3 = 2;
                } else {
                    i3 = 0;
                }
            } else if (sizeDescription.equals(C13775l.f101748g)) {
                i3 = 3;
            } else {
                i3 = 0;
            }
            bundle.put(C13775l.f101749h, Integer.valueOf(i3));
        }
    }

    /* JADX INFO: renamed from: com.ironsource.f3$d, reason: from toString */
    /* JADX INFO: loaded from: classes7.dex */
    @Metadata(m150670d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010\u0003\u001a\u00020\u0002HÂ\u0003J\u001c\u0010\u0003\u001a\u00020\u00072\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u0004H\u0016J\u0013\u0010\u0003\u001a\u00020\u00002\b\b\u0002\u0010\b\u001a\u00020\u0002HÆ\u0001J\t\u0010\t\u001a\u00020\u0002HÖ\u0001J\t\u0010\u000b\u001a\u00020\nHÖ\u0001J\u0013\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0005HÖ\u0003R\u0014\u0010\b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000f¨\u0006\u0012"}, m150671d2 = {"Lcom/ironsource/f3$d;", "Lcom/ironsource/g3;", "", "a", "", "", "bundle", "", "auctionId", "toString", "", "hashCode", "other", "", "equals", "Ljava/lang/String;", "<init>", "(Ljava/lang/String;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    public static final /* data */ class AuctionId implements InterfaceC13502g3 {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        private final String auctionId;

        public AuctionId(@NotNull String auctionId) {
            Intrinsics.m151744j(auctionId, "auctionId");
            this.auctionId = auctionId;
        }

        /* JADX INFO: renamed from: a */
        public static /* synthetic */ AuctionId m94533a(AuctionId auctionId, String str, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                str = auctionId.auctionId;
            }
            return auctionId.m94535a(str);
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        private final String getAuctionId() {
            return this.auctionId;
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final AuctionId m94535a(@NotNull String auctionId) {
            Intrinsics.m151744j(auctionId, "auctionId");
            return new AuctionId(auctionId);
        }

        @Override // com.json.InterfaceC13502g3
        /* JADX INFO: renamed from: a */
        public void mo94529a(@NotNull Map<String, Object> bundle) {
            Intrinsics.m151744j(bundle, "bundle");
            bundle.put("auctionId", this.auctionId);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof AuctionId) && Intrinsics.m151739e(this.auctionId, ((AuctionId) other).auctionId);
        }

        public int hashCode() {
            return this.auctionId.hashCode();
        }

        @NotNull
        public String toString() {
            return "AuctionId(auctionId=" + this.auctionId + ')';
        }
    }

    /* JADX INFO: renamed from: com.ironsource.f3$e, reason: from toString */
    /* JADX INFO: loaded from: classes13.dex */
    @Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\t\u001a\u00020\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010\u0003\u001a\u00020\u0002HÂ\u0003J\u001c\u0010\u0003\u001a\u00020\b2\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0016J\u0013\u0010\u0003\u001a\u00020\u00002\b\b\u0002\u0010\t\u001a\u00020\u0002HÆ\u0001J\t\u0010\n\u001a\u00020\u0005HÖ\u0001J\t\u0010\u000b\u001a\u00020\u0002HÖ\u0001J\u0013\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0006HÖ\u0003R\u0014\u0010\t\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000f¨\u0006\u0012"}, m150671d2 = {"Lcom/ironsource/f3$e;", "Lcom/ironsource/g3;", "", "a", "", "", "", "bundle", "", "value", "toString", "hashCode", "other", "", "equals", "I", "<init>", "(I)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    public static final /* data */ class DemandOnly implements InterfaceC13502g3 {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final int value;

        public DemandOnly(int i3) {
            this.value = i3;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        private final int getValue() {
            return this.value;
        }

        /* JADX INFO: renamed from: a */
        public static /* synthetic */ DemandOnly m94537a(DemandOnly demandOnly, int i3, int i4, Object obj) {
            if ((i4 & 1) != 0) {
                i3 = demandOnly.value;
            }
            return demandOnly.m94538a(i3);
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final DemandOnly m94538a(int value) {
            return new DemandOnly(value);
        }

        @Override // com.json.InterfaceC13502g3
        /* JADX INFO: renamed from: a */
        public void mo94529a(@NotNull Map<String, Object> bundle) {
            Intrinsics.m151744j(bundle, "bundle");
            bundle.put(IronSourceConstants.EVENTS_DEMAND_ONLY, Integer.valueOf(this.value));
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof DemandOnly) && this.value == ((DemandOnly) other).value;
        }

        public int hashCode() {
            return this.value;
        }

        @NotNull
        public String toString() {
            return "DemandOnly(value=" + this.value + ')';
        }
    }

    /* JADX INFO: renamed from: com.ironsource.f3$f, reason: from toString */
    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(m150670d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\t\u001a\u00020\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010\u0003\u001a\u00020\u0002HÂ\u0003J\u001c\u0010\u0003\u001a\u00020\b2\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0016J\u0013\u0010\u0003\u001a\u00020\u00002\b\b\u0002\u0010\t\u001a\u00020\u0002HÆ\u0001J\t\u0010\n\u001a\u00020\u0005HÖ\u0001J\t\u0010\f\u001a\u00020\u000bHÖ\u0001J\u0013\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0006HÖ\u0003R\u0014\u0010\t\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0010¨\u0006\u0013"}, m150671d2 = {"Lcom/ironsource/f3$f;", "Lcom/ironsource/g3;", "", "a", "", "", "", "bundle", "", IronSourceConstants.EVENTS_DURATION, "toString", "", "hashCode", "other", "", "equals", "J", "<init>", "(J)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    public static final /* data */ class Duration implements InterfaceC13502g3 {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final long duration;

        public Duration(long j3) {
            this.duration = j3;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        private final long getDuration() {
            return this.duration;
        }

        /* JADX INFO: renamed from: a */
        public static /* synthetic */ Duration m94540a(Duration duration, long j3, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                j3 = duration.duration;
            }
            return duration.m94541a(j3);
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final Duration m94541a(long duration) {
            return new Duration(duration);
        }

        @Override // com.json.InterfaceC13502g3
        /* JADX INFO: renamed from: a */
        public void mo94529a(@NotNull Map<String, Object> bundle) {
            Intrinsics.m151744j(bundle, "bundle");
            bundle.put(IronSourceConstants.EVENTS_DURATION, Long.valueOf(this.duration));
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Duration) && this.duration == ((Duration) other).duration;
        }

        public int hashCode() {
            return AbstractC3742q.m42684a(this.duration);
        }

        @NotNull
        public String toString() {
            return "Duration(duration=" + this.duration + ')';
        }
    }

    /* JADX INFO: renamed from: com.ironsource.f3$g, reason: from toString */
    /* JADX INFO: loaded from: classes.dex */
    @Metadata(m150670d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010\u0003\u001a\u00020\u0002HÂ\u0003J\u001c\u0010\u0003\u001a\u00020\u00072\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u0004H\u0016J\u0013\u0010\u0003\u001a\u00020\u00002\b\b\u0002\u0010\b\u001a\u00020\u0002HÆ\u0001J\t\u0010\t\u001a\u00020\u0002HÖ\u0001J\t\u0010\u000b\u001a\u00020\nHÖ\u0001J\u0013\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0005HÖ\u0003R\u0014\u0010\b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000f¨\u0006\u0012"}, m150671d2 = {"Lcom/ironsource/f3$g;", "Lcom/ironsource/g3;", "", "a", "", "", "bundle", "", "dynamicSourceId", "toString", "", "hashCode", "other", "", "equals", "Ljava/lang/String;", "<init>", "(Ljava/lang/String;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    public static final /* data */ class DynamicDemandSourceId implements InterfaceC13502g3 {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        private final String dynamicSourceId;

        public DynamicDemandSourceId(@NotNull String dynamicSourceId) {
            Intrinsics.m151744j(dynamicSourceId, "dynamicSourceId");
            this.dynamicSourceId = dynamicSourceId;
        }

        /* JADX INFO: renamed from: a */
        public static /* synthetic */ DynamicDemandSourceId m94542a(DynamicDemandSourceId dynamicDemandSourceId, String str, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                str = dynamicDemandSourceId.dynamicSourceId;
            }
            return dynamicDemandSourceId.m94544a(str);
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        private final String getDynamicSourceId() {
            return this.dynamicSourceId;
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final DynamicDemandSourceId m94544a(@NotNull String dynamicSourceId) {
            Intrinsics.m151744j(dynamicSourceId, "dynamicSourceId");
            return new DynamicDemandSourceId(dynamicSourceId);
        }

        @Override // com.json.InterfaceC13502g3
        /* JADX INFO: renamed from: a */
        public void mo94529a(@NotNull Map<String, Object> bundle) {
            Intrinsics.m151744j(bundle, "bundle");
            bundle.put("dynamicDemandSource", this.dynamicSourceId);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof DynamicDemandSourceId) && Intrinsics.m151739e(this.dynamicSourceId, ((DynamicDemandSourceId) other).dynamicSourceId);
        }

        public int hashCode() {
            return this.dynamicSourceId.hashCode();
        }

        @NotNull
        public String toString() {
            return "DynamicDemandSourceId(dynamicSourceId=" + this.dynamicSourceId + ')';
        }
    }

    /* JADX INFO: renamed from: com.ironsource.f3$h, reason: from toString */
    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(m150670d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010\u0003\u001a\u00020\u0002HÂ\u0003J\u001c\u0010\u0003\u001a\u00020\u00072\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u0004H\u0016J\u0013\u0010\u0003\u001a\u00020\u00002\b\b\u0002\u0010\b\u001a\u00020\u0002HÆ\u0001J\t\u0010\t\u001a\u00020\u0002HÖ\u0001J\t\u0010\u000b\u001a\u00020\nHÖ\u0001J\u0013\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0005HÖ\u0003R\u0014\u0010\b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000f¨\u0006\u0012"}, m150671d2 = {"Lcom/ironsource/f3$h;", "Lcom/ironsource/g3;", "", "a", "", "", "bundle", "", "sourceId", "toString", "", "hashCode", "other", "", "equals", "Ljava/lang/String;", "<init>", "(Ljava/lang/String;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    public static final /* data */ class DynamicSourceId implements InterfaceC13502g3 {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        private final String sourceId;

        public DynamicSourceId(@NotNull String sourceId) {
            Intrinsics.m151744j(sourceId, "sourceId");
            this.sourceId = sourceId;
        }

        /* JADX INFO: renamed from: a */
        public static /* synthetic */ DynamicSourceId m94545a(DynamicSourceId dynamicSourceId, String str, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                str = dynamicSourceId.sourceId;
            }
            return dynamicSourceId.m94547a(str);
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        private final String getSourceId() {
            return this.sourceId;
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final DynamicSourceId m94547a(@NotNull String sourceId) {
            Intrinsics.m151744j(sourceId, "sourceId");
            return new DynamicSourceId(sourceId);
        }

        @Override // com.json.InterfaceC13502g3
        /* JADX INFO: renamed from: a */
        public void mo94529a(@NotNull Map<String, Object> bundle) {
            Intrinsics.m151744j(bundle, "bundle");
            bundle.put("dynamicDemandSource", this.sourceId);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof DynamicSourceId) && Intrinsics.m151739e(this.sourceId, ((DynamicSourceId) other).sourceId);
        }

        public int hashCode() {
            return this.sourceId.hashCode();
        }

        @NotNull
        public String toString() {
            return "DynamicSourceId(sourceId=" + this.sourceId + ')';
        }
    }

    /* JADX INFO: renamed from: com.ironsource.f3$i */
    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(m150670d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tJ\u001c\u0010\u0007\u001a\u00020\u00062\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H\u0016¨\u0006\n"}, m150671d2 = {"Lcom/ironsource/f3$i;", "Lcom/ironsource/g3;", "", "", "", "bundle", "", "a", "<init>", "()V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    public static final class i implements InterfaceC13502g3 {

        /* JADX INFO: renamed from: a */
        @NotNull
        public static final i f100108a = new i();

        private i() {
        }

        @Override // com.json.InterfaceC13502g3
        /* JADX INFO: renamed from: a */
        public void mo94529a(@NotNull Map<String, Object> bundle) {
            Intrinsics.m151744j(bundle, "bundle");
        }
    }

    /* JADX INFO: renamed from: com.ironsource.f3$j, reason: from toString */
    /* JADX INFO: loaded from: classes7.dex */
    @Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\t\u001a\u00020\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010\u0003\u001a\u00020\u0002HÂ\u0003J\u001c\u0010\u0003\u001a\u00020\b2\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0016J\u0013\u0010\u0003\u001a\u00020\u00002\b\b\u0002\u0010\t\u001a\u00020\u0002HÆ\u0001J\t\u0010\n\u001a\u00020\u0005HÖ\u0001J\t\u0010\u000b\u001a\u00020\u0002HÖ\u0001J\u0013\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0006HÖ\u0003R\u0014\u0010\t\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000f¨\u0006\u0012"}, m150671d2 = {"Lcom/ironsource/f3$j;", "Lcom/ironsource/g3;", "", "a", "", "", "", "bundle", "", "code", "toString", "hashCode", "other", "", "equals", "I", "<init>", "(I)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    public static final /* data */ class ErrorCode implements InterfaceC13502g3 {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final int code;

        public ErrorCode(int i3) {
            this.code = i3;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        private final int getCode() {
            return this.code;
        }

        /* JADX INFO: renamed from: a */
        public static /* synthetic */ ErrorCode m94549a(ErrorCode errorCode, int i3, int i4, Object obj) {
            if ((i4 & 1) != 0) {
                i3 = errorCode.code;
            }
            return errorCode.m94550a(i3);
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final ErrorCode m94550a(int code) {
            return new ErrorCode(code);
        }

        @Override // com.json.InterfaceC13502g3
        /* JADX INFO: renamed from: a */
        public void mo94529a(@NotNull Map<String, Object> bundle) {
            Intrinsics.m151744j(bundle, "bundle");
            bundle.put("errorCode", Integer.valueOf(this.code));
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ErrorCode) && this.code == ((ErrorCode) other).code;
        }

        public int hashCode() {
            return this.code;
        }

        @NotNull
        public String toString() {
            return "ErrorCode(code=" + this.code + ')';
        }
    }

    /* JADX INFO: renamed from: com.ironsource.f3$k, reason: from toString */
    /* JADX INFO: loaded from: classes9.dex */
    @Metadata(m150670d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000b\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÂ\u0003J\u001c\u0010\u0003\u001a\u00020\u00072\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u0004H\u0016J\u0015\u0010\u0003\u001a\u00020\u00002\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002HÆ\u0001J\t\u0010\t\u001a\u00020\u0002HÖ\u0001J\t\u0010\u000b\u001a\u00020\nHÖ\u0001J\u0013\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0005HÖ\u0003R\u0016\u0010\b\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000f¨\u0006\u0012"}, m150671d2 = {"Lcom/ironsource/f3$k;", "Lcom/ironsource/g3;", "", "a", "", "", "bundle", "", "reason", "toString", "", "hashCode", "other", "", "equals", "Ljava/lang/String;", "<init>", "(Ljava/lang/String;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    public static final /* data */ class ErrorReason implements InterfaceC13502g3 {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        @Nullable
        private final String reason;

        public ErrorReason(@Nullable String str) {
            this.reason = str;
        }

        /* JADX INFO: renamed from: a */
        public static /* synthetic */ ErrorReason m94551a(ErrorReason errorReason, String str, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                str = errorReason.reason;
            }
            return errorReason.m94553a(str);
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        private final String getReason() {
            return this.reason;
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final ErrorReason m94553a(@Nullable String reason) {
            return new ErrorReason(reason);
        }

        @Override // com.json.InterfaceC13502g3
        /* JADX INFO: renamed from: a */
        public void mo94529a(@NotNull Map<String, Object> bundle) {
            Intrinsics.m151744j(bundle, "bundle");
            String str = this.reason;
            if (str == null || str.length() == 0) {
                return;
            }
            bundle.put("reason", this.reason);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ErrorReason) && Intrinsics.m151739e(this.reason, ((ErrorReason) other).reason);
        }

        public int hashCode() {
            String str = this.reason;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        @NotNull
        public String toString() {
            return "ErrorReason(reason=" + this.reason + ')';
        }
    }

    /* JADX INFO: renamed from: com.ironsource.f3$l, reason: from toString */
    /* JADX INFO: loaded from: classes10.dex */
    @Metadata(m150670d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010\u0003\u001a\u00020\u0002HÂ\u0003J\u001c\u0010\u0003\u001a\u00020\u00072\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u0004H\u0016J\u0013\u0010\u0003\u001a\u00020\u00002\b\b\u0002\u0010\b\u001a\u00020\u0002HÆ\u0001J\t\u0010\t\u001a\u00020\u0002HÖ\u0001J\t\u0010\u000b\u001a\u00020\nHÖ\u0001J\u0013\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0005HÖ\u0003R\u0014\u0010\b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000f¨\u0006\u0012"}, m150671d2 = {"Lcom/ironsource/f3$l;", "Lcom/ironsource/g3;", "", "a", "", "", "bundle", "", "value", "toString", "", "hashCode", "other", "", "equals", "Ljava/lang/String;", "<init>", "(Ljava/lang/String;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    public static final /* data */ class Ext1 implements InterfaceC13502g3 {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        private final String value;

        public Ext1(@NotNull String value) {
            Intrinsics.m151744j(value, "value");
            this.value = value;
        }

        /* JADX INFO: renamed from: a */
        public static /* synthetic */ Ext1 m94554a(Ext1 ext1, String str, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                str = ext1.value;
            }
            return ext1.m94556a(str);
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        private final String getValue() {
            return this.value;
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final Ext1 m94556a(@NotNull String value) {
            Intrinsics.m151744j(value, "value");
            return new Ext1(value);
        }

        @Override // com.json.InterfaceC13502g3
        /* JADX INFO: renamed from: a */
        public void mo94529a(@NotNull Map<String, Object> bundle) {
            Intrinsics.m151744j(bundle, "bundle");
            bundle.put(IronSourceConstants.EVENTS_EXT1, this.value);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Ext1) && Intrinsics.m151739e(this.value, ((Ext1) other).value);
        }

        public int hashCode() {
            return this.value.hashCode();
        }

        @NotNull
        public String toString() {
            return "Ext1(value=" + this.value + ')';
        }
    }

    /* JADX INFO: renamed from: com.ironsource.f3$m, reason: from toString */
    /* JADX INFO: loaded from: classes13.dex */
    @Metadata(m150670d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000b\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÂ\u0003J\u001c\u0010\u0003\u001a\u00020\b2\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0016J\u0015\u0010\u0003\u001a\u00020\u00002\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002HÆ\u0001J\t\u0010\n\u001a\u00020\u0005HÖ\u0001J\t\u0010\f\u001a\u00020\u000bHÖ\u0001J\u0013\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0006HÖ\u0003R\u0016\u0010\t\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0010¨\u0006\u0013"}, m150671d2 = {"Lcom/ironsource/f3$m;", "Lcom/ironsource/g3;", "Lorg/json/JSONObject;", "a", "", "", "", "bundle", "", "genericParams", "toString", "", "hashCode", "other", "", "equals", "Lorg/json/JSONObject;", "<init>", "(Lorg/json/JSONObject;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    public static final /* data */ class GenericParams implements InterfaceC13502g3 {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        @Nullable
        private final JSONObject genericParams;

        public GenericParams(@Nullable JSONObject jSONObject) {
            this.genericParams = jSONObject;
        }

        /* JADX INFO: renamed from: a */
        public static /* synthetic */ GenericParams m94557a(GenericParams genericParams, JSONObject jSONObject, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                jSONObject = genericParams.genericParams;
            }
            return genericParams.m94559a(jSONObject);
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        private final JSONObject getGenericParams() {
            return this.genericParams;
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final GenericParams m94559a(@Nullable JSONObject genericParams) {
            return new GenericParams(genericParams);
        }

        @Override // com.json.InterfaceC13502g3
        /* JADX INFO: renamed from: a */
        public void mo94529a(@NotNull Map<String, Object> bundle) {
            Intrinsics.m151744j(bundle, "bundle");
            JSONObject jSONObject = this.genericParams;
            if (jSONObject == null) {
                return;
            }
            bundle.put("genericParams", jSONObject);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof GenericParams) && Intrinsics.m151739e(this.genericParams, ((GenericParams) other).genericParams);
        }

        public int hashCode() {
            JSONObject jSONObject = this.genericParams;
            if (jSONObject == null) {
                return 0;
            }
            return jSONObject.hashCode();
        }

        @NotNull
        public String toString() {
            return "GenericParams(genericParams=" + this.genericParams + ')';
        }
    }

    /* JADX INFO: renamed from: com.ironsource.f3$n, reason: from toString */
    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\t\u001a\u00020\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010\u0003\u001a\u00020\u0002HÂ\u0003J\u001c\u0010\u0003\u001a\u00020\b2\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0016J\u0013\u0010\u0003\u001a\u00020\u00002\b\b\u0002\u0010\t\u001a\u00020\u0002HÆ\u0001J\t\u0010\n\u001a\u00020\u0005HÖ\u0001J\t\u0010\u000b\u001a\u00020\u0002HÖ\u0001J\u0013\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0006HÖ\u0003R\u0014\u0010\t\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000f¨\u0006\u0012"}, m150671d2 = {"Lcom/ironsource/f3$n;", "Lcom/ironsource/g3;", "", "a", "", "", "", "bundle", "", "instanceType", "toString", "hashCode", "other", "", "equals", "I", "<init>", "(I)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    public static final /* data */ class InstanceType implements InterfaceC13502g3 {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final int instanceType;

        public InstanceType(int i3) {
            this.instanceType = i3;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        private final int getInstanceType() {
            return this.instanceType;
        }

        /* JADX INFO: renamed from: a */
        public static /* synthetic */ InstanceType m94561a(InstanceType instanceType, int i3, int i4, Object obj) {
            if ((i4 & 1) != 0) {
                i3 = instanceType.instanceType;
            }
            return instanceType.m94562a(i3);
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final InstanceType m94562a(int instanceType) {
            return new InstanceType(instanceType);
        }

        @Override // com.json.InterfaceC13502g3
        /* JADX INFO: renamed from: a */
        public void mo94529a(@NotNull Map<String, Object> bundle) {
            Intrinsics.m151744j(bundle, "bundle");
            bundle.put("instanceType", Integer.valueOf(this.instanceType));
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof InstanceType) && this.instanceType == ((InstanceType) other).instanceType;
        }

        public int hashCode() {
            return this.instanceType;
        }

        @NotNull
        public String toString() {
            return "InstanceType(instanceType=" + this.instanceType + ')';
        }
    }

    /* JADX INFO: renamed from: com.ironsource.f3$o, reason: from toString */
    @Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\t\u001a\u00020\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010\u0003\u001a\u00020\u0002HÂ\u0003J\u001c\u0010\u0003\u001a\u00020\b2\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0016J\u0013\u0010\u0003\u001a\u00020\u00002\b\b\u0002\u0010\t\u001a\u00020\u0002HÆ\u0001J\t\u0010\n\u001a\u00020\u0005HÖ\u0001J\t\u0010\u000b\u001a\u00020\u0002HÖ\u0001J\u0013\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0006HÖ\u0003R\u0014\u0010\t\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000f¨\u0006\u0012"}, m150671d2 = {"Lcom/ironsource/f3$o;", "Lcom/ironsource/g3;", "", "a", "", "", "", "bundle", "", "value", "toString", "hashCode", "other", "", "equals", "I", "<init>", "(I)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    public static final /* data */ class MultipleAdObjects implements InterfaceC13502g3 {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final int value;

        public MultipleAdObjects(int i3) {
            this.value = i3;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        private final int getValue() {
            return this.value;
        }

        /* JADX INFO: renamed from: a */
        public static /* synthetic */ MultipleAdObjects m94564a(MultipleAdObjects multipleAdObjects, int i3, int i4, Object obj) {
            if ((i4 & 1) != 0) {
                i3 = multipleAdObjects.value;
            }
            return multipleAdObjects.m94565a(i3);
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final MultipleAdObjects m94565a(int value) {
            return new MultipleAdObjects(value);
        }

        @Override // com.json.InterfaceC13502g3
        /* JADX INFO: renamed from: a */
        public void mo94529a(@NotNull Map<String, Object> bundle) {
            Intrinsics.m151744j(bundle, "bundle");
            bundle.put("isMultipleAdObjects", Integer.valueOf(this.value));
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof MultipleAdObjects) && this.value == ((MultipleAdObjects) other).value;
        }

        public int hashCode() {
            return this.value;
        }

        @NotNull
        public String toString() {
            return "MultipleAdObjects(value=" + this.value + ')';
        }
    }

    /* JADX INFO: renamed from: com.ironsource.f3$p, reason: from toString */
    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\t\u001a\u00020\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010\u0003\u001a\u00020\u0002HÂ\u0003J\u001c\u0010\u0003\u001a\u00020\b2\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0016J\u0013\u0010\u0003\u001a\u00020\u00002\b\b\u0002\u0010\t\u001a\u00020\u0002HÆ\u0001J\t\u0010\n\u001a\u00020\u0005HÖ\u0001J\t\u0010\u000b\u001a\u00020\u0002HÖ\u0001J\u0013\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0006HÖ\u0003R\u0014\u0010\t\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000f¨\u0006\u0012"}, m150671d2 = {"Lcom/ironsource/f3$p;", "Lcom/ironsource/g3;", "", "a", "", "", "", "bundle", "", "value", "toString", "hashCode", "other", "", "equals", "I", "<init>", "(I)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    public static final /* data */ class OneFlow implements InterfaceC13502g3 {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final int value;

        public OneFlow(int i3) {
            this.value = i3;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        private final int getValue() {
            return this.value;
        }

        /* JADX INFO: renamed from: a */
        public static /* synthetic */ OneFlow m94567a(OneFlow oneFlow, int i3, int i4, Object obj) {
            if ((i4 & 1) != 0) {
                i3 = oneFlow.value;
            }
            return oneFlow.m94568a(i3);
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final OneFlow m94568a(int value) {
            return new OneFlow(value);
        }

        @Override // com.json.InterfaceC13502g3
        /* JADX INFO: renamed from: a */
        public void mo94529a(@NotNull Map<String, Object> bundle) {
            Intrinsics.m151744j(bundle, "bundle");
            bundle.put("isOneFlow", Integer.valueOf(this.value));
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof OneFlow) && this.value == ((OneFlow) other).value;
        }

        public int hashCode() {
            return this.value;
        }

        @NotNull
        public String toString() {
            return "OneFlow(value=" + this.value + ')';
        }
    }

    /* JADX INFO: renamed from: com.ironsource.f3$q, reason: from toString */
    /* JADX INFO: loaded from: classes.dex */
    @Metadata(m150670d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010\u0003\u001a\u00020\u0002HÂ\u0003J\u001c\u0010\u0003\u001a\u00020\u00072\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u0004H\u0016J\u0013\u0010\u0003\u001a\u00020\u00002\b\b\u0002\u0010\b\u001a\u00020\u0002HÆ\u0001J\t\u0010\t\u001a\u00020\u0002HÖ\u0001J\t\u0010\u000b\u001a\u00020\nHÖ\u0001J\u0013\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0005HÖ\u0003R\u0014\u0010\b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000f¨\u0006\u0012"}, m150671d2 = {"Lcom/ironsource/f3$q;", "Lcom/ironsource/g3;", "", "a", "", "", "bundle", "", "value", "toString", "", "hashCode", "other", "", "equals", "Ljava/lang/String;", "<init>", "(Ljava/lang/String;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    public static final /* data */ class Placement implements InterfaceC13502g3 {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        private final String value;

        public Placement(@NotNull String value) {
            Intrinsics.m151744j(value, "value");
            this.value = value;
        }

        /* JADX INFO: renamed from: a */
        public static /* synthetic */ Placement m94569a(Placement placement, String str, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                str = placement.value;
            }
            return placement.m94571a(str);
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        private final String getValue() {
            return this.value;
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final Placement m94571a(@NotNull String value) {
            Intrinsics.m151744j(value, "value");
            return new Placement(value);
        }

        @Override // com.json.InterfaceC13502g3
        /* JADX INFO: renamed from: a */
        public void mo94529a(@NotNull Map<String, Object> bundle) {
            Intrinsics.m151744j(bundle, "bundle");
            bundle.put("placement", this.value);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Placement) && Intrinsics.m151739e(this.value, ((Placement) other).value);
        }

        public int hashCode() {
            return this.value.hashCode();
        }

        @NotNull
        public String toString() {
            return "Placement(value=" + this.value + ')';
        }
    }

    /* JADX INFO: renamed from: com.ironsource.f3$r, reason: from toString */
    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\t\u001a\u00020\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010\u0003\u001a\u00020\u0002HÂ\u0003J\u001c\u0010\u0003\u001a\u00020\b2\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0016J\u0013\u0010\u0003\u001a\u00020\u00002\b\b\u0002\u0010\t\u001a\u00020\u0002HÆ\u0001J\t\u0010\n\u001a\u00020\u0005HÖ\u0001J\t\u0010\u000b\u001a\u00020\u0002HÖ\u0001J\u0013\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0006HÖ\u0003R\u0014\u0010\t\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000f¨\u0006\u0012"}, m150671d2 = {"Lcom/ironsource/f3$r;", "Lcom/ironsource/g3;", "", "a", "", "", "", "bundle", "", IronSourceConstants.EVENTS_PROGRAMMATIC, "toString", "hashCode", "other", "", "equals", "I", "<init>", "(I)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    public static final /* data */ class Programmatic implements InterfaceC13502g3 {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final int programmatic;

        public Programmatic(int i3) {
            this.programmatic = i3;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        private final int getProgrammatic() {
            return this.programmatic;
        }

        /* JADX INFO: renamed from: a */
        public static /* synthetic */ Programmatic m94573a(Programmatic programmatic, int i3, int i4, Object obj) {
            if ((i4 & 1) != 0) {
                i3 = programmatic.programmatic;
            }
            return programmatic.m94574a(i3);
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final Programmatic m94574a(int programmatic) {
            return new Programmatic(programmatic);
        }

        @Override // com.json.InterfaceC13502g3
        /* JADX INFO: renamed from: a */
        public void mo94529a(@NotNull Map<String, Object> bundle) {
            Intrinsics.m151744j(bundle, "bundle");
            bundle.put(IronSourceConstants.EVENTS_PROGRAMMATIC, Integer.valueOf(this.programmatic));
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Programmatic) && this.programmatic == ((Programmatic) other).programmatic;
        }

        public int hashCode() {
            return this.programmatic;
        }

        @NotNull
        public String toString() {
            return "Programmatic(programmatic=" + this.programmatic + ')';
        }
    }

    /* JADX INFO: renamed from: com.ironsource.f3$s, reason: from toString */
    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(m150670d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010\u0003\u001a\u00020\u0002HÂ\u0003J\u001c\u0010\u0003\u001a\u00020\u00072\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u0004H\u0016J\u0013\u0010\u0003\u001a\u00020\u00002\b\b\u0002\u0010\b\u001a\u00020\u0002HÆ\u0001J\t\u0010\t\u001a\u00020\u0002HÖ\u0001J\t\u0010\u000b\u001a\u00020\nHÖ\u0001J\u0013\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0005HÖ\u0003R\u0014\u0010\b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000f¨\u0006\u0012"}, m150671d2 = {"Lcom/ironsource/f3$s;", "Lcom/ironsource/g3;", "", "a", "", "", "bundle", "", "sourceName", "toString", "", "hashCode", "other", "", "equals", "Ljava/lang/String;", "<init>", "(Ljava/lang/String;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    public static final /* data */ class Provider implements InterfaceC13502g3 {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        private final String sourceName;

        public Provider(@NotNull String sourceName) {
            Intrinsics.m151744j(sourceName, "sourceName");
            this.sourceName = sourceName;
        }

        /* JADX INFO: renamed from: a */
        public static /* synthetic */ Provider m94575a(Provider provider, String str, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                str = provider.sourceName;
            }
            return provider.m94577a(str);
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        private final String getSourceName() {
            return this.sourceName;
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final Provider m94577a(@NotNull String sourceName) {
            Intrinsics.m151744j(sourceName, "sourceName");
            return new Provider(sourceName);
        }

        @Override // com.json.InterfaceC13502g3
        /* JADX INFO: renamed from: a */
        public void mo94529a(@NotNull Map<String, Object> bundle) {
            Intrinsics.m151744j(bundle, "bundle");
            bundle.put(IronSourceConstants.EVENTS_PROVIDER, this.sourceName);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Provider) && Intrinsics.m151739e(this.sourceName, ((Provider) other).sourceName);
        }

        public int hashCode() {
            return this.sourceName.hashCode();
        }

        @NotNull
        public String toString() {
            return "Provider(sourceName=" + this.sourceName + ')';
        }
    }

    /* JADX INFO: renamed from: com.ironsource.f3$t, reason: from toString */
    /* JADX INFO: loaded from: classes7.dex */
    @Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\t\u001a\u00020\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010\u0003\u001a\u00020\u0002HÂ\u0003J\u001c\u0010\u0003\u001a\u00020\b2\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0016J\u0013\u0010\u0003\u001a\u00020\u00002\b\b\u0002\u0010\t\u001a\u00020\u0002HÆ\u0001J\t\u0010\n\u001a\u00020\u0005HÖ\u0001J\t\u0010\u000b\u001a\u00020\u0002HÖ\u0001J\u0013\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0006HÖ\u0003R\u0014\u0010\t\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000f¨\u0006\u0012"}, m150671d2 = {"Lcom/ironsource/f3$t;", "Lcom/ironsource/g3;", "", "a", "", "", "", "bundle", "", "value", "toString", "hashCode", "other", "", "equals", "I", "<init>", "(I)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    public static final /* data */ class RewardAmount implements InterfaceC13502g3 {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final int value;

        public RewardAmount(int i3) {
            this.value = i3;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        private final int getValue() {
            return this.value;
        }

        /* JADX INFO: renamed from: a */
        public static /* synthetic */ RewardAmount m94579a(RewardAmount rewardAmount, int i3, int i4, Object obj) {
            if ((i4 & 1) != 0) {
                i3 = rewardAmount.value;
            }
            return rewardAmount.m94580a(i3);
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final RewardAmount m94580a(int value) {
            return new RewardAmount(value);
        }

        @Override // com.json.InterfaceC13502g3
        /* JADX INFO: renamed from: a */
        public void mo94529a(@NotNull Map<String, Object> bundle) {
            Intrinsics.m151744j(bundle, "bundle");
            bundle.put(IronSourceConstants.EVENTS_REWARD_AMOUNT, Integer.valueOf(this.value));
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof RewardAmount) && this.value == ((RewardAmount) other).value;
        }

        public int hashCode() {
            return this.value;
        }

        @NotNull
        public String toString() {
            return "RewardAmount(value=" + this.value + ')';
        }
    }

    /* JADX INFO: renamed from: com.ironsource.f3$u, reason: from toString */
    /* JADX INFO: loaded from: classes9.dex */
    @Metadata(m150670d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010\u0003\u001a\u00020\u0002HÂ\u0003J\u001c\u0010\u0003\u001a\u00020\u00072\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u0004H\u0016J\u0013\u0010\u0003\u001a\u00020\u00002\b\b\u0002\u0010\b\u001a\u00020\u0002HÆ\u0001J\t\u0010\t\u001a\u00020\u0002HÖ\u0001J\t\u0010\u000b\u001a\u00020\nHÖ\u0001J\u0013\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0005HÖ\u0003R\u0014\u0010\b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000f¨\u0006\u0012"}, m150671d2 = {"Lcom/ironsource/f3$u;", "Lcom/ironsource/g3;", "", "a", "", "", "bundle", "", "value", "toString", "", "hashCode", "other", "", "equals", "Ljava/lang/String;", "<init>", "(Ljava/lang/String;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    public static final /* data */ class RewardName implements InterfaceC13502g3 {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        private final String value;

        public RewardName(@NotNull String value) {
            Intrinsics.m151744j(value, "value");
            this.value = value;
        }

        /* JADX INFO: renamed from: a */
        public static /* synthetic */ RewardName m94581a(RewardName rewardName, String str, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                str = rewardName.value;
            }
            return rewardName.m94583a(str);
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        private final String getValue() {
            return this.value;
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final RewardName m94583a(@NotNull String value) {
            Intrinsics.m151744j(value, "value");
            return new RewardName(value);
        }

        @Override // com.json.InterfaceC13502g3
        /* JADX INFO: renamed from: a */
        public void mo94529a(@NotNull Map<String, Object> bundle) {
            Intrinsics.m151744j(bundle, "bundle");
            bundle.put(IronSourceConstants.EVENTS_REWARD_NAME, this.value);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof RewardName) && Intrinsics.m151739e(this.value, ((RewardName) other).value);
        }

        public int hashCode() {
            return this.value.hashCode();
        }

        @NotNull
        public String toString() {
            return "RewardName(value=" + this.value + ')';
        }
    }

    /* JADX INFO: renamed from: com.ironsource.f3$v, reason: from toString */
    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(m150670d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010\u0003\u001a\u00020\u0002HÂ\u0003J\u001c\u0010\u0003\u001a\u00020\u00072\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u0004H\u0016J\u0013\u0010\u0003\u001a\u00020\u00002\b\b\u0002\u0010\b\u001a\u00020\u0002HÆ\u0001J\t\u0010\t\u001a\u00020\u0002HÖ\u0001J\t\u0010\u000b\u001a\u00020\nHÖ\u0001J\u0013\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0005HÖ\u0003R\u0014\u0010\b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000f¨\u0006\u0012"}, m150671d2 = {"Lcom/ironsource/f3$v;", "Lcom/ironsource/g3;", "", "a", "", "", "bundle", "", "version", "toString", "", "hashCode", "other", "", "equals", "Ljava/lang/String;", "<init>", "(Ljava/lang/String;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    public static final /* data */ class SdkVersion implements InterfaceC13502g3 {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        private final String version;

        public SdkVersion(@NotNull String version) {
            Intrinsics.m151744j(version, "version");
            this.version = version;
        }

        /* JADX INFO: renamed from: a */
        public static /* synthetic */ SdkVersion m94584a(SdkVersion sdkVersion, String str, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                str = sdkVersion.version;
            }
            return sdkVersion.m94586a(str);
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        private final String getVersion() {
            return this.version;
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final SdkVersion m94586a(@NotNull String version) {
            Intrinsics.m151744j(version, "version");
            return new SdkVersion(version);
        }

        @Override // com.json.InterfaceC13502g3
        /* JADX INFO: renamed from: a */
        public void mo94529a(@NotNull Map<String, Object> bundle) {
            Intrinsics.m151744j(bundle, "bundle");
            bundle.put(IronSourceConstants.EVENTS_PROVIDER_SDK_VERSION, this.version);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SdkVersion) && Intrinsics.m151739e(this.version, ((SdkVersion) other).version);
        }

        public int hashCode() {
            return this.version.hashCode();
        }

        @NotNull
        public String toString() {
            return "SdkVersion(version=" + this.version + ')';
        }
    }

    /* JADX INFO: renamed from: com.ironsource.f3$w, reason: from toString */
    /* JADX INFO: loaded from: classes10.dex */
    @Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\t\u001a\u00020\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010\u0003\u001a\u00020\u0002HÂ\u0003J\u001c\u0010\u0003\u001a\u00020\b2\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0016J\u0013\u0010\u0003\u001a\u00020\u00002\b\b\u0002\u0010\t\u001a\u00020\u0002HÆ\u0001J\t\u0010\n\u001a\u00020\u0005HÖ\u0001J\t\u0010\u000b\u001a\u00020\u0002HÖ\u0001J\u0013\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0006HÖ\u0003R\u0014\u0010\t\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000f¨\u0006\u0012"}, m150671d2 = {"Lcom/ironsource/f3$w;", "Lcom/ironsource/g3;", "", "a", "", "", "", "bundle", "", "sessionDepth", "toString", "hashCode", "other", "", "equals", "I", "<init>", "(I)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    public static final /* data */ class SessionDepth implements InterfaceC13502g3 {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final int sessionDepth;

        public SessionDepth(int i3) {
            this.sessionDepth = i3;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        private final int getSessionDepth() {
            return this.sessionDepth;
        }

        /* JADX INFO: renamed from: a */
        public static /* synthetic */ SessionDepth m94588a(SessionDepth sessionDepth, int i3, int i4, Object obj) {
            if ((i4 & 1) != 0) {
                i3 = sessionDepth.sessionDepth;
            }
            return sessionDepth.m94589a(i3);
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final SessionDepth m94589a(int sessionDepth) {
            return new SessionDepth(sessionDepth);
        }

        @Override // com.json.InterfaceC13502g3
        /* JADX INFO: renamed from: a */
        public void mo94529a(@NotNull Map<String, Object> bundle) {
            Intrinsics.m151744j(bundle, "bundle");
            bundle.put("sessionDepth", Integer.valueOf(this.sessionDepth));
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SessionDepth) && this.sessionDepth == ((SessionDepth) other).sessionDepth;
        }

        public int hashCode() {
            return this.sessionDepth;
        }

        @NotNull
        public String toString() {
            return "SessionDepth(sessionDepth=" + this.sessionDepth + ')';
        }
    }

    /* JADX INFO: renamed from: com.ironsource.f3$x, reason: from toString */
    /* JADX INFO: loaded from: classes13.dex */
    @Metadata(m150670d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010\u0003\u001a\u00020\u0002HÂ\u0003J\u001c\u0010\u0003\u001a\u00020\u00072\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u0004H\u0016J\u0013\u0010\u0003\u001a\u00020\u00002\b\b\u0002\u0010\b\u001a\u00020\u0002HÆ\u0001J\t\u0010\t\u001a\u00020\u0002HÖ\u0001J\t\u0010\u000b\u001a\u00020\nHÖ\u0001J\u0013\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0005HÖ\u0003R\u0014\u0010\b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000f¨\u0006\u0012"}, m150671d2 = {"Lcom/ironsource/f3$x;", "Lcom/ironsource/g3;", "", "a", "", "", "bundle", "", "subProviderId", "toString", "", "hashCode", "other", "", "equals", "Ljava/lang/String;", "<init>", "(Ljava/lang/String;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    public static final /* data */ class SubProviderId implements InterfaceC13502g3 {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        private final String subProviderId;

        public SubProviderId(@NotNull String subProviderId) {
            Intrinsics.m151744j(subProviderId, "subProviderId");
            this.subProviderId = subProviderId;
        }

        /* JADX INFO: renamed from: a */
        public static /* synthetic */ SubProviderId m94590a(SubProviderId subProviderId, String str, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                str = subProviderId.subProviderId;
            }
            return subProviderId.m94592a(str);
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        private final String getSubProviderId() {
            return this.subProviderId;
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final SubProviderId m94592a(@NotNull String subProviderId) {
            Intrinsics.m151744j(subProviderId, "subProviderId");
            return new SubProviderId(subProviderId);
        }

        @Override // com.json.InterfaceC13502g3
        /* JADX INFO: renamed from: a */
        public void mo94529a(@NotNull Map<String, Object> bundle) {
            Intrinsics.m151744j(bundle, "bundle");
            bundle.put("spId", this.subProviderId);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SubProviderId) && Intrinsics.m151739e(this.subProviderId, ((SubProviderId) other).subProviderId);
        }

        public int hashCode() {
            return this.subProviderId.hashCode();
        }

        @NotNull
        public String toString() {
            return "SubProviderId(subProviderId=" + this.subProviderId + ')';
        }
    }

    /* JADX INFO: renamed from: com.ironsource.f3$y, reason: from toString */
    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(m150670d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010\u0003\u001a\u00020\u0002HÂ\u0003J\u001c\u0010\u0003\u001a\u00020\u00072\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u0004H\u0016J\u0013\u0010\u0003\u001a\u00020\u00002\b\b\u0002\u0010\b\u001a\u00020\u0002HÆ\u0001J\t\u0010\t\u001a\u00020\u0002HÖ\u0001J\t\u0010\u000b\u001a\u00020\nHÖ\u0001J\u0013\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0005HÖ\u0003R\u0014\u0010\b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000f¨\u0006\u0012"}, m150671d2 = {"Lcom/ironsource/f3$y;", "Lcom/ironsource/g3;", "", "a", "", "", "bundle", "", "value", "toString", "", "hashCode", "other", "", "equals", "Ljava/lang/String;", "<init>", "(Ljava/lang/String;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    public static final /* data */ class TransId implements InterfaceC13502g3 {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        private final String value;

        public TransId(@NotNull String value) {
            Intrinsics.m151744j(value, "value");
            this.value = value;
        }

        /* JADX INFO: renamed from: a */
        public static /* synthetic */ TransId m94593a(TransId transId, String str, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                str = transId.value;
            }
            return transId.m94595a(str);
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        private final String getValue() {
            return this.value;
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final TransId m94595a(@NotNull String value) {
            Intrinsics.m151744j(value, "value");
            return new TransId(value);
        }

        @Override // com.json.InterfaceC13502g3
        /* JADX INFO: renamed from: a */
        public void mo94529a(@NotNull Map<String, Object> bundle) {
            Intrinsics.m151744j(bundle, "bundle");
            bundle.put(IronSourceConstants.EVENTS_TRANS_ID, this.value);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof TransId) && Intrinsics.m151739e(this.value, ((TransId) other).value);
        }

        public int hashCode() {
            return this.value.hashCode();
        }

        @NotNull
        public String toString() {
            return "TransId(value=" + this.value + ')';
        }
    }

    private C13465f3() {
    }
}
