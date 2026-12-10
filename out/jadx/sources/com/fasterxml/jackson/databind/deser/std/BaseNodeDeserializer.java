package com.fasterxml.jackson.databind.deser.std;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.core.StreamReadCapability;
import com.fasterxml.jackson.databind.DeserializationConfig;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.exc.MismatchedInputException;
import com.fasterxml.jackson.databind.jsontype.TypeDeserializer;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ContainerNode;
import com.fasterxml.jackson.databind.node.JsonNodeFactory;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.fasterxml.jackson.databind.type.LogicalType;
import com.fasterxml.jackson.databind.util.RawValue;
import java.util.Arrays;

/* JADX INFO: loaded from: classes9.dex */
abstract class BaseNodeDeserializer<T extends JsonNode> extends StdDeserializer<T> {

    /* JADX INFO: renamed from: g */
    protected final Boolean f70596g;

    /* JADX INFO: loaded from: classes.dex */
    static final class ContainerStack {

        /* JADX INFO: renamed from: a */
        private ContainerNode[] f70597a;

        /* JADX INFO: renamed from: b */
        private int f70598b;

        /* JADX INFO: renamed from: c */
        private int f70599c;

        /* JADX INFO: renamed from: a */
        public ContainerNode m64062a() {
            int i3 = this.f70598b;
            if (i3 == 0) {
                return null;
            }
            ContainerNode[] containerNodeArr = this.f70597a;
            int i4 = i3 - 1;
            this.f70598b = i4;
            return containerNodeArr[i4];
        }

        /* JADX INFO: renamed from: b */
        public void m64063b(ContainerNode containerNode) {
            int i3 = this.f70598b;
            int i4 = this.f70599c;
            if (i3 < i4) {
                ContainerNode[] containerNodeArr = this.f70597a;
                this.f70598b = i3 + 1;
                containerNodeArr[i3] = containerNode;
                return;
            }
            if (this.f70597a == null) {
                this.f70599c = 10;
                this.f70597a = new ContainerNode[10];
            } else {
                int iMin = i4 + Math.min(4000, Math.max(20, i4 >> 1));
                this.f70599c = iMin;
                this.f70597a = (ContainerNode[]) Arrays.copyOf(this.f70597a, iMin);
            }
            ContainerNode[] containerNodeArr2 = this.f70597a;
            int i5 = this.f70598b;
            this.f70598b = i5 + 1;
            containerNodeArr2[i5] = containerNode;
        }
    }

    public BaseNodeDeserializer(Class cls, Boolean bool) {
        super(cls);
        this.f70596g = bool;
    }

    /* JADX INFO: renamed from: A0 */
    protected final ObjectNode m64052A0(JsonParser jsonParser, DeserializationContext deserializationContext, JsonNodeFactory jsonNodeFactory, ContainerStack containerStack) throws MismatchedInputException {
        JsonNode jsonNodeM64061z0;
        ObjectNode objectNodeM64898n = jsonNodeFactory.m64898n();
        String strMo62011h = jsonParser.mo62011h();
        while (strMo62011h != null) {
            JsonToken jsonTokenMo62019j1 = jsonParser.mo62019j1();
            if (jsonTokenMo62019j1 == null) {
                jsonTokenMo62019j1 = JsonToken.NOT_AVAILABLE;
            }
            int iM62068c = jsonTokenMo62019j1.m62068c();
            if (iM62068c != 1) {
                jsonNodeM64061z0 = iM62068c != 3 ? m64060y0(jsonParser, deserializationContext) : m64061z0(jsonParser, deserializationContext, jsonNodeFactory, containerStack, jsonNodeFactory.m64887a());
            } else {
                jsonNodeM64061z0 = m64061z0(jsonParser, deserializationContext, jsonNodeFactory, containerStack, jsonNodeFactory.m64898n());
            }
            JsonNode jsonNode = jsonNodeM64061z0;
            JsonNode jsonNodeM64913G = objectNodeM64898n.m64913G(strMo62011h, jsonNode);
            if (jsonNodeM64913G != null) {
                m64058G0(jsonParser, deserializationContext, jsonNodeFactory, strMo62011h, objectNodeM64898n, jsonNodeM64913G, jsonNode);
            }
            strMo62011h = jsonParser.mo62013h1();
        }
        return objectNodeM64898n;
    }

