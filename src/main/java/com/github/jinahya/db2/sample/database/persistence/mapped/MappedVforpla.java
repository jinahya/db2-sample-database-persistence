package com.github.jinahya.db2.sample.database.persistence.mapped;

/*-
 * #%L
 * db2-sample-database-persistence
 * %%
 * Copyright (C) 2026 Jinahya, Inc.
 * %%
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 * #L%
 */

import jakarta.annotation.Nonnull;
import jakarta.annotation.Nullable;
import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.FetchType;
import jakarta.persistence.MappedSuperclass;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

/**
 * A mapped superclass which holds the mappings of the {@value MappedVforpla#TABLE_NAME} view, the
 * projects with their responsible employees, for planning.
 * <p>
 * <strong>The view is mapped read-only.</strong> No column is insertable or updatable, and the
 * setters are not public; an extending class is for reading.
 * <p>
 * The view joins {@code EMPPROJACT} only to repeat each project once per row there, so the rows of
 * a project are duplicates of one another.
 * <p>
 * <strong>A view has no key</strong>, and the rows of this one repeat a project; the class maps no
 * identifier, so an extending class is not an entity, and is built from the rows of a native
 * query.
 *
 * @author Jin Kwon &lt;onacit_at_gmail.com&gt;
 */
@MappedSuperclass
public abstract class MappedVforpla {

    /**
     * The name of the database view to which this class maps. The value is {@value}.
     */
    public static final String TABLE_NAME = "VFORPLA";

    // -------------------------------------------------------------------------------------- PROJNO

    /**
     * The name of the view column to which the {@value #ATTRIBUTE_NAME_PROJNO} attribute maps. The
     * value is {@value}.
     */
    public static final String COLUMN_NAME_PROJNO = "PROJNO";

    /**
     * The length of the {@value #COLUMN_NAME_PROJNO} column. The value is {@value}.
     */
    public static final int COLUMN_LENGTH_PROJNO = 6;

    /**
     * The name of the attribute which maps the {@value #COLUMN_NAME_PROJNO} column. The value is
     * {@value}.
     */
    public static final String ATTRIBUTE_NAME_PROJNO = "projno";

    /**
     * The maximum size of the {@value #ATTRIBUTE_NAME_PROJNO} attribute. The value is {@value}.
     */
    public static final int SIZE_MAX_PROJNO = COLUMN_LENGTH_PROJNO;

    // ------------------------------------------------------------------------------------ PROJNAME

    /**
     * The name of the view column to which the {@value #ATTRIBUTE_NAME_PROJNAME} attribute maps.
     * The value is {@value}.
     */
    public static final String COLUMN_NAME_PROJNAME = "PROJNAME";

    /**
     * The length of the {@value #COLUMN_NAME_PROJNAME} column. The value is {@value}.
     */
    public static final int COLUMN_LENGTH_PROJNAME = 24;

    /**
     * The name of the attribute which maps the {@value #COLUMN_NAME_PROJNAME} column. The value is
     * {@value}.
     */
    public static final String ATTRIBUTE_NAME_PROJNAME = "projname";

    /**
     * The maximum size of the {@value #ATTRIBUTE_NAME_PROJNAME} attribute. The value is {@value}.
     */
    public static final int SIZE_MAX_PROJNAME = COLUMN_LENGTH_PROJNAME;

    // ------------------------------------------------------------------------------------- RESPEMP

    /**
     * The name of the view column to which the {@value #ATTRIBUTE_NAME_RESPEMP} attribute maps. The
     * value is {@value}.
     */
    public static final String COLUMN_NAME_RESPEMP = "RESPEMP";

    /**
     * The length of the {@value #COLUMN_NAME_RESPEMP} column. The value is {@value}.
     */
    public static final int COLUMN_LENGTH_RESPEMP = 6;

    /**
     * The name of the attribute which maps the {@value #COLUMN_NAME_RESPEMP} column. The value is
     * {@value}.
     */
    public static final String ATTRIBUTE_NAME_RESPEMP = "respemp";

    /**
     * The maximum size of the {@value #ATTRIBUTE_NAME_RESPEMP} attribute. The value is {@value}.
     */
    public static final int SIZE_MAX_RESPEMP = COLUMN_LENGTH_RESPEMP;

    // ------------------------------------------------------------------------------------- PROJDEP

    /**
     * The name of the view column to which the {@value #ATTRIBUTE_NAME_PROJDEP} attribute maps. The
     * value is {@value}.
     */
    public static final String COLUMN_NAME_PROJDEP = "PROJDEP";

