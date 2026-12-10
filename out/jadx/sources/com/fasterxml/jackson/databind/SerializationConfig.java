package com.fasterxml.jackson.databind;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.PrettyPrinter;
import com.fasterxml.jackson.core.util.DefaultPrettyPrinter;
import com.fasterxml.jackson.core.util.Instantiatable;
import com.fasterxml.jackson.databind.cfg.BaseSettings;
import com.fasterxml.jackson.databind.cfg.ConfigOverrides;
import com.fasterxml.jackson.databind.cfg.MapperConfig;
import com.fasterxml.jackson.databind.cfg.MapperConfigBase;
import com.fasterxml.jackson.databind.introspect.SimpleMixInResolver;
import com.fasterxml.jackson.databind.jsontype.SubtypeResolver;
import com.fasterxml.jackson.databind.ser.FilterProvider;
import com.fasterxml.jackson.databind.util.RootNameLookup;
import java.io.Serializable;

/* JADX INFO: loaded from: classes7.dex */
public final class SerializationConfig extends MapperConfigBase<SerializationFeature, SerializationConfig> implements Serializable {

    /* JADX INFO: renamed from: x */
    protected static final PrettyPrinter f70195x = new DefaultPrettyPrinter();

    /* JADX INFO: renamed from: y */
    private static final int f70196y = MapperConfig.m63494c(SerializationFeature.class);

    /* JADX INFO: renamed from: q */
    protected final FilterProvider f70197q;

    /* JADX INFO: renamed from: r */
    protected final PrettyPrinter f70198r;

    /* JADX INFO: renamed from: s */
    protected final int f70199s;

    /* JADX INFO: renamed from: t */
    protected final int f70200t;

    /* JADX INFO: renamed from: u */
    protected final int f70201u;

    /* JADX INFO: renamed from: v */
    protected final int f70202v;

    /* JADX INFO: renamed from: w */
    protected final int f70203w;

    private SerializationConfig(SerializationConfig serializationConfig, long j3, int i3, int i4, int i5, int i6, int i7) {
        super(serializationConfig, j3);
        this.f70199s = i3;
        this.f70197q = serializationConfig.f70197q;
        this.f70198r = serializationConfig.f70198r;
        this.f70200t = i4;
        this.f70201u = i5;
        this.f70202v = i6;
        this.f70203w = i7;
    }

    private SerializationConfig(SerializationConfig serializationConfig, BaseSettings baseSettings) {
        super(serializationConfig, baseSettings);
        this.f70199s = serializationConfig.f70199s;
        this.f70197q = serializationConfig.f70197q;
        this.f70198r = serializationConfig.f70198r;
        this.f70200t = serializationConfig.f70200t;
        this.f70201u = serializationConfig.f70201u;
        this.f70202v = serializationConfig.f70202v;
        this.f70203w = serializationConfig.f70203w;
    }

    public SerializationConfig(BaseSettings baseSettings, SubtypeResolver subtypeResolver, SimpleMixInResolver simpleMixInResolver, RootNameLookup rootNameLookup, ConfigOverrides configOverrides) {
        super(baseSettings, subtypeResolver, simpleMixInResolver, rootNameLookup, configOverrides);
        this.f70199s = f70196y;
        this.f70197q = null;
        this.f70198r = f70195x;
        this.f70200t = 0;
        this.f70201u = 0;
        this.f70202v = 0;
        this.f70203w = 0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.fasterxml.jackson.databind.cfg.MapperConfigBase
    /* JADX INFO: renamed from: d0, reason: merged with bridge method [inline-methods] */
    public final SerializationConfig mo62991J(BaseSettings baseSettings) {
        return this.f70344c == baseSettings ? this : new SerializationConfig(this, baseSettings);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.fasterxml.jackson.databind.cfg.MapperConfigBase
    /* JADX INFO: renamed from: e0, reason: merged with bridge method [inline-methods] */
    public final SerializationConfig mo62992K(long j3) {
        return new SerializationConfig(this, j3, this.f70199s, this.f70200t, this.f70201u, this.f70202v, this.f70203w);
    }

    /* JADX INFO: renamed from: f0 */
    public PrettyPrinter m63349f0() {
        PrettyPrinter prettyPrinter = this.f70198r;
        return prettyPrinter instanceof Instantiatable ? (PrettyPrinter) ((Instantiatable) prettyPrinter).mo62802k() : prettyPrinter;
    }

    /* JADX INFO: renamed from: g0 */
    public PrettyPrinter m63350g0() {
        return this.f70198r;
    }

    /* JADX INFO: renamed from: i0 */
    public FilterProvider m63351i0() {
        return this.f70197q;
    }

    /* JADX INFO: renamed from: j0 */
    public void m63352j0(JsonGenerator jsonGenerator) {
        PrettyPrinter prettyPrinterM63349f0;
        if (SerializationFeature.INDENT_OUTPUT.m63357c(this.f70199s) && jsonGenerator.mo61957q() == null && (prettyPrinterM63349f0 = m63349f0()) != null) {
            jsonGenerator.mo61911J(prettyPrinterM63349f0);
        }
        boolean zM63357c = SerializationFeature.WRITE_BIGDECIMAL_AS_PLAIN.m63357c(this.f70199s);
        int i3 = this.f70201u;
        if (i3 != 0 || zM63357c) {
            int i4 = this.f70200t;
            if (zM63357c) {
                int iM61978d = JsonGenerator.Feature.WRITE_BIGDECIMAL_AS_PLAIN.m61978d();
                i4 |= iM61978d;
                i3 |= iM61978d;
            }
            jsonGenerator.mo61964t(i4, i3);
        }
        int i5 = this.f70203w;
        if (i5 != 0) {
            jsonGenerator.mo61961s(this.f70202v, i5);
        }
    }

    /* JADX INFO: renamed from: k0 */
    public BeanDescription m63353k0(JavaType javaType) {
        return m63510j().mo64536e(this, javaType, this);
    }

    /* JADX INFO: renamed from: l0 */
    public final boolean m63354l0(SerializationFeature serializationFeature) {
        return (serializationFeature.mo63092a() & this.f70199s) != 0;
    }

    /* JADX INFO: renamed from: m0 */
    public SerializationConfig m63355m0(SerializationFeature serializationFeature) {
        int iMo63092a = this.f70199s | serializationFeature.mo63092a();
        return iMo63092a == this.f70199s ? this : new SerializationConfig(this, this.f70343b, iMo63092a, this.f70200t, this.f70201u, this.f70202v, this.f70203w);
    }

    /* JADX INFO: renamed from: n0 */
    public SerializationConfig m63356n0(SerializationFeature serializationFeature) {
        int i3 = this.f70199s & (~serializationFeature.mo63092a());
        return i3 == this.f70199s ? this : new SerializationConfig(this, this.f70343b, i3, this.f70200t, this.f70201u, this.f70202v, this.f70203w);
    }
}
