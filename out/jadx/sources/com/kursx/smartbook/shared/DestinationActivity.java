package com.kursx.smartbook.shared;

import android.os.Bundle;
import com.applovin.sdk.AppLovinEventTypes;
import com.kursx.smartbook.shared.dto.CardCreatorContractDto;
import com.kursx.smartbook.shared.dto.CardEditorContractDto;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.unity3d.ads.metadata.InAppPurchaseMetaData;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0010\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0005\u0010\u0007\u0082\u0001\u0010\u0019\u001a\u001b\u001c\u001d\u001e\u001f !\"#$%&'(¨\u0006)"}, m150671d2 = {"Lcom/kursx/smartbook/shared/DestinationActivity;", "", "<init>", "()V", "Landroid/os/Bundle;", "a", "Landroid/os/Bundle;", "()Landroid/os/Bundle;", "bundle", "NewWordCard", "EditWordCard", "Load", "Translators", "BookSettings", "InterfaceSettings", "Chapters", "ExternalTranslator", "Dictionary", "Statistics", "Reader", "Files", "Main", "Parallator", "Books", "Store", "Lcom/kursx/smartbook/shared/DestinationActivity$BookSettings;", "Lcom/kursx/smartbook/shared/DestinationActivity$Books;", "Lcom/kursx/smartbook/shared/DestinationActivity$Chapters;", "Lcom/kursx/smartbook/shared/DestinationActivity$Dictionary;", "Lcom/kursx/smartbook/shared/DestinationActivity$EditWordCard;", "Lcom/kursx/smartbook/shared/DestinationActivity$ExternalTranslator;", "Lcom/kursx/smartbook/shared/DestinationActivity$Files;", "Lcom/kursx/smartbook/shared/DestinationActivity$InterfaceSettings;", "Lcom/kursx/smartbook/shared/DestinationActivity$Load;", "Lcom/kursx/smartbook/shared/DestinationActivity$Main;", "Lcom/kursx/smartbook/shared/DestinationActivity$NewWordCard;", "Lcom/kursx/smartbook/shared/DestinationActivity$Parallator;", "Lcom/kursx/smartbook/shared/DestinationActivity$Reader;", "Lcom/kursx/smartbook/shared/DestinationActivity$Statistics;", "Lcom/kursx/smartbook/shared/DestinationActivity$Store;", "Lcom/kursx/smartbook/shared/DestinationActivity$Translators;", "shared_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public abstract class DestinationActivity {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Bundle bundle;

    /* JADX INFO: loaded from: classes7.dex */
    @Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m150671d2 = {"Lcom/kursx/smartbook/shared/DestinationActivity$BookSettings;", "Lcom/kursx/smartbook/shared/DestinationActivity;", "<init>", "()V", "shared_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class BookSettings extends DestinationActivity {

        /* JADX INFO: renamed from: b */
        public static final BookSettings f117272b = new BookSettings();

        private BookSettings() {
            super(null);
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m150671d2 = {"Lcom/kursx/smartbook/shared/DestinationActivity$Books;", "Lcom/kursx/smartbook/shared/DestinationActivity;", "<init>", "()V", "shared_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class Books extends DestinationActivity {

        /* JADX INFO: renamed from: b */
        public static final Books f117273b = new Books();

        private Books() {
            super(null);
        }
    }

    @Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m150671d2 = {"Lcom/kursx/smartbook/shared/DestinationActivity$Chapters;", "Lcom/kursx/smartbook/shared/DestinationActivity;", "<init>", "()V", "shared_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class Chapters extends DestinationActivity {

        /* JADX INFO: renamed from: b */
        public static final Chapters f117274b = new Chapters();

        private Chapters() {
            super(null);
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m150671d2 = {"Lcom/kursx/smartbook/shared/DestinationActivity$Dictionary;", "Lcom/kursx/smartbook/shared/DestinationActivity;", "<init>", "()V", "shared_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class Dictionary extends DestinationActivity {

        /* JADX INFO: renamed from: b */
        public static final Dictionary f117275b = new Dictionary();

        private Dictionary() {
            super(null);
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\f\u001a\u0004\b\b\u0010\r¨\u0006\u000e"}, m150671d2 = {"Lcom/kursx/smartbook/shared/DestinationActivity$EditWordCard;", "Lcom/kursx/smartbook/shared/DestinationActivity;", "", "recolor", "Lcom/kursx/smartbook/shared/dto/CardEditorContractDto;", "dto", "<init>", "(ZLcom/kursx/smartbook/shared/dto/CardEditorContractDto;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Z", "c", "()Z", "Lcom/kursx/smartbook/shared/dto/CardEditorContractDto;", "()Lcom/kursx/smartbook/shared/dto/CardEditorContractDto;", "shared_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class EditWordCard extends DestinationActivity {

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final boolean recolor;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final CardEditorContractDto dto;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public EditWordCard(boolean z2, CardEditorContractDto dto) {
            super(null);
            Intrinsics.m151744j(dto, "dto");
            this.recolor = z2;
            this.dto = dto;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final CardEditorContractDto getDto() {
            return this.dto;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final boolean getRecolor() {
            return this.recolor;
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    @Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m150671d2 = {"Lcom/kursx/smartbook/shared/DestinationActivity$ExternalTranslator;", "Lcom/kursx/smartbook/shared/DestinationActivity;", "<init>", "()V", "shared_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class ExternalTranslator extends DestinationActivity {

        /* JADX INFO: renamed from: b */
        public static final ExternalTranslator f117278b = new ExternalTranslator();

        private ExternalTranslator() {
            super(null);
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m150671d2 = {"Lcom/kursx/smartbook/shared/DestinationActivity$Files;", "Lcom/kursx/smartbook/shared/DestinationActivity;", "<init>", "()V", "shared_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class Files extends DestinationActivity {

        /* JADX INFO: renamed from: b */
        public static final Files f117279b = new Files();

        private Files() {
            super(null);
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    @Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m150671d2 = {"Lcom/kursx/smartbook/shared/DestinationActivity$InterfaceSettings;", "Lcom/kursx/smartbook/shared/DestinationActivity;", "<init>", "()V", "shared_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class InterfaceSettings extends DestinationActivity {

        /* JADX INFO: renamed from: b */
        public static final InterfaceSettings f117280b = new InterfaceSettings();

        private InterfaceSettings() {
            super(null);
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    @Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m150671d2 = {"Lcom/kursx/smartbook/shared/DestinationActivity$Load;", "Lcom/kursx/smartbook/shared/DestinationActivity;", "<init>", "()V", "shared_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class Load extends DestinationActivity {

        /* JADX INFO: renamed from: b */
        public static final Load f117281b = new Load();

        private Load() {
            super(null);
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m150671d2 = {"Lcom/kursx/smartbook/shared/DestinationActivity$Main;", "Lcom/kursx/smartbook/shared/DestinationActivity;", "<init>", "()V", "shared_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class Main extends DestinationActivity {

        /* JADX INFO: renamed from: b */
        public static final Main f117282b = new Main();

        private Main() {
            super(null);
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\f\u001a\u0004\b\b\u0010\r¨\u0006\u000e"}, m150671d2 = {"Lcom/kursx/smartbook/shared/DestinationActivity$NewWordCard;", "Lcom/kursx/smartbook/shared/DestinationActivity;", "", "recolor", "Lcom/kursx/smartbook/shared/dto/CardCreatorContractDto;", "dto", "<init>", "(ZLcom/kursx/smartbook/shared/dto/CardCreatorContractDto;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Z", "c", "()Z", "Lcom/kursx/smartbook/shared/dto/CardCreatorContractDto;", "()Lcom/kursx/smartbook/shared/dto/CardCreatorContractDto;", "shared_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class NewWordCard extends DestinationActivity {

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final boolean recolor;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final CardCreatorContractDto dto;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NewWordCard(boolean z2, CardCreatorContractDto dto) {
            super(null);
            Intrinsics.m151744j(dto, "dto");
            this.recolor = z2;
            this.dto = dto;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final CardCreatorContractDto getDto() {
            return this.dto;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final boolean getRecolor() {
            return this.recolor;
        }
    }

    @Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m150671d2 = {"Lcom/kursx/smartbook/shared/DestinationActivity$Parallator;", "Lcom/kursx/smartbook/shared/DestinationActivity;", "<init>", "()V", "shared_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class Parallator extends DestinationActivity {

        /* JADX INFO: renamed from: b */
        public static final Parallator f117285b = new Parallator();

        private Parallator() {
            super(null);
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    @Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m150671d2 = {"Lcom/kursx/smartbook/shared/DestinationActivity$Reader;", "Lcom/kursx/smartbook/shared/DestinationActivity;", "<init>", "()V", "shared_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class Reader extends DestinationActivity {

        /* JADX INFO: renamed from: b */
        public static final Reader f117286b = new Reader();

        private Reader() {
            super(null);
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m150671d2 = {"Lcom/kursx/smartbook/shared/DestinationActivity$Statistics;", "Lcom/kursx/smartbook/shared/DestinationActivity;", "<init>", "()V", "shared_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class Statistics extends DestinationActivity {

        /* JADX INFO: renamed from: b */
        public static final Statistics f117287b = new Statistics();

        private Statistics() {
            super(null);
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(m150670d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u0011\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\u0004\u0010\b¨\u0006\t"}, m150671d2 = {"Lcom/kursx/smartbook/shared/DestinationActivity$Store;", "Lcom/kursx/smartbook/shared/DestinationActivity;", InAppPurchaseMetaData.KEY_PRODUCT_ID, "", "<init>", "(Ljava/lang/String;)V", AppLovinEventTypes.USER_VIEWED_PRODUCT, "Lcom/kursx/smartbook/shared/Product;", "(Lcom/kursx/smartbook/shared/Product;)V", "shared_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class Store extends DestinationActivity {
        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public Store(Product product) {
            this(product.mo108386d());
            Intrinsics.m151744j(product, "product");
        }

        public Store(String str) {
            super(null);
            getBundle().putString("PRODUCT", str);
        }

        public /* synthetic */ Store(String str, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this((i3 & 1) != 0 ? null : str);
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m150671d2 = {"Lcom/kursx/smartbook/shared/DestinationActivity$Translators;", "Lcom/kursx/smartbook/shared/DestinationActivity;", "", "forAutoTranslators", "<init>", "(Z)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Z", "()Z", "shared_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class Translators extends DestinationActivity {

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final boolean forAutoTranslators;

        public Translators(boolean z2) {
            super(null);
            this.forAutoTranslators = z2;
        }

        public /* synthetic */ Translators(boolean z2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this((i3 & 1) != 0 ? false : z2);
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final boolean getForAutoTranslators() {
            return this.forAutoTranslators;
        }
    }

    private DestinationActivity() {
        this.bundle = new Bundle();
    }

    public /* synthetic */ DestinationActivity(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Bundle getBundle() {
        return this.bundle;
    }
}