    /**
     * The length of the {@value #COLUMN_NAME_PROJDEP} column. The value is {@value}.
     */
    public static final int COLUMN_LENGTH_PROJDEP = 3;

    /**
     * The name of the attribute which maps the {@value #COLUMN_NAME_PROJDEP} column. The value is
     * {@value}.
     */
    public static final String ATTRIBUTE_NAME_PROJDEP = "projdep";

    /**
     * The maximum size of the {@value #ATTRIBUTE_NAME_PROJDEP} attribute. The value is {@value}.
     */
    public static final int SIZE_MAX_PROJDEP = COLUMN_LENGTH_PROJDEP;

    // ------------------------------------------------------------------------------------ FRSTINIT

    /**
     * The name of the view column to which the {@value #ATTRIBUTE_NAME_FRSTINIT} attribute maps.
     * The value is {@value}.
     */
    public static final String COLUMN_NAME_FRSTINIT = "FRSTINIT";

    /**
     * The length of the {@value #COLUMN_NAME_FRSTINIT} column. The value is {@value}.
     */
    public static final int COLUMN_LENGTH_FRSTINIT = 1;

    /**
     * The name of the attribute which maps the {@value #COLUMN_NAME_FRSTINIT} column. The value is
     * {@value}.
     */
    public static final String ATTRIBUTE_NAME_FRSTINIT = "frstinit";

    /**
     * The maximum size of the {@value #ATTRIBUTE_NAME_FRSTINIT} attribute. The value is {@value}.
     */
    public static final int SIZE_MAX_FRSTINIT = COLUMN_LENGTH_FRSTINIT;

    // ------------------------------------------------------------------------------------- MIDINIT

    /**
     * The name of the view column to which the {@value #ATTRIBUTE_NAME_MIDINIT} attribute maps. The
     * value is {@value}.
     */
    public static final String COLUMN_NAME_MIDINIT = "MIDINIT";

    /**
     * The length of the {@value #COLUMN_NAME_MIDINIT} column. The value is {@value}.
     */
    public static final int COLUMN_LENGTH_MIDINIT = 1;

    /**
     * The name of the attribute which maps the {@value #COLUMN_NAME_MIDINIT} column. The value is
     * {@value}.
     */
    public static final String ATTRIBUTE_NAME_MIDINIT = "midinit";

    /**
     * The maximum size of the {@value #ATTRIBUTE_NAME_MIDINIT} attribute. The value is {@value}.
     */
    public static final int SIZE_MAX_MIDINIT = COLUMN_LENGTH_MIDINIT;

    // ------------------------------------------------------------------------------------ LASTNAME

    /**
     * The name of the view column to which the {@value #ATTRIBUTE_NAME_LASTNAME} attribute maps.
     * The value is {@value}.
     */
    public static final String COLUMN_NAME_LASTNAME = "LASTNAME";

    /**
     * The length of the {@value #COLUMN_NAME_LASTNAME} column. The value is {@value}.
     */
    public static final int COLUMN_LENGTH_LASTNAME = 15;

    /**
     * The name of the attribute which maps the {@value #COLUMN_NAME_LASTNAME} column. The value is
     * {@value}.
     */
    public static final String ATTRIBUTE_NAME_LASTNAME = "lastname";

    /**
     * The maximum size of the {@value #ATTRIBUTE_NAME_LASTNAME} attribute. The value is {@value}.
     */
    public static final int SIZE_MAX_LASTNAME = COLUMN_LENGTH_LASTNAME;

    // --------------------------------------------------------------------------------- SELECT_LIST

    /**
     * The columns of {@value #TABLE_NAME}, in their order, as the select list of a native query
     * whose rows an extending class is built from. The value is {@value}.
     */
    public static final String SELECT_LIST =
            COLUMN_NAME_PROJNO + ", "
                    + COLUMN_NAME_PROJNAME + ", "
                    + COLUMN_NAME_RESPEMP + ", "
                    + COLUMN_NAME_PROJDEP + ", "
                    + COLUMN_NAME_FRSTINIT + ", "
                    + COLUMN_NAME_MIDINIT + ", "
                    + COLUMN_NAME_LASTNAME;

    // -------------------------------------------------------------------------------- CONSTRUCTORS

    /**
     * Creates a new instance.
     */
    protected MappedVforpla() {
        super();
    }