    /* JADX INFO: renamed from: B0 */
    protected final JsonNode m64053B0(JsonParser jsonParser, DeserializationContext deserializationContext) {
        int iMo62017j = jsonParser.mo62017j();
        if (iMo62017j == 2) {
            return deserializationContext.m63057X().m64898n();
        }
        if (iMo62017j != 8) {
            return iMo62017j != 12 ? (JsonNode) deserializationContext.m63069j0(handledType(), jsonParser) : m64054C0(jsonParser, deserializationContext);
        }
        return m64055D0(jsonParser, deserializationContext, deserializationContext.m63057X());
    }

    /* JADX INFO: renamed from: C0 */
    protected final JsonNode m64054C0(JsonParser jsonParser, DeserializationContext deserializationContext) {
        JsonNodeFactory jsonNodeFactoryM63057X = deserializationContext.m63057X();
        Object objMo62040w = jsonParser.mo62040w();
        if (objMo62040w == null) {
            return jsonNodeFactoryM63057X.m64891e();
        }
        if (objMo62040w.getClass() == byte[].class) {
            return jsonNodeFactoryM63057X.m64888b((byte[]) objMo62040w);
        }
        if (objMo62040w instanceof RawValue) {
            return jsonNodeFactoryM63057X.m64900p((RawValue) objMo62040w);
        }
        return objMo62040w instanceof JsonNode ? (JsonNode) objMo62040w : jsonNodeFactoryM63057X.m64899o(objMo62040w);
    }

    /* JADX INFO: renamed from: D0 */
    protected final JsonNode m64055D0(JsonParser jsonParser, DeserializationContext deserializationContext, JsonNodeFactory jsonNodeFactory) {
        JsonParser.NumberType numberTypeMo61995Q = jsonParser.mo61995Q();
        if (numberTypeMo61995Q == JsonParser.NumberType.BIG_DECIMAL) {
            return jsonNodeFactory.m64896k(jsonParser.mo62038u());
        }
        if (deserializationContext.m63081u0(DeserializationFeature.USE_BIG_DECIMAL_FOR_FLOATS)) {
            return jsonParser.mo62003Z0() ? jsonNodeFactory.m64892f(jsonParser.mo62039v()) : jsonNodeFactory.m64896k(jsonParser.mo62038u());
        }
        return numberTypeMo61995Q == JsonParser.NumberType.FLOAT ? jsonNodeFactory.m64893g(jsonParser.mo62043x()) : jsonNodeFactory.m64892f(jsonParser.mo62039v());
    }

    /* JADX INFO: renamed from: E0 */
    protected final JsonNode m64056E0(JsonParser jsonParser, int i3, JsonNodeFactory jsonNodeFactory) {
        if (i3 != 0) {
            return DeserializationFeature.USE_BIG_INTEGER_FOR_INTS.m63094c(i3) ? jsonNodeFactory.m64897m(jsonParser.mo62020k()) : jsonNodeFactory.m64895j(jsonParser.mo61991K());
        }
        JsonParser.NumberType numberTypeMo61995Q = jsonParser.mo61995Q();
        if (numberTypeMo61995Q == JsonParser.NumberType.INT) {
            return jsonNodeFactory.m64894i(jsonParser.mo61990J());
        }
        return numberTypeMo61995Q == JsonParser.NumberType.LONG ? jsonNodeFactory.m64895j(jsonParser.mo61991K()) : jsonNodeFactory.m64897m(jsonParser.mo62020k());
    }

    /* JADX INFO: renamed from: F0 */
    protected final JsonNode m64057F0(JsonParser jsonParser, DeserializationContext deserializationContext, JsonNodeFactory jsonNodeFactory) {
        JsonParser.NumberType numberTypeMo61995Q;
        int iM63053V = deserializationContext.m63053V();
        if ((StdDeserializer.f70714d & iM63053V) == 0) {
            numberTypeMo61995Q = jsonParser.mo61995Q();
        } else if (DeserializationFeature.USE_BIG_INTEGER_FOR_INTS.m63094c(iM63053V)) {
            numberTypeMo61995Q = JsonParser.NumberType.BIG_INTEGER;
        } else {
            numberTypeMo61995Q = DeserializationFeature.USE_LONG_FOR_INTS.m63094c(iM63053V) ? JsonParser.NumberType.LONG : jsonParser.mo61995Q();
        }
        if (numberTypeMo61995Q == JsonParser.NumberType.INT) {
            return jsonNodeFactory.m64894i(jsonParser.mo61990J());
        }
        return numberTypeMo61995Q == JsonParser.NumberType.LONG ? jsonNodeFactory.m64895j(jsonParser.mo61991K()) : jsonNodeFactory.m64897m(jsonParser.mo62020k());
    }

