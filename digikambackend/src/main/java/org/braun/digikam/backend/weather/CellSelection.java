package org.braun.digikam.backend.weather;

/**
 * Set a preference how grid-cells are selected. The default land finds a
 * suitable grid-cell on land with similar elevation to the requested
 * coordinates using a 90-meter digital elevation model. sea prefers grid-cells
 * on sea. nearest selects the nearest possible grid-cell.
 *
 * @author mbraun
 */
public enum CellSelection {
    land, sea, nearest;
}
