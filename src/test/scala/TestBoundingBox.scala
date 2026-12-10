package edu.luc.cs.laufer.cs371.shapes

import TestFixtures.*
import Shape.*

/** Checks the position and dimensions of shape bounding boxes. */
class TestBoundingBox extends munit.FunSuite:

  /** Checks all four components of a rectangular bounding box. */
  private def testBoundingBox(s: Shape, x: Int, y: Int, width: Int, height: Int): Unit =
    val Location(u, v, Rectangle(w, h)) = boundingBox(s): @unchecked
    assertEquals(u, x)
    assertEquals(v, y)
    assertEquals(w, width)
    assertEquals(h, height)

  test("testSimpleRectangle".tag(ExpectedFail)):
    testBoundingBox(simpleRectangle, 0, 0, 80, 120)

  test("testSimpleLocation".tag(ExpectedFail)):
    testBoundingBox(simpleLocation, 70, 30, 80, 120)

  // TODO reenable these commented-out tests after adding the missing case classes
  // (following the pattern of the other tests above)

  //  testBoundingBox(simpleEllipse, -50, -30, 100, 60)
  //  testBoundingBox(basicGroup, -50, -30, 100, 70)
  //  testBoundingBox(simpleGroup, 150, 70, 350, 280)
  //  testBoundingBox(complexGroup, 30, 60, 470, 320)

end TestBoundingBox
