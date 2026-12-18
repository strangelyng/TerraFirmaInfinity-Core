package net.terrafirmainfinity.core.common.data;

import net.terrafirmainfinity.core.common.data.material.property.ElectrodeProperty;
import net.terrafirmainfinity.core.common.data.material.property.TFCProperty;

import com.gregtechceu.gtceu.api.data.chemical.material.properties.PropertyKey;

public class InfinityPropertyKeys {

    public static final PropertyKey<TFCProperty> TFC_PROPERTY = new PropertyKey<>("tfc", TFCProperty.class);
    public static final PropertyKey<ElectrodeProperty> ELECTRODE = new PropertyKey<>("electrode", ElectrodeProperty.class);
}