    /* JADX INFO: renamed from: G0 */
    protected void m64058G0(JsonParser jsonParser, DeserializationContext deserializationContext, JsonNodeFactory jsonNodeFactory, String str, ObjectNode objectNode, JsonNode jsonNode, JsonNode jsonNode2) throws MismatchedInputException {
        if (deserializationContext.m63081u0(DeserializationFeature.FAIL_ON_READING_DUP_TREE_KEY)) {
            deserializationContext.m63030J0(JsonNode.class, "Duplicate field '%s' for `ObjectNode`: not allowed when `DeserializationFeature.FAIL_ON_READING_DUP_TREE_KEY` enabled", str);
        }
        if (deserializationContext.m63079t0(StreamReadCapability.DUPLICATE_PROPERTIES)) {
            if (jsonNode.mo63168v()) {
                ((ArrayNode) jsonNode).m64871F(jsonNode2);
                objectNode.m64913G(str, jsonNode);
            } else {
                ArrayNode arrayNodeM64887a = jsonNodeFactory.m64887a();
                arrayNodeM64887a.m64871F(jsonNode);
                arrayNodeM64887a.m64871F(jsonNode2);
                objectNode.m64913G(str, arrayNodeM64887a);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0059 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:27:0x005b  */
    /* JADX WARN: Code duplicated, block: B:30:0x0064  */
    /* JADX WARN: Code duplicated, block: B:32:0x0067  */
    /* JADX WARN: Code duplicated, block: B:34:0x006a  */
    /* JADX WARN: Code duplicated, block: B:36:0x006d  */
    /* JADX WARN: Code duplicated, block: B:37:0x0070  */
    /* JADX WARN: Code duplicated, block: B:38:0x0075  */
    /* JADX WARN: Code duplicated, block: B:39:0x007a  */
    /* JADX WARN: Code duplicated, block: B:40:0x0080  */
    /* JADX WARN: Code duplicated, block: B:41:0x0085  */
    /* JADX WARN: Code duplicated, block: B:42:0x008a  */
    /* JADX WARN: Code duplicated, block: B:43:0x0093  */
    /* JADX WARN: Code duplicated, block: B:44:0x00a1  */
    /* JADX INFO: renamed from: H0 */
    protected final JsonNode m64059H0(JsonParser jsonParser, DeserializationContext deserializationContext, ObjectNode objectNode, ContainerStack containerStack) throws MismatchedInputException {
        String strMo62011h;
        int iM62068c;
        JsonNode jsonNodeM64061z0;
        if (jsonParser.mo62000X0()) {
            strMo62011h = jsonParser.mo62013h1();
        } else {
            if (!jsonParser.mo61993L0(JsonToken.FIELD_NAME)) {
                return (JsonNode) deserialize(jsonParser, deserializationContext);
            }
            strMo62011h = jsonParser.mo62011h();
        }
        JsonNodeFactory jsonNodeFactoryM63057X = deserializationContext.m63057X();
        while (strMo62011h != null) {
            JsonToken jsonTokenMo62019j1 = jsonParser.mo62019j1();
            JsonNode jsonNodeMo63165p = objectNode.mo63165p(strMo62011h);
            if (jsonNodeMo63165p == null) {
                if (jsonTokenMo62019j1 == null) {
                    jsonTokenMo62019j1 = JsonToken.NOT_AVAILABLE;
                }
                iM62068c = jsonTokenMo62019j1.m62068c();
                if (iM62068c == 1) {
                    jsonNodeM64061z0 = m64061z0(jsonParser, deserializationContext, jsonNodeFactoryM63057X, containerStack, jsonNodeFactoryM63057X.m64898n());
                } else if (iM62068c == 3) {
                    jsonNodeM64061z0 = m64061z0(jsonParser, deserializationContext, jsonNodeFactoryM63057X, containerStack, jsonNodeFactoryM63057X.m64887a());
                } else if (iM62068c == 6) {
                    jsonNodeM64061z0 = jsonNodeFactoryM63057X.m64901q(jsonParser.mo62018j0());
                } else if (iM62068c != 7) {
                    switch (iM62068c) {
                        case 9:
                            jsonNodeM64061z0 = jsonNodeFactoryM63057X.m64889c(true);
                            break;
                        case 10:
                            jsonNodeM64061z0 = jsonNodeFactoryM63057X.m64889c(false);
                            break;
                        case 11:
                            jsonNodeM64061z0 = jsonNodeFactoryM63057X.m64891e();
                            break;
                        default:
                            jsonNodeM64061z0 = m64053B0(jsonParser, deserializationContext);
                            break;
                    }
                } else {
                    jsonNodeM64061z0 = m64057F0(jsonParser, deserializationContext, jsonNodeFactoryM63057X);
                }
                objectNode.m64914H(strMo62011h, jsonNodeM64061z0);
            } else if (jsonNodeMo63165p instanceof ObjectNode) {
                if (jsonTokenMo62019j1 == JsonToken.START_OBJECT) {
                    JsonNode jsonNodeM64059H0 = m64059H0(jsonParser, deserializationContext, (ObjectNode) jsonNodeMo63165p, containerStack);
                    if (jsonNodeM64059H0 != jsonNodeMo63165p) {
                        objectNode.m64914H(strMo62011h, jsonNodeM64059H0);
                    }
                } else {
                    if (jsonTokenMo62019j1 == null) {
                        jsonTokenMo62019j1 = JsonToken.NOT_AVAILABLE;
                    }
                    iM62068c = jsonTokenMo62019j1.m62068c();
                    if (iM62068c == 1) {
                        jsonNodeM64061z0 = m64061z0(jsonParser, deserializationContext, jsonNodeFactoryM63057X, containerStack, jsonNodeFactoryM63057X.m64898n());
                    } else if (iM62068c == 3) {
                        jsonNodeM64061z0 = m64061z0(jsonParser, deserializationContext, jsonNodeFactoryM63057X, containerStack, jsonNodeFactoryM63057X.m64887a());
                    } else if (iM62068c == 6) {
                        jsonNodeM64061z0 = jsonNodeFactoryM63057X.m64901q(jsonParser.mo62018j0());
                    } else if (iM62068c != 7) {
                        switch (iM62068c) {
                            case 9:
                                jsonNodeM64061z0 = jsonNodeFactoryM63057X.m64889c(true);
                                break;
                            case 10:
                                jsonNodeM64061z0 = jsonNodeFactoryM63057X.m64889c(false);
                                break;
                            case 11:
                                jsonNodeM64061z0 = jsonNodeFactoryM63057X.m64891e();
                                break;
                            default:
                                jsonNodeM64061z0 = m64053B0(jsonParser, deserializationContext);
                                break;
                        }
                    } else {
                        jsonNodeM64061z0 = m64057F0(jsonParser, deserializationContext, jsonNodeFactoryM63057X);
                    }
                    objectNode.m64914H(strMo62011h, jsonNodeM64061z0);
                }
            } else if ((jsonNodeMo63165p instanceof ArrayNode) && jsonTokenMo62019j1 == JsonToken.START_ARRAY) {
                m64061z0(jsonParser, deserializationContext, jsonNodeFactoryM63057X, containerStack, (ArrayNode) jsonNodeMo63165p);
            } else {
                if (jsonTokenMo62019j1 == null) {
                    jsonTokenMo62019j1 = JsonToken.NOT_AVAILABLE;
                }
                iM62068c = jsonTokenMo62019j1.m62068c();
                if (iM62068c == 1) {
                    jsonNodeM64061z0 = m64061z0(jsonParser, deserializationContext, jsonNodeFactoryM63057X, containerStack, jsonNodeFactoryM63057X.m64898n());
                } else if (iM62068c == 3) {
                    jsonNodeM64061z0 = m64061z0(jsonParser, deserializationContext, jsonNodeFactoryM63057X, containerStack, jsonNodeFactoryM63057X.m64887a());
                } else if (iM62068c == 6) {
                    jsonNodeM64061z0 = jsonNodeFactoryM63057X.m64901q(jsonParser.mo62018j0());
                } else if (iM62068c != 7) {
                    switch (iM62068c) {
                        case 9:
                            jsonNodeM64061z0 = jsonNodeFactoryM63057X.m64889c(true);
                            break;
                        case 10:
                            jsonNodeM64061z0 = jsonNodeFactoryM63057X.m64889c(false);
                            break;
                        case 11:
                            jsonNodeM64061z0 = jsonNodeFactoryM63057X.m64891e();
                            break;
                        default:
                            jsonNodeM64061z0 = m64053B0(jsonParser, deserializationContext);
                            break;
                    }
                } else {
                    jsonNodeM64061z0 = m64057F0(jsonParser, deserializationContext, jsonNodeFactoryM63057X);
                }
                objectNode.m64914H(strMo62011h, jsonNodeM64061z0);
            }
            strMo62011h = jsonParser.mo62013h1();
        }
        return objectNode;
    }

    @Override // com.fasterxml.jackson.databind.deser.std.StdDeserializer, com.fasterxml.jackson.databind.JsonDeserializer
    public Object deserializeWithType(JsonParser jsonParser, DeserializationContext deserializationContext, TypeDeserializer typeDeserializer) {
        return typeDeserializer.mo64782c(jsonParser, deserializationContext);
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public boolean isCachable() {
        return true;
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public LogicalType logicalType() {
        return LogicalType.Untyped;
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public Boolean supportsUpdate(DeserializationConfig deserializationConfig) {
        return this.f70596g;
    }

    /* JADX INFO: renamed from: y0 */
    protected final JsonNode m64060y0(JsonParser jsonParser, DeserializationContext deserializationContext) {
        JsonNodeFactory jsonNodeFactoryM63057X = deserializationContext.m63057X();
        int iMo62017j = jsonParser.mo62017j();
        if (iMo62017j == 2) {
            return jsonNodeFactoryM63057X.m64898n();
        }
        switch (iMo62017j) {
            case 6:
                return jsonNodeFactoryM63057X.m64901q(jsonParser.mo62018j0());
            case 7:
                return m64057F0(jsonParser, deserializationContext, jsonNodeFactoryM63057X);
            case 8:
                return m64055D0(jsonParser, deserializationContext, jsonNodeFactoryM63057X);
            case 9:
                return jsonNodeFactoryM63057X.m64889c(true);
            case 10:
                return jsonNodeFactoryM63057X.m64889c(false);
            case 11:
                return jsonNodeFactoryM63057X.m64891e();
            case 12:
                return m64054C0(jsonParser, deserializationContext);
            default:
                return (JsonNode) deserializationContext.m63069j0(handledType(), jsonParser);
        }
    }

    /* JADX INFO: renamed from: z0 */
    protected final ContainerNode m64061z0(JsonParser jsonParser, DeserializationContext deserializationContext, JsonNodeFactory jsonNodeFactory, ContainerStack containerStack, ContainerNode containerNode) throws MismatchedInputException {
        JsonNode jsonNodeM64901q;
        int iM63053V = deserializationContext.m63053V() & StdDeserializer.f70714d;
        ContainerNode containerNodeM64898n = containerNode;
        do {
            boolean z2 = true;
            if (!(containerNodeM64898n instanceof ObjectNode)) {
                ArrayNode arrayNode = (ArrayNode) containerNodeM64898n;
                while (true) {
                    JsonToken jsonTokenMo62019j1 = jsonParser.mo62019j1();
                    if (jsonTokenMo62019j1 == null) {
                        jsonTokenMo62019j1 = JsonToken.NOT_AVAILABLE;
                    }
                    switch (jsonTokenMo62019j1.m62068c()) {
                        case 1:
                            containerStack.m64063b(containerNodeM64898n);
                            containerNodeM64898n = jsonNodeFactory.m64898n();
                            arrayNode.m64871F(containerNodeM64898n);
                            break;
                        case 2:
                        case 5:
                        default:
                            arrayNode.m64871F(m64053B0(jsonParser, deserializationContext));
                            break;
                        case 3:
                            containerStack.m64063b(containerNodeM64898n);
                            containerNodeM64898n = jsonNodeFactory.m64887a();
                            arrayNode.m64871F(containerNodeM64898n);
                            break;
                        case 4:
                            containerNodeM64898n = containerStack.m64062a();
                            break;
                        case 6:
                            arrayNode.m64871F(jsonNodeFactory.m64901q(jsonParser.mo62018j0()));
                            break;
                        case 7:
                            arrayNode.m64871F(m64056E0(jsonParser, iM63053V, jsonNodeFactory));
                            break;
                        case 8:
                            arrayNode.m64871F(m64055D0(jsonParser, deserializationContext, jsonNodeFactory));
                            break;
                        case 9:
                            arrayNode.m64871F(jsonNodeFactory.m64889c(true));
                            break;
                        case 10:
                            arrayNode.m64871F(jsonNodeFactory.m64889c(false));
                            break;
                        case 11:
                            arrayNode.m64871F(jsonNodeFactory.m64891e());
                            break;
                    }
                }
            } else {
                ContainerNode containerNode2 = containerNodeM64898n;
                ObjectNode objectNode = (ObjectNode) containerNodeM64898n;
                String strMo62013h1 = jsonParser.mo62013h1();
                while (true) {
                    if (strMo62013h1 == null) {
                        containerNodeM64898n = containerStack.m64062a();
                    } else {
                        JsonToken jsonTokenMo62019j2 = jsonParser.mo62019j1();
                        if (jsonTokenMo62019j2 == null) {
                            jsonTokenMo62019j2 = JsonToken.NOT_AVAILABLE;
                        }
                        int iM62068c = jsonTokenMo62019j2.m62068c();
                        if (iM62068c == z2) {
                            ObjectNode objectNode2 = objectNode;
                            ObjectNode objectNodeM64898n = jsonNodeFactory.m64898n();
                            JsonNode jsonNodeM64913G = objectNode2.m64913G(strMo62013h1, objectNodeM64898n);
                            if (jsonNodeM64913G != null) {
                                m64058G0(jsonParser, deserializationContext, jsonNodeFactory, strMo62013h1, objectNode2, jsonNodeM64913G, objectNodeM64898n);
                            }
                            containerStack.m64063b(containerNode2);
                            objectNode = objectNodeM64898n;
                            containerNode2 = objectNode;
                        } else if (iM62068c != 3) {
                            switch (iM62068c) {
                                case 6:
                                    jsonNodeM64901q = jsonNodeFactory.m64901q(jsonParser.mo62018j0());
                                    break;
                                case 7:
                                    jsonNodeM64901q = m64056E0(jsonParser, iM63053V, jsonNodeFactory);
                                    break;
                                case 8:
                                    jsonNodeM64901q = m64055D0(jsonParser, deserializationContext, jsonNodeFactory);
                                    break;
                                case 9:
                                    jsonNodeM64901q = jsonNodeFactory.m64889c(z2);
                                    break;
                                case 10:
                                    jsonNodeM64901q = jsonNodeFactory.m64889c(false);
                                    break;
                                case 11:
                                    jsonNodeM64901q = jsonNodeFactory.m64891e();
                                    break;
                                default:
                                    jsonNodeM64901q = m64053B0(jsonParser, deserializationContext);
                                    break;
                            }
                            JsonNode jsonNode = jsonNodeM64901q;
                            JsonNode jsonNodeM64913G2 = objectNode.m64913G(strMo62013h1, jsonNode);
                            if (jsonNodeM64913G2 != null) {
                                m64058G0(jsonParser, deserializationContext, jsonNodeFactory, strMo62013h1, objectNode, jsonNodeM64913G2, jsonNode);
                            }
                            objectNode = objectNode;
                        } else {
                            ObjectNode objectNode3 = objectNode;
                            ArrayNode arrayNodeM64887a = jsonNodeFactory.m64887a();
                            JsonNode jsonNodeM64913G3 = objectNode3.m64913G(strMo62013h1, arrayNodeM64887a);
                            if (jsonNodeM64913G3 != null) {
                                m64058G0(jsonParser, deserializationContext, jsonNodeFactory, strMo62013h1, objectNode3, jsonNodeM64913G3, arrayNodeM64887a);
                            }
                            containerStack.m64063b(containerNode2);
                            containerNodeM64898n = arrayNodeM64887a;
                        }
                        strMo62013h1 = jsonParser.mo62013h1();
                        z2 = true;
                    }
                }
            }
        } while (containerNodeM64898n != null);
        return containerNode;
    }
}
