/*
 * This class is adapted from EmbersRekindled-Reignited,
 * which is licensed under The MIT License
 * A copy of is licenses can be found here:
 * https://opensource.org/license/mit
 */
package net.terrafirmainfinity.core.embers.render;

import net.terrafirmainfinity.core.InfinityCore;

import net.neoforged.neoforge.client.model.generators.CustomLoaderBuilder;
import net.neoforged.neoforge.client.model.generators.ModelBuilder;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

import com.google.common.base.Preconditions;
import com.google.gson.JsonObject;

public class InfinityPipeModelBuilder<T extends ModelBuilder<T>> extends CustomLoaderBuilder<T> {

    T center;
    T connection;
    T connection2;
    T end;
    T end2;
    T connectionArrow;
    T connectionArrow2;
    T endArrow;
    T endArrow2;

    public static <T extends ModelBuilder<T>> InfinityPipeModelBuilder<T> begin(T parent, ExistingFileHelper existingFileHelper) {
        return new InfinityPipeModelBuilder<>(parent, existingFileHelper);
    }

    protected InfinityPipeModelBuilder(T parent, ExistingFileHelper existingFileHelper) {
        super(InfinityCore.id("embers_pipe"), parent, existingFileHelper, false);
    }

    public InfinityPipeModelBuilder<T> parts(T center, T connection, T connection2, T end, T end2, T connectionArrow, T connectionArrow2,
                                             T endArrow, T endArrow2) {
        Preconditions.checkNotNull(center, "center must not be null");
        Preconditions.checkNotNull(connection, "connection must not be null");
        Preconditions.checkNotNull(connection2, "connection2 must not be null");
        Preconditions.checkNotNull(end, "end must not be null");
        Preconditions.checkNotNull(end2, "end2 must not be null");
        Preconditions.checkNotNull(connectionArrow, "connection_arrow must not be null");
        Preconditions.checkNotNull(connectionArrow2, "connection_arrow2 must not be null");
        Preconditions.checkNotNull(endArrow, "end_arrow must not be null");
        Preconditions.checkNotNull(endArrow2, "end_arrow2 must not be null");
        this.center = center;
        this.connection = connection;
        this.connection2 = connection2;
        this.end = end;
        this.end2 = end2;
        this.connectionArrow = connectionArrow;
        this.connectionArrow2 = connectionArrow2;
        this.endArrow = endArrow;
        this.endArrow2 = endArrow2;
        return this;
    }

    @Override
    public JsonObject toJson(JsonObject json) {
        json = super.toJson(json);

        json.add("center", center.toJson());
        json.add("connection", connection.toJson());
        json.add("connection2", connection2.toJson());
        json.add("end", end.toJson());
        json.add("end2", end2.toJson());
        json.add("connection_arrow", connectionArrow.toJson());
        json.add("connection_arrow2", connectionArrow2.toJson());
        json.add("end_arrow", endArrow.toJson());
        json.add("end_arrow2", endArrow2.toJson());

        return json;
    }
}