    /**
     * Creates a new instance with the specified values, in the order of {@link #SELECT_LIST}.
     *
     * @param projno   a value for the {@value #ATTRIBUTE_NAME_PROJNO} attribute.
     * @param projname a value for the {@value #ATTRIBUTE_NAME_PROJNAME} attribute.
     * @param respemp  a value for the {@value #ATTRIBUTE_NAME_RESPEMP} attribute.
     * @param projdep  a value for the {@value #ATTRIBUTE_NAME_PROJDEP} attribute.
     * @param frstinit a value for the {@value #ATTRIBUTE_NAME_FRSTINIT} attribute.
     * @param midinit  a value for the {@value #ATTRIBUTE_NAME_MIDINIT} attribute.
     * @param lastname a value for the {@value #ATTRIBUTE_NAME_LASTNAME} attribute.
     */
    protected MappedVforpla(
            final String projno,
            final String projname,
            final String respemp,
            final String projdep,
            final String frstinit,
            final String midinit,
            final String lastname) {
        this();
        this.projno = projno;
        this.projname = projname;
        this.respemp = respemp;
        this.projdep = projdep;
        this.frstinit = frstinit;
        this.midinit = midinit;
        this.lastname = lastname;
    }

    // ---------------------------------------------------------------------------- java.lang.Object

    @Override
    public String toString() {
        return super.toString() + '{' +
                "projno=" + projno +
                ",projname=" + projname +
                ",respemp=" + respemp +
                ",projdep=" + projdep +
                ",frstinit=" + frstinit +
                ",midinit=" + midinit +
                ",lastname=" + lastname +
                '}';
    }

    // -------------------------------------------------------------------------------------- projno

    /**
     * Returns current value of {@value #ATTRIBUTE_NAME_PROJNO} attribute.
     *
     * @return current value of {@value #ATTRIBUTE_NAME_PROJNO} attribute.
     */
    @Nonnull
    public String getProjno() {
        return projno;
    }

    /**
     * Replaces current value of {@value #ATTRIBUTE_NAME_PROJNO} attribute with the specified
     * value.
     *
     * @param projno new value for {@value #ATTRIBUTE_NAME_PROJNO} attribute.
     */
    protected void setProjno(@Nonnull final String projno) {
        this.projno = projno;
    }

    // ------------------------------------------------------------------------------------ projname

    /**
     * Returns current value of {@value #ATTRIBUTE_NAME_PROJNAME} attribute.
     *
     * @return current value of {@value #ATTRIBUTE_NAME_PROJNAME} attribute.
     */
    @Nonnull
    public String getProjname() {
        return projname;
    }

    /**
     * Replaces current value of {@value #ATTRIBUTE_NAME_PROJNAME} attribute with the specified
     * value.
     *
     * @param projname new value for {@value #ATTRIBUTE_NAME_PROJNAME} attribute.
     */
    protected void setProjname(@Nonnull final String projname) {
        this.projname = projname;
    }

    // ------------------------------------------------------------------------------------- respemp

    /**
     * Returns current value of {@value #ATTRIBUTE_NAME_RESPEMP} attribute.
     *
     * @return current value of {@value #ATTRIBUTE_NAME_RESPEMP} attribute.
     */
    @Nonnull
    public String getRespemp() {
        return respemp;
    }

    /**
     * Replaces current value of {@value #ATTRIBUTE_NAME_RESPEMP} attribute with the specified
     * value.
     *
     * @param respemp new value for {@value #ATTRIBUTE_NAME_RESPEMP} attribute.
     */
    protected void setRespemp(@Nonnull final String respemp) {
        this.respemp = respemp;
    }

    // ------------------------------------------------------------------------------------- projdep

    /**
     * Returns current value of {@value #ATTRIBUTE_NAME_PROJDEP} attribute.
     *
     * @return current value of {@value #ATTRIBUTE_NAME_PROJDEP} attribute.
     */
    @Nonnull
    public String getProjdep() {
        return projdep;
    }

    /**
     * Replaces current value of {@value #ATTRIBUTE_NAME_PROJDEP} attribute with the specified
     * value.
     *
     * @param projdep new value for {@value #ATTRIBUTE_NAME_PROJDEP} attribute.
     */
    protected void setProjdep(@Nonnull final String projdep) {
        this.projdep = projdep;
    }

    // ------------------------------------------------------------------------------------ frstinit

    /**
     * Returns current value of {@value #ATTRIBUTE_NAME_FRSTINIT} attribute.
     *
     * @return current value of {@value #ATTRIBUTE_NAME_FRSTINIT} attribute.
     */
    @Nonnull
    public String getFrstinit() {
        return frstinit;
    }

