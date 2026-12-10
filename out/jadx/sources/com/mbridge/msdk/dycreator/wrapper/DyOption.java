package com.mbridge.msdk.dycreator.wrapper;

import com.mbridge.msdk.dycreator.listener.DyCountDownListenerWrapper;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.io.File;
import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
public class DyOption {

    /* JADX INFO: renamed from: a */
    private List<String> f122609a;

    /* JADX INFO: renamed from: b */
    private File f122610b;

    /* JADX INFO: renamed from: c */
    private CampaignEx f122611c;

    /* JADX INFO: renamed from: d */
    private DyAdType f122612d;

    /* JADX INFO: renamed from: e */
    private String f122613e;

    /* JADX INFO: renamed from: f */
    private boolean f122614f;

    /* JADX INFO: renamed from: g */
    private boolean f122615g;

    /* JADX INFO: renamed from: h */
    private boolean f122616h;

    /* JADX INFO: renamed from: i */
    private boolean f122617i;

    /* JADX INFO: renamed from: j */
    private boolean f122618j;

    /* JADX INFO: renamed from: k */
    private boolean f122619k;

    /* JADX INFO: renamed from: l */
    private int f122620l;

    /* JADX INFO: renamed from: m */
    private int f122621m;

    /* JADX INFO: renamed from: n */
    private int f122622n;

    /* JADX INFO: renamed from: o */
    private int f122623o;

    /* JADX INFO: renamed from: p */
    private int f122624p;

    /* JADX INFO: renamed from: q */
    private int f122625q;

    /* JADX INFO: renamed from: r */
    private DyCountDownListenerWrapper f122626r;

    /* JADX INFO: loaded from: classes5.dex */
    public static class Builder implements IViewOptionBuilder {

        /* JADX INFO: renamed from: a */
        private List<String> f122627a;

        /* JADX INFO: renamed from: b */
        private File f122628b;

        /* JADX INFO: renamed from: c */
        private CampaignEx f122629c;

        /* JADX INFO: renamed from: d */
        private DyAdType f122630d;

        /* JADX INFO: renamed from: e */
        private boolean f122631e;

        /* JADX INFO: renamed from: f */
        private String f122632f;

        /* JADX INFO: renamed from: g */
        private boolean f122633g;

        /* JADX INFO: renamed from: h */
        private boolean f122634h;

        /* JADX INFO: renamed from: i */
        private boolean f122635i;

        /* JADX INFO: renamed from: j */
        private boolean f122636j;

        /* JADX INFO: renamed from: k */
        private boolean f122637k;

        /* JADX INFO: renamed from: l */
        private int f122638l;

        /* JADX INFO: renamed from: m */
        private int f122639m;

        /* JADX INFO: renamed from: n */
        private int f122640n;

        /* JADX INFO: renamed from: o */
        private int f122641o;

        /* JADX INFO: renamed from: p */
        private int f122642p;

        @Override // com.mbridge.msdk.dycreator.wrapper.DyOption.IViewOptionBuilder
        public IViewOptionBuilder adChoiceLink(String str) {
            this.f122632f = str;
            return this;
        }

        @Override // com.mbridge.msdk.dycreator.wrapper.DyOption.IViewOptionBuilder
        public DyOption build() {
            return new DyOption(this);
        }

        @Override // com.mbridge.msdk.dycreator.wrapper.DyOption.IViewOptionBuilder
        public IViewOptionBuilder campaignEx(CampaignEx campaignEx) {
            this.f122629c = campaignEx;
            return this;
        }

        @Override // com.mbridge.msdk.dycreator.wrapper.DyOption.IViewOptionBuilder
        public IViewOptionBuilder canSkip(boolean z2) {
            this.f122631e = z2;
            return this;
        }

        @Override // com.mbridge.msdk.dycreator.wrapper.DyOption.IViewOptionBuilder
        public IViewOptionBuilder countDownTime(int i3) {
            this.f122641o = i3;
            return this;
        }

        @Override // com.mbridge.msdk.dycreator.wrapper.DyOption.IViewOptionBuilder
        public IViewOptionBuilder dyAdType(DyAdType dyAdType) {
            this.f122630d = dyAdType;
            return this;
        }

        @Override // com.mbridge.msdk.dycreator.wrapper.DyOption.IViewOptionBuilder
        public IViewOptionBuilder file(File file) {
            this.f122628b = file;
            return this;
        }

        @Override // com.mbridge.msdk.dycreator.wrapper.DyOption.IViewOptionBuilder
        public IViewOptionBuilder fileDirs(List<String> list) {
            this.f122627a = list;
            return this;
        }

        @Override // com.mbridge.msdk.dycreator.wrapper.DyOption.IViewOptionBuilder
        public IViewOptionBuilder isApkInfoVisible(boolean z2) {
            this.f122636j = z2;
            return this;
        }

        @Override // com.mbridge.msdk.dycreator.wrapper.DyOption.IViewOptionBuilder
        public IViewOptionBuilder isClickButtonVisible(boolean z2) {
            this.f122634h = z2;
            return this;
        }

