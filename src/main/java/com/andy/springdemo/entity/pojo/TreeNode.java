package com.andy.springdemo.entity.pojo;

import java.util.LinkedList;

public class TreeNode {
    public int val;
    public TreeNode left;
    public TreeNode right;

    public TreeNode() {
    }

    public TreeNode(int val) {
        this.val = val;
    }

    public TreeNode(int val, TreeNode left, TreeNode right) {
        this.val = val;
        this.left = left;
        this.right = right;
    }

    // 前序遍历
    public void perOrder(TreeNode node) {
        if (node == null) {
            return;
        }
        System.out.print(node.val + " ");
        perOrder(node.left);
        perOrder(node.right);
    }

    // 中序遍历
    public void inOrder(TreeNode node) {
        if (node == null) {
            return;
        }
        inOrder(node.left);
        System.out.print(node.val + " ");
        inOrder(node.right);
    }

    // 后序遍历
    public void postOrder(TreeNode node) {
        if (node == null) {
            return;
        }
        postOrder(node.left);
        postOrder(node.right);
        System.out.print(node.val + " ");

    }

    //广义
    public void levelOrder(TreeNode node) {
        LinkedList<TreeNode> stack = new LinkedList();
        if (node == null) {
            return;
        }
        TreeNode cur = node;
        //记录最近弹出的元素
        TreeNode pop = null;
        //3.栈清空或无节点时退出
        while (cur != null || !stack.isEmpty()) {
            if (cur != null) {
                System.out.print("go" + cur.val + " ");
                //1.进入子树,入栈,进入左子树
                stack.push(cur);
                System.out.print("前" + cur.val + " ");
                //TODO 进入左子树
                cur = cur.left;
            } else {
                //4.1 记录弹出元素
                TreeNode peek = stack.peek();
                //4.2 右子树处理完成 弹出回到上级
                if (peek.right == null) {
                    System.out.print("中1:" + peek.val + " ");
                    pop = stack.pop();
                    //2.不进入子树,父节点弹栈并进入(退出)
                    System.out.print("后1:" + pop.val + " ");
                } else //右子树处理完成
                    if (peek.right == pop) {
                        pop = stack.pop();
                        //2.不进入子树,父节点弹栈并进入(退出)
                        System.out.print("后:" + pop.val + " ");
                    } else {
                        //4.3 右子树未处理完成,进入右子树
                        System.out.print("中:" + peek.val + " ");
                        //TODO 进入右子树
                        cur = peek.right;
                    }
            }
        }
    }

    /*    生成二叉树
              1
            2   3
           4   5 6
     */
    public static TreeNode generate() {
        return new TreeNode(1, new TreeNode(2, new TreeNode(4), new TreeNode(7)), new TreeNode(3, new TreeNode(5), new TreeNode(6)));
    }

    public void print(TreeNode treeNode) {
        System.out.println(treeNode);
    }

}