    /**
     * Replaces current value of {@value #ATTRIBUTE_NAME_FRSTINIT} attribute with the specified
     * value.
     *
     * @param frstinit new value for {@value #ATTRIBUTE_NAME_FRSTINIT} attribute.
     */
    protected void setFrstinit(@Nonnull final String frstinit) {
        this.frstinit = frstinit;
    }

    // ------------------------------------------------------------------------------------- midinit

    /**
     * Returns current value of {@value #ATTRIBUTE_NAME_MIDINIT} attribute.
     *
     * @return current value of {@value #ATTRIBUTE_NAME_MIDINIT} attribute.
     */
    @Nullable
    public String getMidinit() {
        return midinit;
    }

    /**
     * Replaces current value of {@value #ATTRIBUTE_NAME_MIDINIT} attribute with the specified
     * value.
     *
     * @param midinit new value for {@value #ATTRIBUTE_NAME_MIDINIT} attribute.
     */
    protected void setMidinit(@Nullable final String midinit) {
        this.midinit = midinit;
    }

    // ------------------------------------------------------------------------------------ lastname

    /**
     * Returns current value of {@value #ATTRIBUTE_NAME_LASTNAME} attribute.
     *
     * @return current value of {@value #ATTRIBUTE_NAME_LASTNAME} attribute.
     */
    @Nonnull
    public String getLastname() {
        return lastname;
    }

    /**
     * Replaces current value of {@value #ATTRIBUTE_NAME_LASTNAME} attribute with the specified
     * value.
     *
     * @param lastname new value for {@value #ATTRIBUTE_NAME_LASTNAME} attribute.
     */
    protected void setLastname(@Nonnull final String lastname) {
        this.lastname = lastname;
    }

    // ---------------------------------------------------------------------------------------------
    @Nonnull
    @Size(max = SIZE_MAX_PROJNO)
    @NotNull
    @Basic(optional = false, fetch = FetchType.EAGER)
    @Column(name = COLUMN_NAME_PROJNO,
            nullable = false,
            insertable = false,
            updatable = false,
            length = COLUMN_LENGTH_PROJNO
    )
    private String projno;

    // ---------------------------------------------------------------------------------------------
    @Nonnull
    @Size(max = SIZE_MAX_PROJNAME)
    @NotNull
    @Basic(optional = false, fetch = FetchType.EAGER)
    @Column(name = COLUMN_NAME_PROJNAME,
            nullable = false,
            insertable = false,
            updatable = false,
            length = COLUMN_LENGTH_PROJNAME
    )
    private String projname;

    // ---------------------------------------------------------------------------------------------
    @Nonnull
    @Size(max = SIZE_MAX_RESPEMP)
    @NotNull
    @Basic(optional = false, fetch = FetchType.EAGER)
    @Column(name = COLUMN_NAME_RESPEMP,
            nullable = false,
            insertable = false,
            updatable = false,
            length = COLUMN_LENGTH_RESPEMP
    )
    private String respemp;

    // ---------------------------------------------------------------------------------------------
    @Nonnull
    @Size(max = SIZE_MAX_PROJDEP)
    @NotNull
    @Basic(optional = false, fetch = FetchType.EAGER)
    @Column(name = COLUMN_NAME_PROJDEP,
            nullable = false,
            insertable = false,
            updatable = false,
            length = COLUMN_LENGTH_PROJDEP
    )
    private String projdep;

    // ---------------------------------------------------------------------------------------------
    @Nonnull
    @Size(max = SIZE_MAX_FRSTINIT)
    @NotNull
    @Basic(optional = false, fetch = FetchType.EAGER)
    @Column(name = COLUMN_NAME_FRSTINIT,
            nullable = false,
            insertable = false,
            updatable = false,
            length = COLUMN_LENGTH_FRSTINIT
    )
    private String frstinit;

    // ---------------------------------------------------------------------------------------------
    @Size(max = SIZE_MAX_MIDINIT)
    @Basic(optional = true, fetch = FetchType.EAGER)
    @Column(name = COLUMN_NAME_MIDINIT,
            nullable = true,
            insertable = false,
            updatable = false,
            length = COLUMN_LENGTH_MIDINIT
    )
    private String midinit;

    // ---------------------------------------------------------------------------------------------
    @Nonnull
    @Size(max = SIZE_MAX_LASTNAME)
    @NotNull
    @Basic(optional = false, fetch = FetchType.EAGER)
    @Column(name = COLUMN_NAME_LASTNAME,
            nullable = false,
            insertable = false,
            updatable = false,
            length = COLUMN_LENGTH_LASTNAME
    )
    private String lastname;
}