        @Override // com.mbridge.msdk.dycreator.wrapper.DyOption.IViewOptionBuilder
        public IViewOptionBuilder isLogoVisible(boolean z2) {
            this.f122637k = z2;
            return this;
        }

        @Override // com.mbridge.msdk.dycreator.wrapper.DyOption.IViewOptionBuilder
        public IViewOptionBuilder isScreenClick(boolean z2) {
            this.f122633g = z2;
            return this;
        }

        @Override // com.mbridge.msdk.dycreator.wrapper.DyOption.IViewOptionBuilder
        public IViewOptionBuilder isShakeVisible(boolean z2) {
            this.f122635i = z2;
            return this;
        }

        @Override // com.mbridge.msdk.dycreator.wrapper.DyOption.IViewOptionBuilder
        public IViewOptionBuilder orientation(int i3) {
            this.f122640n = i3;
            return this;
        }

        @Override // com.mbridge.msdk.dycreator.wrapper.DyOption.IViewOptionBuilder
        public IViewOptionBuilder shakeStrenght(int i3) {
            this.f122638l = i3;
            return this;
        }

        @Override // com.mbridge.msdk.dycreator.wrapper.DyOption.IViewOptionBuilder
        public IViewOptionBuilder shakeTime(int i3) {
            this.f122639m = i3;
            return this;
        }

        @Override // com.mbridge.msdk.dycreator.wrapper.DyOption.IViewOptionBuilder
        public IViewOptionBuilder templateType(int i3) {
            this.f122642p = i3;
            return this;
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    public interface IViewOptionBuilder {
        IViewOptionBuilder adChoiceLink(String str);

        DyOption build();

        IViewOptionBuilder campaignEx(CampaignEx campaignEx);

        IViewOptionBuilder canSkip(boolean z2);

        IViewOptionBuilder countDownTime(int i3);

        IViewOptionBuilder dyAdType(DyAdType dyAdType);

        IViewOptionBuilder file(File file);

        IViewOptionBuilder fileDirs(List<String> list);

        IViewOptionBuilder isApkInfoVisible(boolean z2);

        IViewOptionBuilder isClickButtonVisible(boolean z2);

        IViewOptionBuilder isLogoVisible(boolean z2);

        IViewOptionBuilder isScreenClick(boolean z2);

        IViewOptionBuilder isShakeVisible(boolean z2);

        IViewOptionBuilder orientation(int i3);

        IViewOptionBuilder shakeStrenght(int i3);

        IViewOptionBuilder shakeTime(int i3);

        IViewOptionBuilder templateType(int i3);
    }

    public DyOption(Builder builder) {
        this.f122609a = builder.f122627a;
        this.f122610b = builder.f122628b;
        this.f122611c = builder.f122629c;
        this.f122612d = builder.f122630d;
        this.f122615g = builder.f122631e;
        this.f122613e = builder.f122632f;
        this.f122614f = builder.f122633g;
        this.f122616h = builder.f122634h;
        this.f122618j = builder.f122636j;
        this.f122617i = builder.f122635i;
        this.f122619k = builder.f122637k;
        this.f122620l = builder.f122638l;
        this.f122621m = builder.f122639m;
        this.f122622n = builder.f122640n;
        this.f122623o = builder.f122641o;
        this.f122625q = builder.f122642p;
    }

    public String getAdChoiceLink() {
        return this.f122613e;
    }

    public CampaignEx getCampaignEx() {
        return this.f122611c;
    }

    public int getCountDownTime() {
        return this.f122623o;
    }

    public int getCurrentCountDown() {
        return this.f122624p;
    }

    public DyAdType getDyAdType() {
        return this.f122612d;
    }

    public File getFile() {
        return this.f122610b;
    }

    public List<String> getFileDirs() {
        return this.f122609a;
    }

    public int getOrientation() {
        return this.f122622n;
    }

    public int getShakeStrenght() {
        return this.f122620l;
    }

    public int getShakeTime() {
        return this.f122621m;
    }

    public int getTemplateType() {
        return this.f122625q;
    }

    public boolean isApkInfoVisible() {
        return this.f122618j;
    }

    public boolean isCanSkip() {
        return this.f122615g;
    }

    public boolean isClickButtonVisible() {
        return this.f122616h;
    }

    public boolean isClickScreen() {
        return this.f122614f;
    }

    public boolean isLogoVisible() {
        return this.f122619k;
    }

    public boolean isShakeVisible() {
        return this.f122617i;
    }

    public void setDyCountDownListener(int i3) {
        DyCountDownListenerWrapper dyCountDownListenerWrapper = this.f122626r;
        if (dyCountDownListenerWrapper != null) {
            dyCountDownListenerWrapper.getCountDownValue(i3);
        }
        this.f122624p = i3;
    }

    public void setDyCountDownListenerWrapper(DyCountDownListenerWrapper dyCountDownListenerWrapper) {
        this.f122626r = dyCountDownListenerWrapper;
    }
}
