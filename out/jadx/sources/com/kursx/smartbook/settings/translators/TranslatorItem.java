package com.kursx.smartbook.settings.translators;

import androidx.compose.runtime.internal.StabilityInferred;
import com.kursx.smartbook.entities.Translator;
import com.kursx.smartbook.prefs.SBKey;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0007\b¨\u0006\t"}, m150671d2 = {"Lcom/kursx/smartbook/settings/translators/TranslatorItem;", "", "<init>", "()V", "Child", "Parent", "Common", "Lcom/kursx/smartbook/settings/translators/TranslatorItem$Common;", "Lcom/kursx/smartbook/settings/translators/TranslatorItem$Parent;", "settings_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public abstract class TranslatorItem {

    /* JADX INFO: loaded from: classes13.dex */
    @Metadata(m150670d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001R\u0014\u0010\u0005\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00068&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u001c\u0010\u000f\u001a\u00020\n8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR \u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00120\u00108&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, m150671d2 = {"Lcom/kursx/smartbook/settings/translators/TranslatorItem$Child;", "", "Lcom/kursx/smartbook/entities/Translator;", "c", "()Lcom/kursx/smartbook/entities/Translator;", "translator", "Lcom/kursx/smartbook/prefs/SBKey;", "a", "()Lcom/kursx/smartbook/prefs/SBKey;", "sbKey", "", "getChecked", "()Z", "setChecked", "(Z)V", "checked", "Lkotlin/Function1;", "Lcom/kursx/smartbook/settings/translators/vm/TranslatorsViewModelEvent;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Lkotlin/jvm/functions/Function1;", "onEvent", "settings_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public interface Child {
        /* JADX INFO: renamed from: a */
        SBKey getSbKey();

        /* JADX INFO: renamed from: b */
        Function1 getOnEvent();

        /* JADX INFO: renamed from: c */
        Translator getTranslator();

        void setChecked(boolean z2);
    }

    /* JADX INFO: loaded from: classes8.dex */
    @StabilityInferred
    @Metadata(m150670d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0017\b\u0007\u0018\u0000 \"2\u00020\u00012\u00020\u0002:\u0001#B?\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0006\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0011\u0010\u0017R\"\u0010\b\u001a\u00020\u00078\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR&\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001d\u001a\u0004\b\u0015\u0010\u001eR\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001f\u0010!¨\u0006$"}, m150671d2 = {"Lcom/kursx/smartbook/settings/translators/TranslatorItem$Common;", "Lcom/kursx/smartbook/settings/translators/TranslatorItem;", "Lcom/kursx/smartbook/settings/translators/TranslatorItem$Child;", "Lcom/kursx/smartbook/entities/Translator;", "translator", "Lcom/kursx/smartbook/prefs/SBKey;", "sbKey", "", "checked", "Lkotlin/Function1;", "Lcom/kursx/smartbook/settings/translators/vm/TranslatorsViewModelEvent;", "", "onEvent", "", "questionLink", "<init>", "(Lcom/kursx/smartbook/entities/Translator;Lcom/kursx/smartbook/prefs/SBKey;ZLkotlin/jvm/functions/Function1;Ljava/lang/String;)V", "a", "Lcom/kursx/smartbook/entities/Translator;", "c", "()Lcom/kursx/smartbook/entities/Translator;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/kursx/smartbook/prefs/SBKey;", "()Lcom/kursx/smartbook/prefs/SBKey;", "Z", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Z", "setChecked", "(Z)V", "Lkotlin/jvm/functions/Function1;", "()Lkotlin/jvm/functions/Function1;", "e", "Ljava/lang/String;", "()Ljava/lang/String;", "f", "Companion", "settings_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class Common extends TranslatorItem implements Child {

        /* JADX INFO: renamed from: g */
        public static final int f116638g = 8;

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final Translator translator;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final SBKey sbKey;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private boolean checked;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private final Function1 onEvent;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        private final String questionLink;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Common(Translator translator, SBKey sbKey, boolean z2, Function1 onEvent, String str) {
            super(null);
            Intrinsics.m151744j(translator, "translator");
            Intrinsics.m151744j(sbKey, "sbKey");
            Intrinsics.m151744j(onEvent, "onEvent");
            this.translator = translator;
            this.sbKey = sbKey;
            this.checked = z2;
            this.onEvent = onEvent;
            this.questionLink = str;
        }

        public /* synthetic */ Common(Translator translator, SBKey sBKey, boolean z2, Function1 function1, String str, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this(translator, sBKey, z2, function1, (i3 & 16) != 0 ? null : str);
        }

        @Override // com.kursx.smartbook.settings.translators.TranslatorItem.Child
        /* JADX INFO: renamed from: a, reason: from getter */
        public SBKey getSbKey() {
            return this.sbKey;
        }

        @Override // com.kursx.smartbook.settings.translators.TranslatorItem.Child
        /* JADX INFO: renamed from: b, reason: from getter */
        public Function1 getOnEvent() {
            return this.onEvent;
        }

        @Override // com.kursx.smartbook.settings.translators.TranslatorItem.Child
        /* JADX INFO: renamed from: c, reason: from getter */
        public Translator getTranslator() {
            return this.translator;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public boolean getChecked() {
            return this.checked;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final String getQuestionLink() {
            return this.questionLink;
        }

        @Override // com.kursx.smartbook.settings.translators.TranslatorItem.Child
        public void setChecked(boolean z2) {
            this.checked = z2;
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    @StabilityInferred
    @Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0007\u0018\u0000 \u00102\u00020\u0001:\u0001\u0011B\u001d\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0012"}, m150671d2 = {"Lcom/kursx/smartbook/settings/translators/TranslatorItem$Parent;", "Lcom/kursx/smartbook/settings/translators/TranslatorItem;", "", "titleRes", "", "title", "<init>", "(ILjava/lang/String;)V", "a", "I", "e", "()I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Ljava/lang/String;", "c", "Companion", "settings_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class Parent extends TranslatorItem {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final int titleRes;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final String title;

        public Parent(int i3, String str) {
            super(null);
            this.titleRes = i3;
            this.title = str;
        }

        public /* synthetic */ Parent(int i3, String str, int i4, DefaultConstructorMarker defaultConstructorMarker) {
            this(i3, (i4 & 2) != 0 ? null : str);
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final int getTitleRes() {
            return this.titleRes;
        }
    }

    private TranslatorItem() {
    }

    public /* synthetic */ TranslatorItem(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
